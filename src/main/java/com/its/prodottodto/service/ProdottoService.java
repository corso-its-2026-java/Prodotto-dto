package com.its.prodottodto.service;

import com.its.prodottodto.dto.ProdottoDTO;
import com.its.prodottodto.entity.Prodotto;

import java.util.List;

public interface ProdottoService {

    List<ProdottoDTO> ottieniTutti();

    ProdottoDTO inserisci(ProdottoDTO dto);

    ProdottoDTO modifica(ProdottoDTO dto);

    String delete(Long id);
}