package com.italika.cotizador.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity @Table(name = "version_motocicleta")
public class VersionMotocicleta {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "modelo_id")
    private ModeloMotocicleta modelo;

    @Column(name = "nombre")      private String nombre;
    @Column(name = "precio_base") private BigDecimal precioBase;

    public Long getId() {
        return id;

    }
    public void setId(Long id) {
        this.id = id;
    }

    public ModeloMotocicleta getModelo() {
        return modelo;
    }
    public void setModelo(ModeloMotocicleta modelo) {
        this.modelo = modelo;

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getPrecioBase() {
        return precioBase;
    }
    public void setPrecioBase(BigDecimal precioBase) {
        this.precioBase = precioBase;
    }
}
