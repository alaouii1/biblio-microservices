package com.example.msemprunt.entities;

import com.example.msemprunt.model.Etudiant;
import com.example.msemprunt.model.Livre;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder @ToString
public class Emprunt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEmprunt;
    private Long idEtudiant;
    private Long idLivre;
//    private LocalDate dateEmprunt;
//    private LocalDate dateReturn;
    private LocalDate dateEmprunt;

    @Transient
    private Etudiant etudiant;
    @Transient
    private Livre livre;
}
