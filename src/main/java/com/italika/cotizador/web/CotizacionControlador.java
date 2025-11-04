package com.italika.cotizador.web;

import com.italika.cotizador.dto.CotizacionListadoDTO;
import com.italika.cotizador.dto.RespuestaCotizacion;
import com.italika.cotizador.dto.SolicitudCotizacion;
import com.italika.cotizador.repo.CotizacionRepositorio;
import com.italika.cotizador.entity.Cotizacion;
import com.italika.cotizador.service.CotizacionConsultaServicio;
import com.italika.cotizador.service.CotizacionServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cotizaciones")
@CrossOrigin(origins = "http://localhost:4200")
public class CotizacionControlador {

    private final CotizacionServicio servicio;
    private final CotizacionConsultaServicio servicioConsulta;
    private final CotizacionRepositorio repo;

    public CotizacionControlador(CotizacionServicio servicio, CotizacionConsultaServicio servicioConsulta, CotizacionRepositorio repo) {
        this.servicio = servicio;
        this.servicioConsulta = servicioConsulta;
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<RespuestaCotizacion> crear(@RequestBody SolicitudCotizacion req) {
        return ResponseEntity.ok(servicio.crear(req));
    }

//    @GetMapping
//    public List<Long> listarIds() {
//        return repo.findAll().stream().map(Cotizacion::getId).toList();
//    }

    @GetMapping("/{id}/existe")
    public ResponseEntity<?> existe(@PathVariable Long id) {
        return repo.findById(id).<ResponseEntity<?>>map(c -> ResponseEntity.ok(c.getId()))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<CotizacionListadoDTO> listar() {
        return servicioConsulta.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CotizacionListadoDTO> obtener(@PathVariable Long id) {
        var dto = servicioConsulta.obtener(id);
        return (dto != null) ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }
}
