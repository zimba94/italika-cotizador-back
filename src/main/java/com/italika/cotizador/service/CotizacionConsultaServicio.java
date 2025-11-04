package com.italika.cotizador.service;

import com.italika.cotizador.dto.CotizacionListadoDTO;
import com.italika.cotizador.repo.CotizacionRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CotizacionConsultaServicio {

    private final CotizacionRepositorio repo;

    public CotizacionConsultaServicio(CotizacionRepositorio repo) {
        this.repo = repo;
    }

    public List<CotizacionListadoDTO> listar() {
        return repo.listarCotizacionesDTO();
    }

    public CotizacionListadoDTO obtener(Long id) {
        return repo.obtenerCotizacionDTO(id);
    }
}
