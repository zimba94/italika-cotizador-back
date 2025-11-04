package com.italika.cotizador.web;


import com.italika.cotizador.dto.ModeloDTO;
import com.italika.cotizador.dto.VersionDTO;
import com.italika.cotizador.service.CatalogoServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalogos")
@CrossOrigin(origins = "http://localhost:4200") // ajusta si tu front usa otro host/puerto
public class CatalogoControlador {

    private final CatalogoServicio servicio;

    public CatalogoControlador(CatalogoServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/modelos")
    public List<ModeloDTO> modelos() {
        return servicio.listarModelos();
    }

    @GetMapping("/modelos/{modeloId}/versiones")
    public List<VersionDTO> versionesPorModelo(@PathVariable Long modeloId) {
        return servicio.listarVersionesPorModelo(modeloId);
    }

    @GetMapping("/versiones/{versionId}")
    public ResponseEntity<VersionDTO> version(@PathVariable Long versionId) {
        return servicio.obtenerVersion(versionId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
