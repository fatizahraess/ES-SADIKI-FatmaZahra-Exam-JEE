package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.repositories;

import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.Contrat;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.enums.StatutContrat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ContratRepository extends JpaRepository<Contrat, Long> {

    List<Contrat> findByClientId(Long clientId);

    List<Contrat> findByStatut(StatutContrat statut);

    List<Contrat> findByMontantCotisationBetween(Double min, Double max);
}