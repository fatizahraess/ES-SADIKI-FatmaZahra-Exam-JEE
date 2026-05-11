package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos;

import lombok.Data;
import java.util.Date;

@Data
public class PaiementRequestDTO {
    private Date datePaiement;
    private Double montant;
    private String typePaiement; // MENSUALITE, PAIEMENT_ANNUEL, PAIEMENT_EXCEPTIONNEL
}