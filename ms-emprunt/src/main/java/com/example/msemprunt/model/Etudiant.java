package com.example.msemprunt.model;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder @ToString
public class Etudiant {
    private Long idEtudiant;
    private String nom;
    private String email;
}
