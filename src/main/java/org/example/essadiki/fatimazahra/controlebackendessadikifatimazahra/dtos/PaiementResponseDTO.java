package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos;

import lombok.Data;
import java.util.Date;

@Data
public class PaiementResponseDTO {
    private Long id;
    private Date datePaiement;
    private Double montant;
    private String typePaiement;
    private Long contratId;
    private String message;
}