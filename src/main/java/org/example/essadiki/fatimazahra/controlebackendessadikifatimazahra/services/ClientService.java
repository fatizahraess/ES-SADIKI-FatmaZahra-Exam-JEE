package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.services;

import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.ClientDTO;

import java.util.List;

public interface ClientService {

    ClientDTO saveClient(ClientDTO clientDTO);

    List<ClientDTO> getAllClients();

    ClientDTO getClientById(Long id);

    ClientDTO updateClient(Long id, ClientDTO clientDTO);

    void deleteClient(Long id);
}
