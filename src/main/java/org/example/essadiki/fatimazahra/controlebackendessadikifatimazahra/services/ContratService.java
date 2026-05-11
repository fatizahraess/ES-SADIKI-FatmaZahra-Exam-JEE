package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.services;

import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.*;
import java.util.List;

public interface ContratService {

    // ========== GESTION DES CLIENTS ==========
    ClientDTO createClient(CreateClientRequestDTO request);
    ClientDTO updateClient(Long id, UpdateClientRequestDTO request);
    ClientDTO getClientById(Long id);
    ClientDTO getClientByEmail(String email);
    List<ClientDTO> getAllClients();
    void deleteClient(Long id);
    Double getTotalCotisationsByClient(Long clientId);

    // ========== GESTION DES CONTRATS GÉNÉRIQUES ==========
    ContratDTO createContrat(ContratDTO contratDTO, Long clientId);
    ContratDTO getContratById(Long id);
    ContratDTO updateContrat(Long id, ContratDTO contratDTO);
    void deleteContrat(Long id);
    List<ContratDTO> getContratsByClient(Long clientId);
    List<ContratDTO> getContratsByStatut(String statut);
    List<ContratDTO> getContratsByType(String type);
    ContratDTO updateContratStatus(Long contratId, ContratStatusUpdateDTO statusUpdate);

    // ========== CONTRAT AUTO ==========
    ContratAutoDTO createContratAuto(ContratAutoDTO contratAutoDTO, Long clientId);
    List<ContratAutoDTO> getAllContratsAuto();

    // ========== CONTRAT HABITATION ==========
    ContratHabitationDTO createContratHabitation(ContratHabitationDTO contratHabitationDTO, Long clientId);
    List<ContratHabitationDTO> getAllContratsHabitation();

    // ========== CONTRAT SANTÉ ==========
    ContratSanteDTO createContratSante(ContratSanteDTO contratSanteDTO, Long clientId);
    List<ContratSanteDTO> getAllContratsSante();

    // ========== GESTION DES PAIEMENTS ==========
    PaiementDTO addPaiement(Long contratId, PaiementRequestDTO paiementRequest);
    List<PaiementDTO> getPaiementsByContrat(Long contratId);
    List<PaiementDTO> getPaiementsByClient(Long clientId);
    PaiementDTO getPaiementById(Long id);
    void deletePaiement(Long id);

    // ========== RECHERCHE ET FILTRES ==========
    List<ContratDTO> searchContrats(String keyword);
    List<ContratDTO> getContratsByMontantRange(Double min, Double max);
    List<ContratDTO> getContratsExpiringSoon(int days);

    // ========== VALIDATION ==========
    boolean validateContrat(Long contratId);
    boolean resilierContrat(Long contratId, String raison);

    // ========== STATISTIQUES ==========
    List<Object[]> getContratsCountByType();
}