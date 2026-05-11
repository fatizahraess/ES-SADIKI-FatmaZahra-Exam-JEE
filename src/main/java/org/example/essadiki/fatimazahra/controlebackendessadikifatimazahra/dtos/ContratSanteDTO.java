package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ContratSanteDTO extends ContratDTO {
    private String niveauCouverture; // BASIQUE, INTERMEDIAIRE, PREMIUM
    private Integer nombrePersonnesCouvertes;
}