package com.example.msemprunt.web;

import com.example.msemprunt.model.Livre;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "MS-LIVRE")
public interface LivreOpenFeign {
    @GetMapping("/livres")
    List<Livre> findAll();

    @GetMapping("/livres/{id}")
    Livre findById(@PathVariable Long id);
}
