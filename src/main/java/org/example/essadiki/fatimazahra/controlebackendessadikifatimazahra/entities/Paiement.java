package org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.entities;

import jakarta.persistence.*;
import lombok.Data;
import org.example.essadiki.fatimazahra.controlebackendessadikifatimazahra.enums.TypePaiement;

import java.util.Date;

@Entity
@Data
public class Paiement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Date datePaiement;

    private Double montant;

    @Enumerated(EnumType.STRING)
    private TypePaiement typePaiement;

    @ManyToOne
    private Contrat contrat;
}
