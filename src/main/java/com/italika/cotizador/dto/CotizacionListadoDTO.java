package com.italika.cotizador.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CotizacionListadoDTO(
        Long id,
        LocalDateTime fechaCotizacion,

        Long clienteId,
        String clienteNombre,
        String clienteTelefono,
        String clienteCorreo,

        Long modeloId,
        String modeloNombre,
        Long versionId,
        String versionNombre,
        BigDecimal precioBase,
        BigDecimal precioSinIva,
        BigDecimal iva,
        BigDecimal gastosAdministrativos,
        BigDecimal costoAccesorios,
        BigDecimal costoSeguro,
        BigDecimal costoTotal,

        BigDecimal enganche,
        Integer mesesFinanciamiento,
        BigDecimal tasaAnual
) {}
