package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos;

import lombok.Data;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.enums.StatutContrat;

import java.util.Date;

@Data
public class ContratDTO {

    private Long id;

    private Date dateSouscription;

    private StatutContrat statut;

    private Date dateValidation;

    private Double montantCotisation;

    private Integer dureeContrat;

    private Double tauxCouverture;

    private Long clientId;
}