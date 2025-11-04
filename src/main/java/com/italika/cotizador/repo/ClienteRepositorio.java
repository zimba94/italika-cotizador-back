package com.italika.cotizador.repo;

import com.italika.cotizador.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {}
