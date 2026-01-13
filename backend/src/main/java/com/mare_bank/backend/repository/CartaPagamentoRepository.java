package com.mare_bank.backend.repository;

import com.mare_bank.backend.dto.CarteEmailDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import com.mare_bank.backend.entity.CartaPagamento;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface CartaPagamentoRepository extends JpaRepository<CartaPagamento, Long> {
    // Cerca una carta tramite il numero (risultato opzionale)
    Optional<CartaPagamento> findByNumeroCarta(String numeroCarta);

    // Ritorna tutte le carte associate a un utente
    List<CartaPagamento> findByIdUtente(Long idUtente);

    // Ritorna carte filtrate per tipologia
    List<CartaPagamento> findByIdTipologiaCarta(Long idTipologiaCarta);

    // Ritorna carte filtrate per tipologia e utente
    List<CartaPagamento> findByIdTipologiaCartaAndIdUtente(Long idTipologiaCarta, Long idUtente);

    @Query(
            value = """
            SELECT tc.soglia_commissione, tc.commissione_percentuale, tc.plafond
            FROM carte_pagamento cp
            JOIN tipologie_carta tc ON cp.id_tipologia = tc.id
            WHERE cp.id = :idCarta
        """, nativeQuery = true
    )
    Map<String, Object> findCommissionDataByCartaId(@Param("idCarta") Long idCarta);

    @Query("SELECT COUNT(c) FROM CartaPagamento c WHERE c.idUtente = :idUtente")
    int countCarteUtente(@Param("idUtente") Long idUtente);

    @Query("SELECT MAX(c.id) FROM CartaPagamento c")
    Long trovaLastCardId();

    @Query("""
    SELECT new com.mare_bank.backend.dto.CarteEmailDTO(
        c.id,
        c.numeroCarta,
        c.scadenza,
        c.saldo,
        u.email,
        t.nome
    )
    FROM CartaPagamento c
    JOIN Utente u ON u.id = c.idUtente
    JOIN TipologiaCarta t ON t.id = c.idTipologiaCarta
    """)
    List<CarteEmailDTO> findAllCarteEmail();
}
