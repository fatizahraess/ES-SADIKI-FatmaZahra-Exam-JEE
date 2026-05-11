package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.web;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.*;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.services.ContratService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contrats")
@RequiredArgsConstructor
@Tag(name = "Contrat Controller", description = "API pour la gestion des contrats d'assurance")
@CrossOrigin(origins = "http://localhost:4200")
public class ContratRestController {

    private final ContratService contratService;

    // ========== CONTRAT AUTO ==========

    @Operation(summary = "Créer un contrat automobile")
    @PostMapping("/auto/client/{clientId}")
    public ResponseEntity<ContratAutoDTO> createContratAuto(
            @Valid @RequestBody ContratAutoDTO contratAutoDTO,
            @PathVariable Long clientId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(contratService.createContratAuto(contratAutoDTO, clientId));
    }

    @Operation(summary = "Liste des contrats automobile")
    @GetMapping("/auto")
    public ResponseEntity<List<ContratDTO>> getAllContratsAuto() {
        return ResponseEntity.ok(contratService.getContratsByType("AUTO"));
    }

    // ========== CONTRAT HABITATION ==========

    @Operation(summary = "Créer un contrat habitation")
    @PostMapping("/habitation/client/{clientId}")
    public ResponseEntity<ContratHabitationDTO> createContratHabitation(
            @Valid @RequestBody ContratHabitationDTO contratHabitationDTO,
            @PathVariable Long clientId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(contratService.createContratHabitation(contratHabitationDTO, clientId));
    }

    @Operation(summary = "Liste des contrats habitation")
    @GetMapping("/habitation")
    public ResponseEntity<List<ContratDTO>> getAllContratsHabitation() {
        return ResponseEntity.ok(contratService.getContratsByType("HABITATION"));
    }

    // ========== CONTRAT SANTÉ ==========

    @Operation(summary = "Créer un contrat santé")
    @PostMapping("/sante/client/{clientId}")
    public ResponseEntity<ContratSanteDTO> createContratSante(
            @Valid @RequestBody ContratSanteDTO contratSanteDTO,
            @PathVariable Long clientId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(contratService.createContratSante(contratSanteDTO, clientId));
    }

    @Operation(summary = "Liste des contrats santé")
    @GetMapping("/sante")
    public ResponseEntity<List<ContratDTO>> getAllContratsSante() {
        return ResponseEntity.ok(contratService.getContratsByType("SANTE"));
    }

    // ========== RECHERCHE GÉNÉRIQUE ==========

    @Operation(summary = "Contrats par client")
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<ContratDTO>> getContratsByClient(@PathVariable Long clientId) {
        return ResponseEntity.ok(contratService.getContratsByClient(clientId));
    }

    @Operation(summary = "Contrats par statut")
    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<ContratDTO>> getContratsByStatut(@PathVariable String statut) {
        return ResponseEntity.ok(contratService.getContratsByStatut(statut));
    }

    @Operation(summary = "Contrats par type")
    @GetMapping("/type/{type}")
    public ResponseEntity<List<ContratDTO>> getContratsByType(@PathVariable String type) {
        return ResponseEntity.ok(contratService.getContratsByType(type));
    }

    @Operation(summary = "Contrat par ID")
    @GetMapping("/{id}")
    public ResponseEntity<ContratDTO> getContratById(@PathVariable Long id) {
        return ResponseEntity.ok(contratService.getContratById(id));
    }

    @Operation(summary = "Mettre à jour le statut du contrat")
    @PutMapping("/{id}/statut")
    public ResponseEntity<ContratDTO> updateContratStatus(
            @PathVariable Long id,
            @Valid @RequestBody ContratStatusUpdateDTO statusUpdate) {
        return ResponseEntity.ok(contratService.updateContratStatus(id, statusUpdate));
    }

    @Operation(summary = "Modifier un contrat")
    @PutMapping("/{id}")
    public ResponseEntity<ContratDTO> updateContrat(
            @PathVariable Long id,
            @RequestBody ContratDTO contratDTO) {
        return ResponseEntity.ok(contratService.updateContrat(id, contratDTO));
    }

    @Operation(summary = "Supprimer un contrat")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContrat(@PathVariable Long id) {
        contratService.deleteContrat(id);
        return ResponseEntity.noContent().build();
    }

    // ========== ACTIONS SPÉCIALES ==========

    @Operation(summary = "Valider un contrat")
    @PostMapping("/{id}/valider")
    public ResponseEntity<Boolean> validateContrat(@PathVariable Long id) {
        return ResponseEntity.ok(contratService.validateContrat(id));
    }

    @Operation(summary = "Résilier un contrat")
    @PostMapping("/{id}/resilier")
    public ResponseEntity<Boolean> resilierContrat(
            @PathVariable Long id,
            @RequestParam String raison) {
        return ResponseEntity.ok(contratService.resilierContrat(id, raison));
    }

    // ========== RECHERCHE AVANCÉE ==========

    @Operation(summary = "Recherche par mot-clé")
    @GetMapping("/search")
    public ResponseEntity<List<ContratDTO>> searchContrats(@RequestParam String keyword) {
        return ResponseEntity.ok(contratService.searchContrats(keyword));
    }

    @Operation(summary = "Contrats par fourchette de montant")
    @GetMapping("/montant-range")
    public ResponseEntity<List<ContratDTO>> getContratsByMontantRange(
            @RequestParam Double min,
            @RequestParam Double max) {
        return ResponseEntity.ok(contratService.getContratsByMontantRange(min, max));
    }

    @Operation(summary = "Contrats expirant prochainement")
    @GetMapping("/expiration/{days}")
    public ResponseEntity<List<ContratDTO>> getContratsExpiringSoon(@PathVariable int days) {
        return ResponseEntity.ok(contratService.getContratsExpiringSoon(days));
    }
}