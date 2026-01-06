package com.example.msemprunt.model;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder @ToString
public class Livre {
    private Long idLivre;
    private String titre;
    private String auteur;
}
