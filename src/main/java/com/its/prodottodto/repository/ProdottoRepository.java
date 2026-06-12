package com.its.prodottodto.repository;

import com.its.prodottodto.entity.Prodotto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdottoRepository extends JpaRepository<Prodotto, Long> {
    // Estendendo JpaRepository ereditiamo immediatamente i metodi:
    // .save(), .findAll(), .findById(), .deleteById()
}