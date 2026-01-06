package com.example.mslivre;

import com.example.mslivre.entities.Livre;
import com.example.mslivre.repositories.LivreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MsLivreApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsLivreApplication.class, args);
    }

    @Bean
    CommandLineRunner start(LivreRepository livreRepository) {
        return args -> {
            livreRepository.save(Livre.builder().titre("Java").auteur("Oracle").build());
            livreRepository.save(Livre.builder().titre("Spring Boot").auteur("Pivotal").build());
            livreRepository.save(Livre.builder().titre("Microservices").auteur("Netflix").build());
        };
    }
}
