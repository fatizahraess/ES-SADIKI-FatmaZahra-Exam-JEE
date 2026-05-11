package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos;

import lombok.Data;
import java.util.Date;

@Data
public class PaiementDTO {
    private Long id;
    private Date datePaiement;
    private Double montant;
    private String typePaiement; // MENSUALITE, PAIEMENT_ANNUEL, PAIEMENT_EXCEPTIONNEL
    private Long contratId;
}