package com.winemarket.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.winemarket.model.Vino;

public interface VinoRepository extends JpaRepository<Vino, Long> {
    List<Vino> findByTipoIgnoreCase(String tipo);
    List<Vino> findByAnio(Integer anio);
    List<Vino> findByBodegaId(Long bodegaId);
}
