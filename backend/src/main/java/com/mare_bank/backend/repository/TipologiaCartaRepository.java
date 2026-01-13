package com.mare_bank.backend.repository;

import com.mare_bank.backend.entity.TipologiaCarta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TipologiaCartaRepository extends JpaRepository<TipologiaCarta, Long> {
    Optional<TipologiaCarta> findByNome(String nome);

    List<TipologiaCarta> findByCommissionePercentualeBetween(BigDecimal CommissioneMin, BigDecimal CommissioneMax);
    List<TipologiaCarta> findByDataInizioGreaterThanEqualAndDataFineLessThanEqual(LocalDate dataInizio, LocalDate dataFine);
}
