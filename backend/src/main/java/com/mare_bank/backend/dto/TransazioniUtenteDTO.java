package com.mare_bank.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransazioniUtenteDTO {

    private Long id;
    private BigDecimal importo;
    private BigDecimal commissione;
    private String descrizione;
    private LocalDateTime dataTransazione;
    private String emailUtente;
    private Long idCarta;

    public TransazioniUtenteDTO(
            Long id,
            BigDecimal importo,
            BigDecimal commissione,
            String descrizione,
            LocalDateTime dataTransazione,
            String emailUtente,
            Long idCarta) {
        this.id = id;
        this.importo = importo;
        this.commissione = commissione;
        this.descrizione = descrizione;
        this.dataTransazione = dataTransazione;
        this.emailUtente = emailUtente;
        this.idCarta = idCarta;
    }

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

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public LocalDateTime getDataTransazione() {
        return dataTransazione;
    }

    public void setDataTransazione(LocalDateTime dataTransazione) {
        this.dataTransazione = dataTransazione;
    }

    public String getEmailUtente() {
        return emailUtente;
    }

    public void setEmailUtente(String emailUtente) {
        this.emailUtente = emailUtente;
    }

    public Long getIdCarta() {
        return idCarta;
    }

    public void setIdCarta(Long idCarta) {
        this.idCarta = idCarta;
    }
}
