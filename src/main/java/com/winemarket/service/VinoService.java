package com.winemarket.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.winemarket.model.Vino;
import com.winemarket.repository.VinoRepository;

@Service
public class VinoService {
    private final VinoRepository vinoRepository;

    public VinoService(VinoRepository vinoRepository){
        this.vinoRepository = vinoRepository;
    }

    public List<Vino> findAll(){ return vinoRepository.findAll(); }
    public Optional<Vino> findById(Long id){ return vinoRepository.findById(id); }
    public Vino save(Vino v){ return vinoRepository.save(v); }
    public void delete(Vino v){ vinoRepository.delete(v); }
}
