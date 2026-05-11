package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra;

import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.Client;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.repositories.ClientRepository;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.repositories.ContratRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ControleBackendEsSadikiFatimaZahraApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                ControleBackendEsSadikiFatimaZahraApplication.class,
                args
        );
    }

    @Bean
    CommandLineRunner start(
            ClientRepository clientRepository,
            ContratRepository contratRepository
    ) {

        return args -> {

            // Client 1
            Client c1 = new Client();
            c1.setNom("Fatima Zahra");
            c1.setEmail("fatima@gmail.com");
            clientRepository.save(c1);

            // Client 2
            Client c2 = new Client();
            c2.setNom("Ahmed Alaoui");
            c2.setEmail("ahmed@gmail.com");
            clientRepository.save(c2);

            // Client 3
            Client c3 = new Client();
            c3.setNom("Salma Bennani");
            c3.setEmail("salma@gmail.com");
            clientRepository.save(c3);

            // Client 4
            Client c4 = new Client();
            c4.setNom("Youssef Tazi");
            c4.setEmail("youssef@gmail.com");
            clientRepository.save(c4);

            System.out.println("4 clients ajoutés avec succès");
        };
    }
}