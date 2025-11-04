package com.italika.cotizador.entity;

import jakarta.persistence.*;

import java.util.List;


@Entity @Table(name = "modelo_motocicleta")
public class ModeloMotocicleta {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre") private String nombre;

    @OneToMany(mappedBy = "modelo", fetch = FetchType.LAZY)
    private List<VersionMotocicleta> versiones;

    public Long getId(){
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNombre() {
        return  nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
