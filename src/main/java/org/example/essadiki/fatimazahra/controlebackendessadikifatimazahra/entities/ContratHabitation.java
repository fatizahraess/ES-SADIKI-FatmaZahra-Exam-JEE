package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.enums.TypeLogement;

@Entity
@Data
public class ContratHabitation extends Contrat {

    @Enumerated(EnumType.STRING)
    private TypeLogement typeLogement;

    private String adresse;

    private Double superficie;
}
