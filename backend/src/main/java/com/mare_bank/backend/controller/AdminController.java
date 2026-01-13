package com.mare_bank.backend.controller;

import com.mare_bank.backend.dto.RegisterDTO;
import com.mare_bank.backend.dto.UtenteDTO;
import com.mare_bank.backend.entity.Utente;
import com.mare_bank.backend.repository.UtenteRepository;
import com.mare_bank.backend.service.UtenteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UtenteRepository repo;
    private final PasswordEncoder encoder;
    private final UtenteService utenteService;

    public AdminController(UtenteRepository repo, PasswordEncoder encoder, UtenteService utenteService) {
        this.repo = repo;
        this.encoder = encoder;
        this.utenteService = utenteService;
    }

    //get endpoints

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/stats")
    public ResponseEntity<?> stats(Authentication auth) {
        System.out.println("AUTH: " + auth);
        return ResponseEntity.ok(Map.of("msg", "ok"));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/get/all")
    public ResponseEntity<List<UtenteDTO>> getAllAdmin() {
        return ResponseEntity.ok(utenteService.getAllAdmin());
    }



    //post endpoints
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/create-admin")
    public ResponseEntity<?> createAdmin(@RequestBody RegisterDTO r) {

        // se email già esiste -> 409 CONFLICT
        if (repo.findByEmail(r.getEmail()).isPresent()) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("Email già registrata");
        }

        Utente u = new Utente();
        u.setEmail(r.getEmail());
        u.setPassword(encoder.encode(r.getPassword()));
        u.setRuolo("ADMIN");
        u.setNome(r.getNome());
        u.setCognome(r.getCognome());

        repo.save(u);

        // ritorna -> 201 CREATED
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(u);
    }
}
