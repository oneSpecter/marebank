package com.mare_bank.backend.controller;

import java.util.*;

import com.mare_bank.backend.dto.UtenteCartaPagamentoDTO;
import com.mare_bank.backend.dto.UtenteDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mare_bank.backend.service.UtenteService;

import jakarta.validation.Valid;

//vedere gli altri controller
@RestController
@RequestMapping("/api/utenti")
public class UtenteController {

    private final UtenteService utentiService;

    public UtenteController(UtenteService utentiService) {
        this.utentiService = utentiService;
    }

    //get endpoints
    @GetMapping("/all")
    public ResponseEntity<List<UtenteDTO>> getAll() {
        return ResponseEntity.ok(utentiService.getAllUtente());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<UtenteDTO> getUtenteById(@PathVariable Long id) {
        UtenteDTO trovato = utentiService.getUtenteById(id);
        return ResponseEntity.ok(trovato);
    }

    @GetMapping("/get/email/{email}")
    public ResponseEntity<UtenteDTO> getUtenteByEmail(@PathVariable String email) {
        UtenteDTO trovato = utentiService.getUtenteByEmail(email);
        return ResponseEntity.ok(trovato);
    }

    @GetMapping("/{id}/carte")
    public ResponseEntity<UtenteCartaPagamentoDTO> getUtenteCarte(@PathVariable Long id) {
        UtenteCartaPagamentoDTO dto = utentiService.getUtenteCartePagamento(id);
        return ResponseEntity.ok(dto);
    }

    //post endpoints non serve per ho il register
    /*@PostMapping("/post/create")
    public ResponseEntity<UtenteDTO> creaUtente(@Valid @RequestBody UtenteDTO dto) {
        UtenteDTO creato = utentiService.creaUtente(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creato);
    }*/

    //put endopoints
    @PutMapping("/update/{id}")
    public ResponseEntity<UtenteDTO> updateUtente(@PathVariable Long id, @Valid @RequestBody UtenteDTO dto) {
        UtenteDTO aggiornato = utentiService.updateUtente(id, dto);

        return ResponseEntity.ok(aggiornato);
    }

    //patch endpoints
    @PatchMapping("/patch/{id}")
    public ResponseEntity<UtenteDTO> partialUpdateUtente(@PathVariable Long id, @Valid @RequestBody Map<String, Object> dto){
        UtenteDTO aggiornato = utentiService.partialUpdateUtente(id, dto);

        return ResponseEntity.noContent().build();
    }

    //delete endpoints
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUtente(@PathVariable Long id) {
        utentiService.deleteUtente(id);
        return ResponseEntity.noContent().build();
    }
}
