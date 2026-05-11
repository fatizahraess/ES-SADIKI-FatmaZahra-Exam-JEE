package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.services.impl;

import lombok.RequiredArgsConstructor;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.*;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.*;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.enums.*;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.exceptions.ResourceNotFoundException;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.mappers.*;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.repositories.*;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.services.ContratService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class ContratServiceImpl implements ContratService {

    private final ClientRepository clientRepository;
    private final ContratRepository contratRepository;
    private final ContratAutoRepository contratAutoRepository;
    private final ContratHabitationRepository contratHabitationRepository;
    private final ContratSanteRepository contratSanteRepository;
    private final PaiementRepository paiementRepository;

    // ========== GESTION DES CLIENTS ==========

    @Override
    public ClientDTO createClient(CreateClientRequestDTO request) {
        // Vérifier si l'email existe déjà
        Optional<Client> existingClient = clientRepository.findByEmail(request.getEmail());
        if (existingClient.isPresent()) {
            throw new RuntimeException("Un client avec cet email existe déjà");
        }

        Client client = new Client();
        client.setNom(request.getNom());
        client.setEmail(request.getEmail());

        Client savedClient = clientRepository.save(client);
        return ClientMapper.fromEntity(savedClient);
    }

    @Override
    public ClientDTO updateClient(Long id, UpdateClientRequestDTO request) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec l'id: " + id));

        client.setNom(request.getNom());
        client.setEmail(request.getEmail());

        Client updatedClient = clientRepository.save(client);
        return ClientMapper.fromEntity(updatedClient);
    }

    @Override
    public ClientDTO getClientById(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec l'id: " + id));
        return ClientMapper.fromEntity(client);
    }

    @Override
    public ClientDTO getClientByEmail(String email) {
        Client client = clientRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec l'email: " + email));
        return ClientMapper.fromEntity(client);
    }

    @Override
    public List<ClientDTO> getAllClients() {
        return clientRepository.findAll().stream()
                .map(ClientMapper::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteClient(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec l'id: " + id));
        clientRepository.delete(client);
    }

    @Override
    public Double getTotalCotisationsByClient(Long clientId) {
        return contratRepository.findByClientId(clientId).stream()
                .mapToDouble(Contrat::getMontantCotisation)
                .sum();
    }

    // ========== GESTION DES CONTRATS GÉNÉRIQUES ==========

    @Override
    public ContratDTO createContrat(ContratDTO contratDTO, Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé"));

        // Création d'un contrat générique (à éviter, utiliser les types spécifiques)
        throw new UnsupportedOperationException("Utilisez les méthodes spécifiques: createContratAuto, createContratHabitation, createContratSante");
    }

    @Override
    public ContratDTO getContratById(Long id) {
        Contrat contrat = contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat non trouvé avec l'id: " + id));
        return ContratMapper.fromEntity(contrat);
    }

    @Override
    public ContratDTO updateContrat(Long id, ContratDTO contratDTO) {
        Contrat contrat = contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat non trouvé"));

        contrat.setMontantCotisation(contratDTO.getMontantCotisation());
        contrat.setDureeContrat(contratDTO.getDureeContrat());
        contrat.setTauxCouverture(contratDTO.getTauxCouverture());

        return ContratMapper.fromEntity(contratRepository.save(contrat));
    }

    @Override
    public void deleteContrat(Long id) {
        Contrat contrat = contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat non trouvé"));
        contratRepository.delete(contrat);
    }

    @Override
    public List<ContratDTO> getContratsByClient(Long clientId) {
        return contratRepository.findByClientId(clientId).stream()
                .map(ContratMapper::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<ContratDTO> getContratsByStatut(String statut) {
        StatutContrat statutEnum = StatutContrat.valueOf(statut.toUpperCase());
        return contratRepository.findByStatut(statutEnum).stream()
                .map(ContratMapper::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<ContratDTO> getContratsByType(String type) {
        List<Contrat> contrats = new ArrayList<>();

        switch (type.toUpperCase()) {
            case "AUTO":
                contrats = new ArrayList<>(contratAutoRepository.findAll());
                break;
            case "HABITATION":
                contrats = new ArrayList<>(contratHabitationRepository.findAll());
                break;
            case "SANTE":
                contrats = new ArrayList<>(contratSanteRepository.findAll());
                break;
            default:
                return new ArrayList<>();
        }

        return contrats.stream()
                .map(ContratMapper::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public ContratDTO updateContratStatus(Long contratId, ContratStatusUpdateDTO statusUpdate) {
        Contrat contrat = contratRepository.findById(contratId)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat non trouvé"));

        StatutContrat nouveauStatut = StatutContrat.valueOf(statusUpdate.getStatut().toUpperCase());
        contrat.setStatut(nouveauStatut);

        if (nouveauStatut == StatutContrat.VALIDE) {
            contrat.setDateValidation(new Date());
        }

        if (nouveauStatut == StatutContrat.RESILIE) {
            contrat.setDateValidation(null);
        }

        return ContratMapper.fromEntity(contratRepository.save(contrat));
    }

    // ========== CONTRAT AUTO ==========

    @Override
    public ContratAutoDTO createContratAuto(ContratAutoDTO contratAutoDTO, Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé"));

        ContratAuto contrat = ContratAutoMapper.toEntity(contratAutoDTO);
        contrat.setClient(client);
        contrat.setDateSouscription(new Date());
        contrat.setStatut(StatutContrat.EN_COURS);

        ContratAuto savedContrat = contratAutoRepository.save(contrat);
        return ContratAutoMapper.fromEntity(savedContrat);
    }

    @Override
    public List<ContratAutoDTO> getAllContratsAuto() {
        return contratAutoRepository.findAll().stream()
                .map(ContratAutoMapper::fromEntity)
                .collect(Collectors.toList());
    }

    // ========== CONTRAT HABITATION ==========

    @Override
    public ContratHabitationDTO createContratHabitation(ContratHabitationDTO contratHabitationDTO, Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé"));

        ContratHabitation contrat = ContratHabitationMapper.toEntity(contratHabitationDTO);
        contrat.setClient(client);
        contrat.setDateSouscription(new Date());
        contrat.setStatut(StatutContrat.EN_COURS);

        ContratHabitation savedContrat = contratHabitationRepository.save(contrat);
        return ContratHabitationMapper.fromEntity(savedContrat);
    }

    @Override
    public List<ContratHabitationDTO> getAllContratsHabitation() {
        return contratHabitationRepository.findAll().stream()
                .map(ContratHabitationMapper::fromEntity)
                .collect(Collectors.toList());
    }

    // ========== CONTRAT SANTÉ ==========

    @Override
    public ContratSanteDTO createContratSante(ContratSanteDTO contratSanteDTO, Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé"));

        ContratSante contrat = ContratSanteMapper.toEntity(contratSanteDTO);
        contrat.setClient(client);
        contrat.setDateSouscription(new Date());
        contrat.setStatut(StatutContrat.EN_COURS);

        ContratSante savedContrat = contratSanteRepository.save(contrat);
        return ContratSanteMapper.fromEntity(savedContrat);
    }

    @Override
    public List<ContratSanteDTO> getAllContratsSante() {
        return contratSanteRepository.findAll().stream()
                .map(ContratSanteMapper::fromEntity)
                .collect(Collectors.toList());
    }

    // ========== GESTION DES PAIEMENTS ==========

    @Override
    public PaiementDTO addPaiement(Long contratId, PaiementRequestDTO paiementRequest) {
        Contrat contrat = contratRepository.findById(contratId)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat non trouvé"));

        Paiement paiement = new Paiement();
        paiement.setDatePaiement(paiementRequest.getDatePaiement());
        paiement.setMontant(paiementRequest.getMontant());
        paiement.setTypePaiement(TypePaiement.valueOf(paiementRequest.getTypePaiement().toUpperCase()));
        paiement.setContrat(contrat);

        Paiement savedPaiement = paiementRepository.save(paiement);
        return PaiementMapper.fromEntity(savedPaiement);
    }

    @Override
    public List<PaiementDTO> getPaiementsByContrat(Long contratId) {
        return paiementRepository.findByContratId(contratId).stream()
                .map(PaiementMapper::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<PaiementDTO> getPaiementsByClient(Long clientId) {
        return paiementRepository.findPaiementsByClientId(clientId).stream()
                .map(PaiementMapper::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public PaiementDTO getPaiementById(Long id) {
        Paiement paiement = paiementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paiement non trouvé"));
        return PaiementMapper.fromEntity(paiement);
    }

    @Override
    public void deletePaiement(Long id) {
        if (!paiementRepository.existsById(id)) {
            throw new ResourceNotFoundException("Paiement non trouvé");
        }
        paiementRepository.deleteById(id);
    }

    // ========== RECHERCHE ET FILTRES ==========

    @Override
    public List<ContratDTO> searchContrats(String keyword) {
        List<Contrat> allContrats = contratRepository.findAll();

        return allContrats.stream()
                .filter(contrat ->
                        contrat.getClient().getNom().toLowerCase().contains(keyword.toLowerCase()) ||
                                (contrat instanceof ContratAuto &&
                                        ((ContratAuto) contrat).getNumeroImmatriculation().contains(keyword)))
                .map(ContratMapper::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<ContratDTO> getContratsByMontantRange(Double min, Double max) {
        return contratRepository.findByMontantCotisationBetween(min, max).stream()
                .map(ContratMapper::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<ContratDTO> getContratsExpiringSoon(int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, days);
        Date expirationLimit = calendar.getTime();

        return contratRepository.findAll().stream()
                .filter(contrat -> {
                    Calendar contratCalendar = Calendar.getInstance();
                    contratCalendar.setTime(contrat.getDateSouscription());
                    contratCalendar.add(Calendar.MONTH, contrat.getDureeContrat());
                    Date expirationDate = contratCalendar.getTime();
                    return expirationDate.before(expirationLimit) &&
                            contrat.getStatut() != StatutContrat.RESILIE;
                })
                .map(ContratMapper::fromEntity)
                .collect(Collectors.toList());
    }

    // ========== VALIDATION ==========

    @Override
    public boolean validateContrat(Long contratId) {
        Contrat contrat = contratRepository.findById(contratId)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat non trouvé"));

        if (contrat.getStatut() == StatutContrat.EN_COURS) {
            contrat.setStatut(StatutContrat.VALIDE);
            contrat.setDateValidation(new Date());
            contratRepository.save(contrat);
            return true;
        }
        return false;
    }

    @Override
    public boolean resilierContrat(Long contratId, String raison) {
        Contrat contrat = contratRepository.findById(contratId)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat non trouvé"));

        if (contrat.getStatut() == StatutContrat.VALIDE || contrat.getStatut() == StatutContrat.EN_COURS) {
            contrat.setStatut(StatutContrat.RESILIE);
            contratRepository.save(contrat);
            System.out.println("Contrat résilié pour la raison: " + raison);
            return true;
        }
        return false;
    }

    // ========== STATISTIQUES ==========

    @Override
    public StatistiquesDTO getGlobalStatistics() {
        StatistiquesDTO stats = new StatistiquesDTO();

        stats.setTotalClients(clientRepository.count());
        stats.setTotalContrats(contratRepository.count());

        Map<String, Long> contratsParType = new HashMap<>();
        contratsParType.put("AUTO", contratAutoRepository.count());
        contratsParType.put("HABITATION", contratHabitationRepository.count());
        contratsParType.put("SANTE", contratSanteRepository.count());
        stats.setContratsParType(contratsParType);

        Map<String, Long> contratsParStatut = new HashMap<>();
        for (StatutContrat statut : StatutContrat.values()) {
            contratsParStatut.put(statut.name(), (long) contratRepository.findByStatut(statut).size());
        }
        stats.setContratsParStatut(contratsParStatut);

        Double totalPaiements = paiementRepository.findAll().stream()
                .mapToDouble(Paiement::getMontant)
                .sum();
        stats.setTotalPaiements(totalPaiements);

        Double moyenneCotisation = contratRepository.findAll().stream()
                .mapToDouble(Contrat::getMontantCotisation)
                .average()
                .orElse(0.0);
        stats.setMoyenneCotisation(moyenneCotisation);

        return stats;
    }

    @Override
    public List<Object[]> getContratsCountByType() {
        List<Object[]> results = new ArrayList<>();
        results.add(new Object[]{"AUTO", contratAutoRepository.count()});
        results.add(new Object[]{"HABITATION", contratHabitationRepository.count()});
        results.add(new Object[]{"SANTE", contratSanteRepository.count()});
        return results;
    }
}