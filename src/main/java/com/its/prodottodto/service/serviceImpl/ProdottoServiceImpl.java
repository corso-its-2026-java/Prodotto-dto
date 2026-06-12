package com.its.prodottodto.service.serviceImpl;

import com.its.prodottodto.ProdottoMapper;
import com.its.prodottodto.dto.ProdottoDTO;
import com.its.prodottodto.entity.Prodotto;
import com.its.prodottodto.repository.ProdottoRepository;
import com.its.prodottodto.service.ProdottoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProdottoServiceImpl implements ProdottoService {

    @Autowired // Dependency Injection: Spring fornisce l'istanza del Repository
    private ProdottoRepository prodottoRepository;

    public List<ProdottoDTO> ottieniTutti() {

        List<ProdottoDTO> listaProdottoDTO = new ArrayList<>();
        List<Prodotto> prodotti = prodottoRepository.findAll();
        for(Prodotto p : prodotti) {
            listaProdottoDTO.add(ProdottoMapper.toDTO(p));
        }
        return listaProdottoDTO;
    }

    @Override
    public ProdottoDTO inserisci(ProdottoDTO dto) {
        // Regola di business didattica: forziamo il nome in MAIUSCOLO prima di salvare
        if (dto.getNome() != null) {
            dto.setNome(dto.getNome().toUpperCase());
        }

        //Prodotto p = ProdottoMapper.toEntity(dto);
        Prodotto p = new Prodotto();
        p.setMarca(dto.getMarca());
        p.setPrezzoVendita(dto.getPrezzoVendita());
        p.setNome(dto.getNome());

        //Bonus per i più bravi
//        if(p.getPrezzo() > 50) {
//            Double sconto = (p.getPrezzo() * 10)/100;
//            p.setPrezzo(p.getPrezzo() - sconto);
//        }

        prodottoRepository.save(p);
        dto.setId(p.getId());

        return dto;

    }

    @Override
    public ProdottoDTO modifica(ProdottoDTO dto) {
        Prodotto prodotto = new Prodotto();
        Optional<Prodotto> prodottoOpt = prodottoRepository.findById(dto.getId());
        if (prodottoOpt.isPresent()) {
            prodotto = prodottoOpt.get();
            prodotto.setNome(dto.getNome().toUpperCase());
            prodotto.setPrezzoVendita(dto.getPrezzoVendita());
            prodotto.setMarca(dto.getMarca());
        }

        Prodotto p = prodottoRepository.save(prodotto);
        return ProdottoMapper.toDTO(p);
    }

    @Override
    public String delete(Long id) {
        if (prodottoRepository.existsById(id)) {
            prodottoRepository.deleteById(id);
            return "Prodotto eliminato";
        } else{
            return "Prodotto non trovato";
        }
    }
}