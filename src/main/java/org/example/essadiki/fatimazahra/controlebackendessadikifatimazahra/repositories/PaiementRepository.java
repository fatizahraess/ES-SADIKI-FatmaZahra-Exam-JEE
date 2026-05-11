package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.repositories;

import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PaiementRepository extends JpaRepository<Paiement, Long> {

    List<Paiement> findByContratId(Long contratId);

    @Query("SELECT p FROM Paiement p WHERE p.contrat.client.id = :clientId")
    List<Paiement> findPaiementsByClientId(@Param("clientId") Long clientId);
}