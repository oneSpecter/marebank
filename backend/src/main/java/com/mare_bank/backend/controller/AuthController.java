package com.mare_bank.backend.controller;

import com.mare_bank.backend.dto.LoginDTO;
import com.mare_bank.backend.dto.RegisterDTO;
import com.mare_bank.backend.dto.UtenteCartaPagamentoDTO;
import com.mare_bank.backend.entity.Utente;
import com.mare_bank.backend.repository.UtenteRepository;
import com.mare_bank.backend.service.UtenteService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;

import javax.sound.midi.SysexMessage;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final UtenteRepository repo;
    private final PasswordEncoder encoder;
    private final UtenteService service;

    //inietto i bean da costruttore
    public AuthController(AuthenticationManager authManager, UtenteRepository repo, PasswordEncoder encoder, UtenteService service) {
        this.authManager = authManager;
        this.repo = repo;
        this.encoder = encoder;
        this.service = service;
    }

    //endpoint per fare la registrazione
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterDTO dto) {
        //check per vedere se email (UNIQUE) esiste gia
        if (repo.findByEmail(dto.getEmail()).isPresent()) {
            return ResponseEntity.status(400).body("Email già registrata");
        }

        Utente nuovo = new Utente();
        nuovo.setNome(dto.getNome());
        nuovo.setCognome(dto.getCognome());
        nuovo.setEmail(dto.getEmail());
        nuovo.setDataNascita(dto.getDataNascita());
        nuovo.setRuolo("USER");
        nuovo.setPassword(encoder.encode(dto.getPassword()));

        //salvo nuovo utente nel db
        repo.save(nuovo);

        return ResponseEntity
                .ok(Map.of("message", "Utente registrato"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO login, HttpServletRequest request) {
        try {
            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(login.getEmail(), login.getPassword());

            Authentication authentication = authManager.authenticate(authToken);

            // Imposta autenticazione nello SecurityContext
            SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
            securityContext.setAuthentication(authentication);
            SecurityContextHolder.setContext(securityContext);

            // Salva la sessione
            request.getSession(true)
                    .setAttribute("SPRING_SECURITY_CONTEXT", securityContext);

            // Risponde solo con un OK, ruoli vengono presi da /auth/check
            return ResponseEntity.ok(Map.of(
                    "authenticated", true,
                    "email", authentication.getName()
            ));

        } catch (Exception e) {
            return ResponseEntity.status(401).body(Map.of("error", "Credenziali errate"));
        }
    }

    @GetMapping("/me/carte")
    public ResponseEntity<?> getMieCarte() {

        // prende l'email dell'utente loggato
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        // cerca l'utente nel DB
        Utente utente = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utente non trovato"));

        UtenteCartaPagamentoDTO dto = service.getUtenteCartePagamento(utente.getId());

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/count_carte")
    public ResponseEntity<?> getCountCarteUtente() {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        // cerca l'utente nel DB
        Utente utente = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utente non trovato"));

        int count = service.getCountCarte(utente.getId());

        return ResponseEntity.ok(count);
    }

    @GetMapping("/check")
    public ResponseEntity<?> checkSession() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated() || auth.getPrincipal().equals("anonymousUser")) {
            return ResponseEntity.status(401).body(Map.of(
                    "authenticated", false
            ));
        }

        // Email dell’utente
        String email = auth.getName();

        // Recupera l’utente completo dal DB
        Optional<Utente> utente = repo.findByEmail(email);

        // Se NON esiste → errore
        if (utente.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("error", "Utente non trovato"));
        }

        Utente user = utente.get(); // ora puoi usare user.getNome()

        // Ruoli
        List<String> roles = auth.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        return ResponseEntity.ok(Map.of(
                "authenticated", true,
                "username", email,
                "nome", user.getNome(),
                "cognome", user.getCognome(),
                "roles", roles
        ));

    }
}
