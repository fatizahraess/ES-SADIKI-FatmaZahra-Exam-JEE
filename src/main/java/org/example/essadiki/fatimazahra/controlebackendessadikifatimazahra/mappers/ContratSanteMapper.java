package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.mappers;

import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.ContratSanteDTO;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.ContratSante;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.enums.NiveauCouverture;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.enums.StatutContrat;

public class ContratSanteMapper {

    public static ContratSanteDTO fromEntity(ContratSante contrat) {
        if (contrat == null) return null;

        ContratSanteDTO dto = new ContratSanteDTO();

        // Champs hérités de Contrat
        dto.setId(contrat.getId());
        dto.setDateSouscription(contrat.getDateSouscription());
        dto.setStatut(contrat.getStatut() != null ? contrat.getStatut().name() : null);
        dto.setDateValidation(contrat.getDateValidation());
        dto.setMontantCotisation(contrat.getMontantCotisation());
        dto.setDureeContrat(contrat.getDureeContrat());
        dto.setTauxCouverture(contrat.getTauxCouverture());

        // Champs spécifiques à ContratSante avec le bon nom
        dto.setNiveauCouverture(contrat.getNiveauCouverture() != null ? contrat.getNiveauCouverture().name() : null);
        dto.setNombrePersonnesCouvertes(contrat.getNombrePersonnesCouvertes());

        if (contrat.getClient() != null) {
            dto.setClientId(contrat.getClient().getId());
        }
        dto.setTypeContrat("SANTE");

        return dto;
    }

    public static ContratSante toEntity(ContratSanteDTO dto) {
        if (dto == null) return null;

        ContratSante contrat = new ContratSante();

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

        // Champs spécifiques à ContratSante avec le bon nom
        if (dto.getNiveauCouverture() != null) {
            contrat.setNiveauCouverture(NiveauCouverture.valueOf(dto.getNiveauCouverture()));
        }

        contrat.setNombrePersonnesCouvertes(dto.getNombrePersonnesCouvertes());

        return contrat;
    }
}