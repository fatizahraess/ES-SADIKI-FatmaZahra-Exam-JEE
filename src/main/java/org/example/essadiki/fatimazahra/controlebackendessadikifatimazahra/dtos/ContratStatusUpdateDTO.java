package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos;

import lombok.Data;
import java.util.Date;

@Data
public class ContratStatusUpdateDTO {
    private String statut; // EN_COURS, VALIDE, RESILIE
    private Date dateValidation;
}