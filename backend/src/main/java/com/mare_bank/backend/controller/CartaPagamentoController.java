package com.mare_bank.backend.controller;

import com.mare_bank.backend.dto.*;
import com.mare_bank.backend.entity.CartaPagamento;
import com.mare_bank.backend.entity.TipologiaCarta;
import com.mare_bank.backend.entity.Utente;
import com.mare_bank.backend.mapper.CartePagamentoMapper;
import com.mare_bank.backend.repository.CartaPagamentoRepository;
import com.mare_bank.backend.repository.TipologiaCartaRepository;
import com.mare_bank.backend.repository.UtenteRepository;
import com.mare_bank.backend.service.CartaPagamentoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController //questa classe espone api rest
@RequestMapping("/api/carte")
public class CartaPagamentoController {

    private final CartaPagamentoService cartaService;
    private final UtenteRepository utenteRepo;
    private final CartaPagamentoRepository cartaRepo;
    private final CartePagamentoMapper cartaMapper;

    public CartaPagamentoController(CartaPagamentoService cartaService, UtenteRepository utenteRepo, CartaPagamentoRepository cartaRepo, CartePagamentoMapper cartaMapper) {
        this.cartaService = cartaService;
        this.utenteRepo = utenteRepo;
        this.cartaRepo = cartaRepo;
        this.cartaMapper = cartaMapper;
    }

    //get endpoints
    @GetMapping("/all") //ritorna tutte le carta
    public ResponseEntity<List<CarteEmailDTO>> getAllCarte() {
        return ResponseEntity.ok(cartaService.getAllcarte());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getCartaById(@PathVariable Long id) {

        // prendi email dalla sessione
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        //trova l’utente
        Utente utente = utenteRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utente non trovato"));

        //trova la carta
        CartaPagamento carta = cartaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Carta non trovata"));

        //verifica che la carta sia dell'utente loggato
        if (carta.getidUtente() != utente.getId()) {
            return ResponseEntity.status(403).body("Accesso negato: carta non tua");
        }

        //torna la carta se è sua
        return ResponseEntity.ok(cartaMapper.toDTO(carta));
    }

    @GetMapping("/get/numCarta/{numeroCarta}") //ritorna carta per numero
    public ResponseEntity<CartaPagamentoDTO> getUtenteByNumCarta(@PathVariable String numeroCarta) {
        CartaPagamentoDTO trovata = cartaService.getCartaByNumeroCarta(numeroCarta);
        return ResponseEntity.ok(trovata);
    }

    @GetMapping("/get/userID") //ritorna carta per id del propietario
    public ResponseEntity<List<CartaPagamentoDTO>> getCartaByUtenteId() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        Utente utente = utenteRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utente non trovato"));

        return ResponseEntity.ok(cartaService.getCartaByUtenteId(utente.getId()));
    }

    @GetMapping("/get/tipologia/{id}") //ritorna carte per id tipologia
    public ResponseEntity<List<CartaPagamentoDTO>> getCartaByTipologiaCartaId(@PathVariable Long id) {
        return ResponseEntity.ok(cartaService.getCartaByTipologiaCartaId(id));
    }

    @GetMapping("/get/tipologia-utente") //ritorna per tipologia carta e utente id
    public ResponseEntity<List<CartaPagamentoDTO>> getByTipologiaByUtente(@RequestParam Long idT, @RequestParam Long idU) {
        return ResponseEntity.ok(cartaService.getCartaByTipologiaByUtente(idT, idU));
    }

    //post endpoints
    /*@PostMapping("/post/create") //chiamata post per creare carta
    public ResponseEntity<CartaPagamentoDTO> creaCartaPagamento(@Valid @RequestBody CartaPagamentoDTO dto) {
        CartaPagamentoDTO creata = cartaService.creaCartaPagamento(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creata);
    }*/

    @PostMapping("/create")
    public ResponseEntity<?> creaCarta(@RequestBody CreaCartaDTO dto) {

        // email utente loggato
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        // delega al service
        CartaPagamentoDTO nuovaCarta = cartaService.creaCarta(dto, email);

        return ResponseEntity.ok(nuovaCarta);
    }

    //put endopoints
    @PutMapping("/update/{id}") //chiamata put per update
    public ResponseEntity<CartaPagamentoDTO> updateUtente(@PathVariable Long id, @Valid @RequestBody CartaPagamentoDTO dto) {
        CartaPagamentoDTO aggiornato = cartaService.updateCartaPagamento(id, dto);

        return ResponseEntity.ok(aggiornato);
    }

    //delete endpoints
    @DeleteMapping("/delete/{id}") //chiamata delete per delete
    public ResponseEntity<Void> deleteUtente(@PathVariable Long id) {
        cartaService.deleteCartaPagamento(id);
        return ResponseEntity.noContent().build();
    }
}
