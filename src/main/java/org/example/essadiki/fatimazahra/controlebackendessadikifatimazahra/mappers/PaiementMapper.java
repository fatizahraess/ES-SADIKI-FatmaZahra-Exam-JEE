package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.mappers;

import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.PaiementDTO;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.Paiement;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.enums.TypePaiement;

public class PaiementMapper {

    public static PaiementDTO fromEntity(Paiement paiement) {
        if (paiement == null) return null;

        PaiementDTO dto = new PaiementDTO();
        dto.setId(paiement.getId());
        dto.setDatePaiement(paiement.getDatePaiement());
        dto.setMontant(paiement.getMontant());
        dto.setTypePaiement(paiement.getTypePaiement() != null ? paiement.getTypePaiement().name() : null);

        if (paiement.getContrat() != null) {
            dto.setContratId(paiement.getContrat().getId());
        }

        return dto;
    }

    public static Paiement toEntity(PaiementDTO dto) {
        if (dto == null) return null;

        Paiement paiement = new Paiement();
        paiement.setId(dto.getId());
        paiement.setDatePaiement(dto.getDatePaiement());
        paiement.setMontant(dto.getMontant());

        if (dto.getTypePaiement() != null) {
            paiement.setTypePaiement(TypePaiement.valueOf(dto.getTypePaiement()));
        }

        return paiement;
    }
}