package com.example.msemprunt;

import com.example.msemprunt.entities.Emprunt;
import com.example.msemprunt.repositories.EmpruntRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
@EnableFeignClients
public class MsEmpruntApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsEmpruntApplication.class, args);
    }

    @Bean
    CommandLineRunner start(EmpruntRepository empruntRepository) {
        return args -> {
//            empruntRepository.save(Emprunt.builder().idEtudiant(1L).idLivre(1L).dateEmprunt(new LocalData()).build());
//            empruntRepository.save(Emprunt.builder().idEtudiant(2L).idLivre(2L).dateEmprunt(new Date()).build());
//            empruntRepository.save(Emprunt.builder().idEtudiant(3L).idLivre(3L).dateEmprunt(new Date()).build());

        };
    }
}
