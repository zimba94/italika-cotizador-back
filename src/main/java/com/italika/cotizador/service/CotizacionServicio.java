package com.italika.cotizador.service;

import com.italika.cotizador.dto.*;
import com.italika.cotizador.entity.*;
import com.italika.cotizador.repo.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CotizacionServicio {

    private final VersionMotocicletaRepositorio versionRepo;
    private final ClienteRepositorio clienteRepo;
    private final CotizacionRepositorio cotizacionRepo;

    public CotizacionServicio(
            VersionMotocicletaRepositorio versionRepo,
            ClienteRepositorio clienteRepo,
            CotizacionRepositorio cotizacionRepo) {
        this.versionRepo = versionRepo;
        this.clienteRepo = clienteRepo;
        this.cotizacionRepo = cotizacionRepo;
    }

    private static final BigDecimal IVA = new BigDecimal("0.16");
    private static final BigDecimal ENGANCHE_MIN = new BigDecimal("0.10");
    private static final BigDecimal TASA_ANUAL_DECIMAL = new BigDecimal("0.125"); // 12.5% anual
    private static final BigDecimal TASA_ANUAL_PORC = new BigDecimal("12.5");

    @Transactional
    public RespuestaCotizacion crear(SolicitudCotizacion req) {
        VersionMotocicleta ver = versionRepo.findById(req.versionId)
                .orElseThrow(() -> new IllegalArgumentException("Versión no encontrada"));

        Cliente cli = new Cliente();
        cli.setNombre(req.nombreCliente);
        cli.setTelefono(req.telefonoCliente);
        cli.setCorreo(req.correoCliente);
        cli = clienteRepo.save(cli);

        BigDecimal base = (req.precioBasePersonalizado != null && req.precioBasePersonalizado.compareTo(BigDecimal.ZERO) > 0)
                ? req.precioBasePersonalizado
                : ver.getPrecioBase();

        BigDecimal precioSinIva = base.setScale(2, RoundingMode.HALF_UP);
        BigDecimal iva = precioSinIva.multiply(IVA).setScale(2, RoundingMode.HALF_UP);

        BigDecimal gastos = nvl(req.gastosAdministrativos);
        BigDecimal acc = nvl(req.costoAccesorios);
        BigDecimal seg = nvl(req.costoSeguro);

        BigDecimal total = precioSinIva.add(iva).add(gastos).add(acc).add(seg).setScale(2, RoundingMode.HALF_UP);

        BigDecimal engancheMin = total.multiply(ENGANCHE_MIN).setScale(2, RoundingMode.HALF_UP);
        BigDecimal enganche = (req.enganche != null && req.enganche.compareTo(engancheMin) >= 0)
                ? req.enganche.setScale(2, RoundingMode.HALF_UP)
                : engancheMin;

        Cotizacion c = new Cotizacion();
        c.setVersion(ver);
        c.setCliente(cli);
        c.setFechaCotizacion(LocalDateTime.now());
        c.setPrecioSinIva(precioSinIva);
        c.setIva(iva);
        c.setGastosAdministrativos(gastos);
        c.setCostoAccesorios(acc);
        c.setCostoSeguro(seg);
        c.setCostoTotal(total);
        c.setEnganche(enganche);

        List<Cuota> proy = null;
        if (req.mesesFinanciamiento != null) {
            int n = req.mesesFinanciamiento;
            if (n < 24 || n > 60) throw new IllegalArgumentException("Meses de financiamiento inválidos (24 a 60).");
            c.setMesesFinanciamiento(n);
            c.setTasaAnual(TASA_ANUAL_PORC);
            proy = calcularProyeccion(total.subtract(enganche), n, TASA_ANUAL_DECIMAL);
        }

        c = cotizacionRepo.save(c);
        RespuestaCotizacion resp = new RespuestaCotizacion();
        resp.cotizacionId = c.getId();
        resp.modelo = ver.getModelo().getNombre();
        resp.version = ver.getNombre();
        resp.fechaCotizacion = c.getFechaCotizacion();

        resp.precioSinIva = precioSinIva;
        resp.iva = iva;
        resp.gastosAdministrativos = gastos;
        resp.costoAccesorios = acc;
        resp.costoSeguro = seg;
        resp.costoTotal = total;
        resp.enganche = enganche;
        resp.mesesFinanciamiento = c.getMesesFinanciamiento();
        resp.tasaAnual = c.getMesesFinanciamiento() == null ? null : TASA_ANUAL_PORC;
        resp.proyeccion = proy;

        return resp;
    }

    private List<Cuota> calcularProyeccion(BigDecimal principal, int meses, BigDecimal tasaAnualDecimal) {
        final int DECIMALES = 2;
        final RoundingMode REDONDEO = RoundingMode.HALF_UP;

        // Si no hay meses o el principal es cero no se calcula
        if (meses <= 0 || principal.compareTo(BigDecimal.ZERO) <= 0) {
            return new ArrayList<>();
        }

        // Tasa mensual
        BigDecimal tasaMensual = tasaAnualDecimal
                .divide(BigDecimal.valueOf(12), DECIMALES + 2, REDONDEO);

        // Si no hay interés, la cuota solo se divideentre los meses
        BigDecimal cuotaMensual;
        if (tasaMensual.compareTo(BigDecimal.ZERO) == 0) {
            cuotaMensual = principal.divide(BigDecimal.valueOf(meses), DECIMALES, REDONDEO);
        } else {
            // Fórmula de la cuota fija (PMT): P * r / (1 - (1+r)^-n)
            BigDecimal unoMasR = BigDecimal.ONE.add(tasaMensual);
            BigDecimal unoMasRAlMeses = unoMasR.pow(meses);
            BigDecimal denominador = BigDecimal.ONE.subtract(BigDecimal.ONE.divide(unoMasRAlMeses, DECIMALES + 2, REDONDEO));

            cuotaMensual = principal.multiply(tasaMensual)
                    .divide(denominador, DECIMALES, REDONDEO);
        }

        // Ahora se calculan las cuotas mes a mes
        List<Cuota> cuotas = new ArrayList<>();
        BigDecimal saldoPendiente = principal.setScale(DECIMALES, REDONDEO);

        for (int mes = 1; mes <= meses; mes++) {
            // Interés del mes
            BigDecimal interesMes = saldoPendiente.multiply(tasaMensual)
                    .setScale(DECIMALES, REDONDEO);

            BigDecimal capitalMes = cuotaMensual.subtract(interesMes)
                    .setScale(DECIMALES, REDONDEO);

            // Nuevo saldo
            saldoPendiente = saldoPendiente.subtract(capitalMes)
                    .max(BigDecimal.ZERO)
                    .setScale(DECIMALES, REDONDEO);


            Cuota cuota = new Cuota();
            cuota.mes = mes;
            cuota.pagoMensual = cuotaMensual;
            cuota.interes = interesMes;
            cuota.capital = capitalMes;
            cuota.saldoRestante = saldoPendiente;

            cuotas.add(cuota);
        }

        return cuotas;
    }

    private BigDecimal nvl(BigDecimal v) {
        return v == null ? BigDecimal.ZERO.setScale(2) : v.setScale(2, RoundingMode.HALF_UP);
    }
}
