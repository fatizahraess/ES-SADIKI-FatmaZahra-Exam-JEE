package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.repositories;

import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.ContratSante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContratSanteRepository extends JpaRepository<ContratSante, Long> {
}