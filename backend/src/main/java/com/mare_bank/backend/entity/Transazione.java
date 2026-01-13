package com.mare_bank.backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "transazioni")
public class Transazione {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "importo", precision = 12, scale = 2)
    private BigDecimal importo;

    @Column(name = "commissione", precision = 12, scale = 2)
    private BigDecimal commissione;

    @Column(name = "data_transazione")
    private LocalDateTime dataTransazione;

    @Column(name = "descrizione", length = 255)
    private String descrizione;

    @Column(name = "id_carta")
    private Long idCartaPagamento;

    @Column(name = "created_by")
    private Long createdBy;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (dataTransazione == null) {
            dataTransazione = LocalDateTime.now();
        }
    }

    // Costruttori
    public Transazione() {}

    public Transazione(BigDecimal importo, BigDecimal commissione,
                      LocalDateTime dataTransazione, String descrizione,
                      Long idCartaPagamento) {
        this.importo = importo;
        this.commissione = commissione;
        this.dataTransazione = dataTransazione;
        this.descrizione = descrizione;
        this.idCartaPagamento = idCartaPagamento;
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

    public Long getidCartaPagamento() {
        return idCartaPagamento;
    }

    public void setidCartaPagamento(Long idCartaPagamento) {
        this.idCartaPagamento = idCartaPagamento;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}