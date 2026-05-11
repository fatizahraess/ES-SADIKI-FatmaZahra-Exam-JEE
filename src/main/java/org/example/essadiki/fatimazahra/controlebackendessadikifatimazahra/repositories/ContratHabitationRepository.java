package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.repositories;

import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.ContratHabitation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContratHabitationRepository extends JpaRepository<ContratHabitation, Long> {
}