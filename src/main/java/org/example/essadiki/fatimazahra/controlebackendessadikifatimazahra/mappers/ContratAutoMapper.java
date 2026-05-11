package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.mappers;

import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.ContratAutoDTO;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.ContratAuto;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.enums.StatutContrat;

public class ContratAutoMapper {

    public static ContratAutoDTO fromEntity(ContratAuto contrat) {
        if (contrat == null) return null;

        ContratAutoDTO dto = new ContratAutoDTO();

        // Champs hérités de Contrat
        dto.setId(contrat.getId());
        dto.setDateSouscription(contrat.getDateSouscription());
        dto.setStatut(contrat.getStatut() != null ? contrat.getStatut().name() : null);
        dto.setDateValidation(contrat.getDateValidation());
        dto.setMontantCotisation(contrat.getMontantCotisation());
        dto.setDureeContrat(contrat.getDureeContrat());
        dto.setTauxCouverture(contrat.getTauxCouverture());

        // Champs spécifiques à ContratAuto avec les bons noms
        dto.setNumeroImmatriculation(contrat.getNumeroImmatriculation());
        dto.setMarqueVehicule(contrat.getMarqueVehicule());
        dto.setModeleVehicule(contrat.getModeleVehicule());

        if (contrat.getClient() != null) {
            dto.setClientId(contrat.getClient().getId());
        }
        dto.setTypeContrat("AUTO");

        return dto;
    }

    public static ContratAuto toEntity(ContratAutoDTO dto) {
        if (dto == null) return null;

        ContratAuto contrat = new ContratAuto();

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

        // Champs spécifiques à ContratAuto avec les bons noms
        contrat.setNumeroImmatriculation(dto.getNumeroImmatriculation());
        contrat.setMarqueVehicule(dto.getMarqueVehicule());
        contrat.setModeleVehicule(dto.getModeleVehicule());

        return contrat;
    }
}