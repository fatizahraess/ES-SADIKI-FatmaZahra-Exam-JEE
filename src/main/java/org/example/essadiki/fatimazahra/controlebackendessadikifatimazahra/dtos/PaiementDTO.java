package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos;

import lombok.Data;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.enums.TypePaiement;

import java.util.Date;

@Data
public class PaiementDTO {

    private Long id;

    private Date datePaiement;

    private Double montant;

    private TypePaiement typePaiement;

    private Long contratId;
}