package com.winemarket.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.winemarket.model.Vino;

@Repository
public interface VinoRepository extends MongoRepository<Vino, String> {
	List<Vino> findByTipoIgnoreCase(String tipo);
	List<Vino> findByAnio(Integer anio);
	List<Vino> findByBodegaId(String bodegaId); // bodega id stored as String
	List<Vino> findByNombreContainingIgnoreCase(String fragment);
}
