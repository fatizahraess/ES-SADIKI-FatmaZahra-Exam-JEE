package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.dtos;

import lombok.Data;

@Data
public class DeleteResponseDTO {
    private Long id;
    private String message;
    private boolean deleted;
}