package com.example.msetudiant;

import com.example.msetudiant.entities.Etudiant;
import com.example.msetudiant.repositories.EtudiantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MsEtudiantApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsEtudiantApplication.class, args);
    }

    @Bean
    CommandLineRunner start(EtudiantRepository etudiantRepository) {
        return args -> {
            etudiantRepository.save(Etudiant.builder().nom("Ahmed").email("ahmed@gmail.com").build());
            etudiantRepository.save(Etudiant.builder().nom("Sara").email("sara@gmail.com").build());
            etudiantRepository.save(Etudiant.builder().nom("Youssef").email("youssef@gmail.com").build());
        };
    }
}
