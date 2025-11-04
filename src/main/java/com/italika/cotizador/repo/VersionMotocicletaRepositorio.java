package com.italika.cotizador.repo;

import com.italika.cotizador.entity.VersionMotocicleta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VersionMotocicletaRepositorio extends JpaRepository<VersionMotocicleta, Long> {
    List<VersionMotocicleta> findByModelo_Id(Long modeloId);
}
