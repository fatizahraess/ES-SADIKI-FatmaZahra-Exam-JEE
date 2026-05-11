package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.mappers;

import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos.ClientDTO;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities.Client;

public class ClientMapper {

    public static ClientDTO fromEntity(Client client) {

        ClientDTO dto = new ClientDTO();

        dto.setId(client.getId());
        dto.setNom(client.getNom());
        dto.setEmail(client.getEmail());

        return dto;
    }

    public static Client fromDTO(ClientDTO dto) {

        Client client = new Client();

        client.setId(dto.getId());
        client.setNom(dto.getNom());
        client.setEmail(dto.getEmail());

        return client;
    }
}