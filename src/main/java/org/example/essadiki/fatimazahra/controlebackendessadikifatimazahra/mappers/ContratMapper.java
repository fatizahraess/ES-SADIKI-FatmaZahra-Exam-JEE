package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.mappers;

import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.ContratDTO;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.Contrat;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.ContratAuto;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.ContratHabitation;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.ContratSante;

public class ContratMapper {

    public static ContratDTO fromEntity(Contrat contrat) {
        if (contrat == null) return null;

        ContratDTO dto = new ContratDTO();
        dto.setId(contrat.getId());
        dto.setDateSouscription(contrat.getDateSouscription());
        dto.setStatut(contrat.getStatut() != null ? contrat.getStatut().name() : null);
        dto.setDateValidation(contrat.getDateValidation());
        dto.setMontantCotisation(contrat.getMontantCotisation());
        dto.setDureeContrat(contrat.getDureeContrat());
        dto.setTauxCouverture(contrat.getTauxCouverture());

        if (contrat.getClient() != null) {
            dto.setClientId(contrat.getClient().getId());
        }

        // Déterminer le type de contrat
        if (contrat instanceof ContratAuto) {
            dto.setTypeContrat("AUTO");
        } else if (contrat instanceof ContratHabitation) {
            dto.setTypeContrat("HABITATION");
        } else if (contrat instanceof ContratSante) {
            dto.setTypeContrat("SANTE");
        }

        return dto;
    }

    public static Contrat toEntity(ContratDTO dto) {
        if (dto == null) return null;

        // L'instanciation concrète sera faite dans les mappers spécifiques
        // Cette méthode est abstraite et ne sera pas utilisée directement
        return null;
    }
}