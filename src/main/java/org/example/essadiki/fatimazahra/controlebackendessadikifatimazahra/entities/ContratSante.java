package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.enums.NiveauCouverture;

@Entity
@Data
public class ContratSante extends Contrat {

    @Enumerated(EnumType.STRING)
    private NiveauCouverture niveauCouverture;

    private Integer nombrePersonnesCouvertes;
}