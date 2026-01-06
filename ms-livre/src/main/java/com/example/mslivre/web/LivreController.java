package com.example.mslivre.web;

import com.example.mslivre.entities.Livre;
import com.example.mslivre.repositories.LivreRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LivreController {

    private LivreRepository livreRepository;

    public LivreController(LivreRepository livreRepository) {
        this.livreRepository = livreRepository;
    }

    @GetMapping("/livres")
    public List<Livre> findAll() {
        return livreRepository.findAll();
    }

    @GetMapping("/livres/{id}")
    public Livre findById(@PathVariable Long id) {
        return livreRepository.findById(id).orElse(null);
    }

    @PostMapping("/livres")
    public Livre save(@RequestBody Livre livre) {
        return livreRepository.save(livre);
    }
}
