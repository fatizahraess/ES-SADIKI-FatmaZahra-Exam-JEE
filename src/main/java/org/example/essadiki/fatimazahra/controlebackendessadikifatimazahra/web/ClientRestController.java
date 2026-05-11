package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.web;


import lombok.RequiredArgsConstructor;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.ClientDTO;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.CreateClientRequestDTO;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.services.ContratService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientRestController {

    private final ContratService contratService;

    @GetMapping
    public List<ClientDTO> getAllClients() {
        return contratService.getAllClients();
    }

    @GetMapping("/{id}")
    public ClientDTO getClientById(@PathVariable Long id) {
        return contratService.getClientById(id);
    }

    @GetMapping("/email/{email}")
    public ClientDTO getClientByEmail(@PathVariable String email) {
        return contratService.getClientByEmail(email);
    }

    @PostMapping
    public ClientDTO createClient(@RequestBody CreateClientRequestDTO request) {
        return contratService.createClient(request);
    }

    @PutMapping("/{id}")
    public ClientDTO updateClient(@PathVariable Long id, @RequestBody CreateClientRequestDTO request) {
        return contratService.updateClient(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id) {
        contratService.deleteClient(id);
    }

    @GetMapping("/{id}/total-cotisations")
    public Double getTotalCotisations(@PathVariable Long id) {
        return contratService.getTotalCotisationsByClient(id);
    }
}