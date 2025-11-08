package com.winemarket.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.winemarket.model.Vino;
import com.winemarket.repository.VinoRepository;

@RestController
@RequestMapping("/vinos")
public class VinoController {

    private final VinoRepository vinoRepository;

    public VinoController(VinoRepository vinoRepository){
        this.vinoRepository = vinoRepository;
    }

    @GetMapping
    public List<Vino> listAll() {
        return vinoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vino> getOne(@PathVariable Long id){
        return vinoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Vino create(@RequestBody Vino vino){
        return vinoRepository.save(vino);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vino> update(@PathVariable Long id, @RequestBody Vino vino){
        return vinoRepository.findById(id).map(v -> {
            v.setNombre(vino.getNombre());
            v.setTipo(vino.getTipo());
            v.setAnio(vino.getAnio());
            v.setPrecio(vino.getPrecio());
            v.setStock(vino.getStock());
            v.setDescripcion(vino.getDescripcion());
            return ResponseEntity.ok(vinoRepository.save(v));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        return vinoRepository.findById(id).map(v -> {
            vinoRepository.delete(v);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/filter")
    public List<Vino> filter(@RequestParam(required = false) String tipo,
                             @RequestParam(required = false) Integer anio,
                             @RequestParam(required = false) Long bodegaId){
        if(tipo != null) return vinoRepository.findByTipoIgnoreCase(tipo);
        if(anio != null) return vinoRepository.findByAnio(anio);
        if(bodegaId != null) return vinoRepository.findByBodegaId(bodegaId);
        return vinoRepository.findAll();
    }
}
