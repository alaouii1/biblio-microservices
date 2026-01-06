package com.example.msemprunt.web;

import com.example.msemprunt.model.Etudiant;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "MS-ETUDIANT")
public interface EtudiantOpenFeign {
    @GetMapping("/etudiants")
    List<Etudiant> findAll();

    @GetMapping("/etudiants/{id}")
    Etudiant findById(@PathVariable Long id);
}
