package com.mare_bank.backend.repository;

import com.mare_bank.backend.dto.TransazioniUtenteDTO;
import com.mare_bank.backend.entity.Transazione;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface TransazioneRepository extends JpaRepository<Transazione, Long> {

    // Ritorna transazioni con importo maggiore del valore richiesto
    @Query("select t from Transazione t where t.importo > :req")
    List<Transazione> findByImportoMaggioreOf(@Param("req") BigDecimal req);

    // Ritorna transazioni con importo minore del valore richiesto
    @Query("select t from Transazione t where t.importo < :req")
    List<Transazione> findByImportoMinoreOf(@Param("req") BigDecimal req);

    // Ritorna tutte le transazioni associate a una carta
    List<Transazione> findByidCartaPagamento(Long idCarta);

    @Query("""
    SELECT new com.mare_bank.backend.dto.TransazioniUtenteDTO(
        t.id,
        t.importo,
        t.commissione,
        t.descrizione,
        t.dataTransazione,
        u.email,
        c.id
    )
    FROM Transazione t, CartaPagamento c, Utente u
    WHERE c.id = t.idCartaPagamento
      AND u.id = c.idUtente
    """)
    List<TransazioniUtenteDTO> findAllDTO();

}
