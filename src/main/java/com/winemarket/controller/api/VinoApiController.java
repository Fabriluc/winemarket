package com.winemarket.controller.api;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.winemarket.dto.VinoDTO;
import com.winemarket.model.Vino;
import com.winemarket.model.User;
import com.winemarket.repository.UserRepository;
import com.winemarket.service.VinoService;

@RestController
@RequestMapping("/api/vinos")
public class VinoApiController {

    private final VinoService vinoService;
    private final UserRepository userRepository;

    public VinoApiController(VinoService vinoService, UserRepository userRepository){
        this.vinoService = vinoService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<VinoDTO> listAll(){
        return vinoService.findAll().stream().map(VinoDTO::fromEntity).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VinoDTO> getOne(@PathVariable String id){
        return vinoService.findById(id).map(v -> ResponseEntity.ok(VinoDTO.fromEntity(v)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<VinoDTO> create(@RequestBody VinoDTO dto){
        Vino v = dto.toEntity();
        // dto.getBodegaId() can be Long or String in some DTO implementations; normalize to String
        String bodegaId = dto.getBodegaId() == null ? null : String.valueOf(dto.getBodegaId());
        if (bodegaId != null){
            userRepository.findById(bodegaId).ifPresent(v::setBodega);
        }
        Vino saved = vinoService.save(v);
        return ResponseEntity.ok(VinoDTO.fromEntity(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VinoDTO> update(@PathVariable String id, @RequestBody VinoDTO dto){
        return vinoService.findById(id).map(existing -> {
            existing.setNombre(dto.getNombre());
            existing.setTipo(dto.getTipo());
            existing.setAnio(dto.getAnio());
            existing.setPrecio(dto.getPrecio());
            existing.setStock(dto.getStock());
            existing.setDescripcion(dto.getDescripcion());
            existing.setImagenUrl(dto.getImagenUrl());
            String bodegaId = dto.getBodegaId() == null ? null : String.valueOf(dto.getBodegaId());
            if (bodegaId != null) userRepository.findById(bodegaId).ifPresent(existing::setBodega);
            Vino saved = vinoService.save(existing);
            return ResponseEntity.ok(VinoDTO.fromEntity(saved));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id){
        return vinoService.findById(id).map(v -> {
            vinoService.delete(v);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
