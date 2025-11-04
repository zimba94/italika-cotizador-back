package com.italika.cotizador.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name = "cotizacion")
public class Cotizacion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "version_id")
    private VersionMotocicleta version;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @Column(name = "fecha_cotizacion")
    private LocalDateTime fechaCotizacion;

    @Column(name = "precio_sin_iva")    private BigDecimal precioSinIva;
    @Column(name = "iva")                   private BigDecimal iva;
    @Column(name = "gastos_administrativos") private BigDecimal gastosAdministrativos;
    @Column(name = "costo_accesorios")       private BigDecimal costoAccesorios;
    @Column(name = "costo_seguro")          private BigDecimal costoSeguro;
    @Column(name = "costo_total")            private BigDecimal costoTotal;

    @Column(name = "enganche")              private BigDecimal enganche;
    @Column(name = "meses_financiamiento")   private Integer mesesFinanciamiento; // null = contado
    @Column(name = "tasa_anual")             private BigDecimal tasaAnual;        // 12.5 (porcentaje)

    // getters/setters
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public VersionMotocicleta getVersion() { return version; }
    public void setVersion(VersionMotocicleta version) { this.version = version; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public LocalDateTime getFechaCotizacion() { return fechaCotizacion; }
    public void setFechaCotizacion(LocalDateTime fechaCotizacion) { this.fechaCotizacion = fechaCotizacion; }

    public BigDecimal getPrecioSinIva() { return precioSinIva; }
    public void setPrecioSinIva(BigDecimal precioSinIva) { this.precioSinIva = precioSinIva; }

    public BigDecimal getIva() { return iva; }
    public void setIva(BigDecimal iva) { this.iva = iva; }

    public BigDecimal getGastosAdministrativos() { return gastosAdministrativos; }
    public void setGastosAdministrativos(BigDecimal gastosAdministrativos) { this.gastosAdministrativos = gastosAdministrativos; }

    public BigDecimal getCostoAccesorios() { return costoAccesorios; }
    public void setCostoAccesorios(BigDecimal costoAccesorios) { this.costoAccesorios = costoAccesorios; }

    public BigDecimal getCostoSeguro() { return costoSeguro; }

    public void setCostoSeguro(BigDecimal costoSeguro) { this.costoSeguro = costoSeguro; }

    public BigDecimal getCostoTotal() { return costoTotal; }
    public void setCostoTotal(BigDecimal costoTotal) { this.costoTotal = costoTotal; }

    public BigDecimal getEnganche() { return enganche; }
    public void setEnganche(BigDecimal enganche) { this.enganche = enganche; }

    public Integer getMesesFinanciamiento() { return mesesFinanciamiento; }
    public void setMesesFinanciamiento(Integer mesesFinanciamiento) { this.mesesFinanciamiento = mesesFinanciamiento; }

    public BigDecimal getTasaAnual() { return tasaAnual; }

    public void setTasaAnual(BigDecimal tasaAnual) { this.tasaAnual = tasaAnual; }
}
