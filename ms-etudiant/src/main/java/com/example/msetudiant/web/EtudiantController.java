package com.example.msetudiant.web;

import com.example.msetudiant.entities.Etudiant;
import com.example.msetudiant.repositories.EtudiantRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EtudiantController {

    private EtudiantRepository etudiantRepository;

    public EtudiantController(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }

    @GetMapping("/etudiants")
    public List<Etudiant> findAll() {
        return etudiantRepository.findAll();
    }

    @GetMapping("/etudiants/{id}")
    public Etudiant findById(@PathVariable Long id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    @PostMapping("/etudiants")
    public Etudiant save(@RequestBody Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }
}
