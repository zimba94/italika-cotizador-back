package com.italika.cotizador.service;


import com.italika.cotizador.dto.ModeloDTO;
import com.italika.cotizador.dto.VersionDTO;
import com.italika.cotizador.repo.ModeloMotocicletaRepositorio;
import com.italika.cotizador.repo.VersionMotocicletaRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CatalogoServicio {

    private final ModeloMotocicletaRepositorio modeloRepo;
    private final VersionMotocicletaRepositorio versionRepo;

    public CatalogoServicio(ModeloMotocicletaRepositorio modeloRepo, VersionMotocicletaRepositorio versionRepo) {
        this.modeloRepo = modeloRepo;
        this.versionRepo = versionRepo;
    }

    public List<ModeloDTO> listarModelos() {
        return modeloRepo.findAll().stream()
                .map(m -> new ModeloDTO(m.getId(), m.getNombre()))
                .toList();
    }

    public List<VersionDTO> listarVersionesPorModelo(Long modeloId) {
        return versionRepo.findByModelo_Id(modeloId).stream()
                .map(v -> new VersionDTO(
                        v.getId(),
                        v.getNombre(),
                        v.getPrecioBase(),
                        v.getModelo().getId()
                ))
                .toList();
    }

    public Optional<VersionDTO> obtenerVersion(Long versionId) {
        return versionRepo.findById(versionId)
                .map(v -> new VersionDTO(
                        v.getId(),
                        v.getNombre(),
                        v.getPrecioBase(),
                        v.getModelo().getId()
                ));
    }
}
