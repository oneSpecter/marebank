package com.mare_bank.backend.repository;

import com.mare_bank.backend.dto.UtenteDTO;
import org.springframework.data.jpa.repository.JpaRepository;

import com.mare_bank.backend.entity.Utente;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UtenteRepository extends JpaRepository<Utente, Long> {
    Optional<Utente> findByEmail(String email);

    @Query("SELECT COUNT(c) FROM CartaPagamento c WHERE idUtente = :idUtente")
    int countCarteUtente(@Param("idUtente") Long idUtente);

    @Query("SELECT u FROM Utente u WHERE u.ruolo = 'ADMIN'")
    List<Utente> allAdmin();
}
