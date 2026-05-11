package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.web;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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
@RequestMapping("/api/clients")
@RequiredArgsConstructor
@Tag(name = "Client Controller", description = "API pour la gestion des clients d'assurance")
@CrossOrigin(origins = "http://localhost:4200")
public class ClientRestController {

    private final ContratService contratService;

    @Operation(summary = "Récupérer tous les clients", description = "Retourne la liste complète des clients")
    @ApiResponse(responseCode = "200", description = "Liste récupérée avec succès")
    @GetMapping
    public ResponseEntity<List<ClientDTO>> getAllClients() {
        return ResponseEntity.ok(contratService.getAllClients());
    }

    @Operation(summary = "Récupérer un client par son ID", description = "Retourne un client spécifique")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Client trouvé"),
            @ApiResponse(responseCode = "404", description = "Client non trouvé")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ClientDTO> getClientById(
            @Parameter(description = "ID du client") @PathVariable Long id) {
        return ResponseEntity.ok(contratService.getClientById(id));
    }

    @Operation(summary = "Récupérer un client par son email")
    @GetMapping("/email/{email}")
    public ResponseEntity<ClientDTO> getClientByEmail(@PathVariable String email) {
        return ResponseEntity.ok(contratService.getClientByEmail(email));
    }

    @Operation(summary = "Créer un nouveau client")
    @ApiResponse(responseCode = "201", description = "Client créé avec succès")
    @PostMapping
    public ResponseEntity<ClientResponseDTO> createClient(@Valid @RequestBody CreateClientRequestDTO request) {
        ClientDTO client = contratService.createClient(request);
        ClientResponseDTO response = new ClientResponseDTO();
        response.setId(client.getId());
        response.setNom(client.getNom());
        response.setEmail(client.getEmail());
        response.setMessage("Client créé avec succès");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Mettre à jour un client")
    @PutMapping("/{id}")
    public ResponseEntity<ClientResponseDTO> updateClient(
            @PathVariable Long id,
            @Valid @RequestBody UpdateClientRequestDTO request) {
        ClientDTO client = contratService.updateClient(id, request);
        ClientResponseDTO response = new ClientResponseDTO();
        response.setId(client.getId());
        response.setNom(client.getNom());
        response.setEmail(client.getEmail());
        response.setMessage("Client mis à jour avec succès");
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Supprimer un client")
    @ApiResponse(responseCode = "204", description = "Client supprimé avec succès")
    @DeleteMapping("/{id}")
    public ResponseEntity<DeleteResponseDTO> deleteClient(@PathVariable Long id) {
        contratService.deleteClient(id);
        DeleteResponseDTO response = new DeleteResponseDTO();
        response.setId(id);
        response.setDeleted(true);
        response.setMessage("Client supprimé avec succès");
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Total des cotisations d'un client")
    @GetMapping("/{id}/total-cotisations")
    public ResponseEntity<Double> getTotalCotisations(@PathVariable Long id) {
        return ResponseEntity.ok(contratService.getTotalCotisationsByClient(id));
    }
}