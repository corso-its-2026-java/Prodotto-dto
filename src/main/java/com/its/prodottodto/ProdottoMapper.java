package com.its.prodottodto;

import com.its.prodottodto.dto.ProdottoDTO;
import com.its.prodottodto.entity.Prodotto;

public class ProdottoMapper {

    // Da Entity a DTO (Uscita verso il client)
    public static ProdottoDTO toDTO(Prodotto entity) {
        if (entity == null) return null;
        return ProdottoDTO.builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .marca(entity.getMarca())
                .prezzoVendita(entity.getPrezzoVendita())
                .build();
    }

    // Da DTO a Entity (Ingresso dal client)
    public static Prodotto toEntity(ProdottoDTO dto) {
        if (dto == null) return null;
        return Prodotto.builder()
                .id(dto.getId())
                .nome(dto.getNome())
                .marca(dto.getMarca())
                .prezzoVendita(dto.getPrezzoVendita())
                // I campi sensibili rimarranno null o gestiti dal database
                .build();
    }
}