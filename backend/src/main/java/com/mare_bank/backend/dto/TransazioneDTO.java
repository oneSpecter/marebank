package com.mare_bank.backend.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransazioneDTO {
    private Long id;

    @NotNull
    private BigDecimal importo;

    @NotNull
    private BigDecimal commissione;

    @NotNull
    private LocalDateTime dataTransazione;

    private String descrizione;

    private Long idCartaPagamento;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getImporto() {
        return importo;
    }

    public void setImporto(BigDecimal importo) {
        this.importo = importo;
    }

    public BigDecimal getCommissione() {
        return commissione;
    }

    public void setCommissione(BigDecimal commissione) {
        this.commissione = commissione;
    }

    public LocalDateTime getDataTransazione() {
        return dataTransazione;
    }

    public void setDataTransazione(LocalDateTime dataTransazione) {
        this.dataTransazione = dataTransazione;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public Long getIdCartaPagamento() {
        return idCartaPagamento;
    }

    public void setIdCartaPagamento(Long idCartaPagamento) {
        this.idCartaPagamento = idCartaPagamento;
    }
}
