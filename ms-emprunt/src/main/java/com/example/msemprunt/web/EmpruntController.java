package com.example.msemprunt.web;

import com.example.msemprunt.entities.Emprunt;
import com.example.msemprunt.model.Etudiant;
import com.example.msemprunt.model.Livre;
import com.example.msemprunt.repositories.EmpruntRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmpruntController {

    final private EmpruntRepository empruntRepository;
    final private EtudiantOpenFeign etudiantOpenFeign;
    final private LivreOpenFeign livreOpenFeign;

    public EmpruntController(EmpruntRepository empruntRepository,
                             EtudiantOpenFeign etudiantOpenFeign,
                             LivreOpenFeign livreOpenFeign) {
        this.empruntRepository = empruntRepository;
        this.etudiantOpenFeign = etudiantOpenFeign;
        this.livreOpenFeign = livreOpenFeign;
    }

    @GetMapping("/emprunts")
    public List<Emprunt> findAll() {
        List<Emprunt> emprunts = empruntRepository.findAll();
        List<Etudiant> etudiants = etudiantOpenFeign.findAll();
        List<Livre> livres = livreOpenFeign.findAll();

        for (Emprunt e : emprunts) {
            for (Etudiant et : etudiants) {
                if (et.getIdEtudiant() == e.getIdEtudiant()) {
                    e.setEtudiant(et);
                    break;
                }
            }
            for (Livre l : livres) {
                if (l.getIdLivre() == e.getIdLivre()) {
                    e.setLivre(l);
                    break;
                }
            }
        }
        return emprunts;
    }

    @GetMapping("/emprunts/{id}")
    public Emprunt findById(@PathVariable Long id) {
        Emprunt emprunt = empruntRepository.findById(id).orElse(null);
        if (emprunt != null) {
            emprunt.setEtudiant(etudiantOpenFeign.findById(emprunt.getIdEtudiant()));
            emprunt.setLivre(livreOpenFeign.findById(emprunt.getIdLivre()));
        }
        return emprunt;
    }

    @PostMapping("/emprunts")
    public Emprunt save(@RequestBody Emprunt emprunt) {
        return empruntRepository.save(emprunt);
    }
}
