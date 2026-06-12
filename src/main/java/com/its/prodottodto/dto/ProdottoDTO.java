package com.its.prodottodto.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProdottoDTO {
    private Long id;
    private String nome;
    private String marca;
    private Double prezzoVendita;
}
