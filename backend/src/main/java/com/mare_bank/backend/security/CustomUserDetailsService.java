package com.mare_bank.backend.security;

import com.mare_bank.backend.entity.Utente;
import com.mare_bank.backend.repository.UtenteRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Servizio Spring usato da Spring Security per caricare utenti dal DB
public class CustomUserDetailsService implements UserDetailsService {

    private final UtenteRepository repo; // Repository per cercare l'utente nel DB

    public CustomUserDetailsService(UtenteRepository repo) {
        this.repo = repo; // Iniezione via costruttore
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        // Cerca l'utente tramite email, se non esiste lancia eccezione
        Utente u = repo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Utente non trovato"));

        // Costruisce il ruolo nel formato richiesto da Spring Security
        String role = "ROLE_" + u.getRuolo().toUpperCase();

        // Converte il ruolo in una GrantedAuthority (lista di oggetti usata da security)
        SimpleGrantedAuthority auth = new SimpleGrantedAuthority(role);

        // Ritorna un UserDetails Spring Security con email, password e ruoli
        return new org.springframework.security.core.userdetails.User(
                u.getEmail(),
                u.getPassword(),
                List.of(auth) //lista di ruoli in granteAuthority
        );
    }
}

