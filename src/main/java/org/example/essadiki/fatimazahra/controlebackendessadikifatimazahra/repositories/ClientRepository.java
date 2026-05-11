package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.repositories;

import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    Optional<Client> findByEmail(String email);
}