package com.mare_bank.backend.controller;

import com.mare_bank.backend.dto.CreaTransazioneDTO;
import com.mare_bank.backend.dto.TransazioneDTO;
import com.mare_bank.backend.dto.TransazioniUtenteDTO;
import com.mare_bank.backend.entity.CartaPagamento;
import com.mare_bank.backend.entity.Utente;
import com.mare_bank.backend.mapper.CartePagamentoMapper;
import com.mare_bank.backend.repository.CartaPagamentoRepository;
import com.mare_bank.backend.repository.UtenteRepository;
import com.mare_bank.backend.service.TransazioneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

//vedere gli altri controller
@RestController
@RequestMapping("/api/trans")
public class TransazioneController {

    private final TransazioneService transService;
    private final UtenteRepository utenteRepo;

    public TransazioneController(TransazioneService transService, UtenteRepository utenteRepo, CartaPagamentoRepository cartaRepo, CartePagamentoMapper cartaMapper) {
        this.transService = transService;
        this.utenteRepo = utenteRepo;
    }

    //get endpoints
    @GetMapping("/all")
    public ResponseEntity<List<TransazioniUtenteDTO>> getAllTrans() {
        return ResponseEntity.ok(transService.getAllTrans());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<TransazioneDTO> getTransById(@PathVariable Long id) {
        return ResponseEntity.ok(transService.getTransById(id));
    }

    @GetMapping("/get/maggiore")
    public ResponseEntity<List<TransazioneDTO>> getTransImportMaggioreOf(@RequestParam BigDecimal req) {
        return ResponseEntity.ok(transService.getTransImportMaggioreof(req));
    }

    @GetMapping("/get/minimo")
    public ResponseEntity<List<TransazioneDTO>> getTransImportMinoreOf(@RequestParam BigDecimal req) {
        return ResponseEntity.ok(transService.getTransImportMinoreOf(req));
    }

    @GetMapping("/get/cartaId/{idCarta}")
    public ResponseEntity<List<TransazioneDTO>> getTransFromCartaId(@PathVariable Long idCarta) {
        return ResponseEntity.ok(transService.getTransFromCartaId(idCarta));
    }

    //get per mostrare tutte le transazioni di tutte le carte dell'utente loggato
    @GetMapping("/get/movimenti")
    public ResponseEntity<?> getMovimentiUtente() {

        // Recupera email utente loggato
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        // Trova utente
        Utente utente = utenteRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utente non trovato"));

        // Ottieni tutti i movimenti
        List<TransazioneDTO> movimenti = transService.getMovimentiUtente(utente.getId());

        return ResponseEntity.ok(movimenti);
    }


    //post endpoints
    @PostMapping("/post/create")
    public ResponseEntity<CreaTransazioneDTO> creaTrans(@RequestBody CreaTransazioneDTO dto) {
        CreaTransazioneDTO creata = transService.creaTrans(dto);
        return ResponseEntity
                .ok(creata);
    }
}
