package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.mappers;

import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.ContratDTO;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.Contrat;

public class ContratMapper {

    public static ContratDTO fromEntity(Contrat contrat) {

        ContratDTO dto = new ContratDTO();

        dto.setId(contrat.getId());
        dto.setDateSouscription(contrat.getDateSouscription());
        dto.setStatut(contrat.getStatut());
        dto.setDateValidation(contrat.getDateValidation());
        dto.setMontantCotisation(contrat.getMontantCotisation());
        dto.setDureeContrat(contrat.getDureeContrat());
        dto.setTauxCouverture(contrat.getTauxCouverture());

        if (contrat.getClient() != null) {
            dto.setClientId(contrat.getClient().getId());
        }

        return dto;
    }
}
