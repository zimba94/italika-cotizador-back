package com.italika.cotizador.dto;

import java.math.BigDecimal;

public class SolicitudCotizacion {
    public Long versionId;

    // Datos delcliente
    public String nombreCliente;
    public String telefonoCliente;
    public String correoCliente;

    public BigDecimal gastosAdministrativos;
    public BigDecimal costoAccesorios;
    public BigDecimal costoSeguro;

    public BigDecimal precioBasePersonalizado;

    public BigDecimal enganche;       // si es null, se calcula mínimo 10%
    public Integer mesesFinanciamiento; // 24..60, o null = contado
}
