package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos;

import lombok.Data;
import java.util.Date;

@Data
public class ContratDTO {
    private Long id;
    private Date dateSouscription;
    private String statut; // EN_COURS, VALIDE, RESILIE
    private Date dateValidation;
    private Double montantCotisation;
    private Integer dureeContrat;
    private Double tauxCouverture;
    private Long clientId;
    private String typeContrat; // "AUTO", "HABITATION", "SANTE"
}