package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class ContratAuto extends Contrat {

    private String numeroImmatriculation;

    private String marqueVehicule;

    private String modeleVehicule;
}
