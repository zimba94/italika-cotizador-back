package com.italika.cotizador.repo;

import com.italika.cotizador.entity.Cotizacion;
import com.italika.cotizador.dto.CotizacionListadoDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CotizacionRepositorio extends JpaRepository<Cotizacion, Long> {
    @Query("""
        select new com.italika.cotizador.dto.CotizacionListadoDTO(
            c.id,
            c.fechaCotizacion,
            cl.id,
            cl.nombre,
            cl.telefono,
            cl.correo,
            m.id,
            m.nombre,
            v.id,
            v.nombre,
            v.precioBase,
            c.precioSinIva,
            c.iva,
            c.gastosAdministrativos,
            c.costoAccesorios,
            c.costoSeguro,
            c.costoTotal,
            c.enganche,
            c.mesesFinanciamiento,
            c.tasaAnual
        )
        from Cotizacion c
          join c.cliente cl
          join c.version v
          join v.modelo m
        order by c.fechaCotizacion desc
        """)
    List<CotizacionListadoDTO> listarCotizacionesDTO();

    @Query("""
        select new com.italika.cotizador.dto.CotizacionListadoDTO(
            c.id,
            c.fechaCotizacion,

            cl.id,
            cl.nombre,
            cl.telefono,
            cl.correo,
            m.id,
            m.nombre,
            v.id,
            v.nombre,
            v.precioBase,
            c.precioSinIva,
            c.iva,
            c.gastosAdministrativos,
            c.costoAccesorios,
            c.costoSeguro,
            c.costoTotal,
            c.enganche,
            c.mesesFinanciamiento,
            c.tasaAnual
        )
        from Cotizacion c
          join c.cliente cl
          join c.version v
          join v.modelo m
        where c.id = :cotizacionId
        """)
    CotizacionListadoDTO obtenerCotizacionDTO(Long cotizacionId);
}
