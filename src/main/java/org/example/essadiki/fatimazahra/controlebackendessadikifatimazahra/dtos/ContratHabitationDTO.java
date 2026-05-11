package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ContratHabitationDTO extends ContratDTO {
    private String typeLogement; // APPARTEMENT, MAISON, LOCAL_COMMERCIAL
    private String adresse;
    private Double superficie;
}