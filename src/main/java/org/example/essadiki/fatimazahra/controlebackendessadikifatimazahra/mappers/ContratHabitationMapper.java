package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.mappers;

import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.ContratHabitationDTO;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.ContratHabitation;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.enums.StatutContrat;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.enums.TypeLogement;

public class ContratHabitationMapper {

    public static ContratHabitationDTO fromEntity(ContratHabitation contrat) {
        if (contrat == null) return null;

        ContratHabitationDTO dto = new ContratHabitationDTO();

        // Champs hérités de Contrat
        dto.setId(contrat.getId());
        dto.setDateSouscription(contrat.getDateSouscription());
        dto.setStatut(contrat.getStatut() != null ? contrat.getStatut().name() : null);
        dto.setDateValidation(contrat.getDateValidation());
        dto.setMontantCotisation(contrat.getMontantCotisation());
        dto.setDureeContrat(contrat.getDureeContrat());
        dto.setTauxCouverture(contrat.getTauxCouverture());

        // Champs spécifiques à ContratHabitation
        dto.setTypeLogement(contrat.getTypeLogement() != null ? contrat.getTypeLogement().name() : null);
        dto.setAdresse(contrat.getAdresse());
        dto.setSuperficie(contrat.getSuperficie());

        if (contrat.getClient() != null) {
            dto.setClientId(contrat.getClient().getId());
        }
        dto.setTypeContrat("HABITATION");

        return dto;
    }

    public static ContratHabitation toEntity(ContratHabitationDTO dto) {
        if (dto == null) return null;

        ContratHabitation contrat = new ContratHabitation();

        // Champs hérités de Contrat
        contrat.setId(dto.getId());
        contrat.setDateSouscription(dto.getDateSouscription());

        if (dto.getStatut() != null) {
            contrat.setStatut(StatutContrat.valueOf(dto.getStatut()));
        }

        contrat.setDateValidation(dto.getDateValidation());
        contrat.setMontantCotisation(dto.getMontantCotisation());
        contrat.setDureeContrat(dto.getDureeContrat());
        contrat.setTauxCouverture(dto.getTauxCouverture());

        // Champs spécifiques à ContratHabitation
        if (dto.getTypeLogement() != null) {
            contrat.setTypeLogement(TypeLogement.valueOf(dto.getTypeLogement()));
        }

        contrat.setAdresse(dto.getAdresse());
        contrat.setSuperficie(dto.getSuperficie());

        return contrat;
    }
}