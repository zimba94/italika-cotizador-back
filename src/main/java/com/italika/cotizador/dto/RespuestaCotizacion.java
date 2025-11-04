package com.italika.cotizador.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class RespuestaCotizacion {
    public Long cotizacionId;
    public String modelo;
    public String version;
    public LocalDateTime fechaCotizacion;

    public BigDecimal precioSinIva;
    public BigDecimal iva;
    public BigDecimal gastosAdministrativos;
    public BigDecimal costoAccesorios;
    public BigDecimal costoSeguro;
    public BigDecimal costoTotal;

    public BigDecimal enganche;
    public Integer mesesFinanciamiento; // null si contado
    public BigDecimal tasaAnual;        // 12.5 si aplica

    public List<Cuota> proyeccion;      // null si contado
}
