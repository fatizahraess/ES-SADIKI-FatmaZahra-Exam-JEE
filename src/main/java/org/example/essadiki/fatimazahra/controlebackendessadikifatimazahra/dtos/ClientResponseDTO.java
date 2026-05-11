package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos;

import lombok.Data;

@Data
public class ClientResponseDTO {
    private Long id;
    private String nom;
    private String email;
    private String message;
}