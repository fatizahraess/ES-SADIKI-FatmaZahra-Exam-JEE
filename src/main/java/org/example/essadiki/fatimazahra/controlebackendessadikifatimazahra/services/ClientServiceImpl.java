package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.services;

import lombok.RequiredArgsConstructor;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.ClientDTO;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.Client;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.mappers.ClientMapper;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.repositories.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;

    @Override
    public ClientDTO saveClient(ClientDTO clientDTO) {

        Client client = ClientMapper.fromDTO(clientDTO);

        Client savedClient = clientRepository.save(client);

        return ClientMapper.fromEntity(savedClient);
    }

    @Override
    public List<ClientDTO> getAllClients() {

        return clientRepository.findAll()
                .stream()
                .map(ClientMapper::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public ClientDTO getClientById(Long id) {

        Client client = clientRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Client introuvable"));

        return ClientMapper.fromEntity(client);
    }

    @Override
    public ClientDTO updateClient(Long id, ClientDTO clientDTO) {

        Client client = clientRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Client introuvable"));

        client.setNom(clientDTO.getNom());
        client.setEmail(clientDTO.getEmail());

        Client updatedClient = clientRepository.save(client);

        return ClientMapper.fromEntity(updatedClient);
    }

    @Override
    public void deleteClient(Long id) {

        clientRepository.deleteById(id);
    }
}
