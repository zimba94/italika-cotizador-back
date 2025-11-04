package com.italika.cotizador.dto;
import java.math.BigDecimal;

public record VersionDTO(Long id, String nombre, BigDecimal precioBase, Long modeloId) {

}
