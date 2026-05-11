package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.web;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.PaiementDTO;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.PaiementRequestDTO;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.PaiementResponseDTO;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.services.ContratService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paiements")
@RequiredArgsConstructor
@Tag(name = "Paiement Controller", description = "API pour la gestion des paiements")
@CrossOrigin(origins = "http://localhost:4200")
public class PaiementRestController {

    private final ContratService contratService;

    @Operation(summary = "Ajouter un paiement à un contrat")
    @PostMapping("/contrat/{contratId}")
    public ResponseEntity<PaiementResponseDTO> addPaiement(
            @PathVariable Long contratId,
            @Valid @RequestBody PaiementRequestDTO paiementRequest) {

        PaiementDTO paiement = contratService.addPaiement(contratId, paiementRequest);

        PaiementResponseDTO response = new PaiementResponseDTO();
        response.setId(paiement.getId());
        response.setDatePaiement(paiement.getDatePaiement());
        response.setMontant(paiement.getMontant());
        response.setTypePaiement(paiement.getTypePaiement());
        response.setContratId(paiement.getContratId());
        response.setMessage("Paiement ajouté avec succès");

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Liste des paiements d'un contrat")
    @GetMapping("/contrat/{contratId}")
    public ResponseEntity<List<PaiementDTO>> getPaiementsByContrat(@PathVariable Long contratId) {
        return ResponseEntity.ok(contratService.getPaiementsByContrat(contratId));
    }

    @Operation(summary = "Liste des paiements d'un client")
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<PaiementDTO>> getPaiementsByClient(@PathVariable Long clientId) {
        return ResponseEntity.ok(contratService.getPaiementsByClient(clientId));
    }

    @Operation(summary = "Paiement par ID")
    @GetMapping("/{id}")
    public ResponseEntity<PaiementDTO> getPaiementById(@PathVariable Long id) {
        return ResponseEntity.ok(contratService.getPaiementById(id));
    }

    @Operation(summary = "Supprimer un paiement")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePaiement(@PathVariable Long id) {
        contratService.deletePaiement(id);
        return ResponseEntity.noContent().build();
    }
}