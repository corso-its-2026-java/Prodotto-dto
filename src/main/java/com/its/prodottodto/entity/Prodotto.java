package com.its.prodottodto.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "prodotto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Prodotto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String marca;
    private Double prezzoVendita;

    // CAMPI SENSIBILI DA NASCONDERE AL CLIENT
    private Double costoAcquisto;
    private String codiceFiscaleFornitore;
}