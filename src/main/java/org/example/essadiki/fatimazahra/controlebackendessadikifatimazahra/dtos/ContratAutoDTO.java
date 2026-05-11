package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ContratAutoDTO extends ContratDTO {
    private String numeroImmatriculation;
    private String marqueVehicule;
    private String modeleVehicule;
}