package com.its.prodottodto.controller;



import com.its.prodottodto.dto.ProdottoDTO;
import com.its.prodottodto.entity.Prodotto;
import com.its.prodottodto.service.ProdottoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/prodotti")
// @Tag dà un nome e una descrizione al gruppo di API nello Swagger
@Tag(name = "Prodotto", description = "API per la gestione dei prodotti")
public class ProdottoController {

    @Autowired // Iniezione del Service
    private ProdottoService prodottoService;

    @GetMapping
    // @Operation descrive cosa fa il singolo endpoint
    @Operation(summary = "Elenco prodotti", description = "Recupera la lista di tutti i prodotti")
    public ResponseEntity<List<ProdottoDTO>> getAll() {
        return ResponseEntity.ok(prodottoService.ottieniTutti());
    }

    @PostMapping("/salva")
    @Operation(summary = "Salva prodotto", description = "Salva un nuovo prodotto")
    public ResponseEntity<ProdottoDTO> create(@RequestBody ProdottoDTO dto) {
        return ResponseEntity.ok(prodottoService.inserisci(dto));
    }

    @PutMapping("/modifica")
    @Operation(summary = "Modifica prodotto", description = "Modifica un prodotto")
    public ResponseEntity<ProdottoDTO> update(@RequestBody ProdottoDTO dto) {
        return ResponseEntity.ok(prodottoService.modifica(dto));
    }

    @DeleteMapping("/elimina/{id}")
    @Operation(summary = "Elimina prodotto", description = "Elimina un prodotto")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return ResponseEntity.ok(prodottoService.delete(id));
    }
}