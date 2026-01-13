package com.mare_bank.backend.controller;

import com.mare_bank.backend.dto.TipologiaCartaDTO;
import com.mare_bank.backend.dto.TransazioneDTO;
import com.mare_bank.backend.service.TipologiaCartaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//vedere gli altri controller
@RestController
@RequestMapping("/api/tipologiaCarte")
public class TipologiaCartaController {

    private final TipologiaCartaService tipoService;

    public TipologiaCartaController(TipologiaCartaService tipoService) {
        this.tipoService = tipoService;
    }

    //Get endpoints
    @GetMapping("/all")
    public ResponseEntity<List<TipologiaCartaDTO>> getAll() {
        return ResponseEntity.ok(tipoService.getAllTipologie());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<TipologiaCartaDTO> getById(@PathVariable Long id) {
        return  ResponseEntity.ok(tipoService.getTipologiaById(id));
    }

    @GetMapping("/get/nome/{nome}")
    public ResponseEntity<TipologiaCartaDTO> getByNome(@PathVariable String nome) {
        return ResponseEntity.ok(tipoService.getTipologiaByNome(nome));
    }

    //Post endpoints
    @PostMapping("/post/create")
    public ResponseEntity<TipologiaCartaDTO> creaTipologiaCarta(@Valid @RequestBody TipologiaCartaDTO dto) {
        TipologiaCartaDTO creata = tipoService.creaTipologiaCarta(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creata); //201
    }

    //Put endopoints
    @PutMapping("/update/{id}")
    public ResponseEntity<TipologiaCartaDTO> updateTipologiaCarta(@PathVariable long id, @Valid @RequestBody TipologiaCartaDTO dto) {
        TipologiaCartaDTO updated = tipoService.updateTipologiaCarta(id, dto);

        return ResponseEntity.noContent().build();
    }

    //Delete endpoints
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteTipologiaCarta(@PathVariable Long id) {
        tipoService.deleteTipologiaCarta(id);
        return ResponseEntity.noContent().build();
    }
}
