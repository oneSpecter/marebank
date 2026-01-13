package com.mare_bank.backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "tipologie_carta")
public class TipologiaCarta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", length = 255)
    private String nome;

    @Column(name = "commissione_percentuale", precision = 5, scale = 2)
    private BigDecimal commissionePercentuale;

    @Column(name = "soglia_commissione", precision = 10, scale = 2)
    private BigDecimal sogliaCommissione;

    @Column(name = "data_inizio")
    private LocalDate dataInizio;

    @Column(name = "data_fine")
    private LocalDate dataFine;

    @Column(name = "plafond", precision = 12, scale = 2)
    private BigDecimal plafond;

    @Column(name = "descrizione", length = 255)
    private String descrizione;

    // Costruttori
    public TipologiaCarta() {}

    public TipologiaCarta(String nome, BigDecimal commissionePercentuale,
                         BigDecimal sogliaCommissione, LocalDate dataInizio,
                         BigDecimal plafond, String descrizione) {
        this.nome = nome;
        this.commissionePercentuale = commissionePercentuale;
        this.sogliaCommissione = sogliaCommissione;
        this.dataInizio = dataInizio;
        this.plafond = plafond;
        this.descrizione = descrizione;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getCommissionePercentuale() {
        return commissionePercentuale;
    }

    public void setCommissionePercentuale(BigDecimal commissionePercentuale) {
        this.commissionePercentuale = commissionePercentuale;
    }

    public BigDecimal getSogliaCommissione() {
        return sogliaCommissione;
    }

    public void setSogliaCommissione(BigDecimal sogliaCommissione) {
        this.sogliaCommissione = sogliaCommissione;
    }

    public LocalDate getDataInizio() {
        return dataInizio;
    }

    public void setDataInizio(LocalDate dataInizio) {
        this.dataInizio = dataInizio;
    }

    public LocalDate getDataFine() {
        return dataFine;
    }

    public void setDataFine(LocalDate dataFine) {
        this.dataFine = dataFine;
    }

    public BigDecimal getPlafond() {
        return plafond;
    }

    public void setPlafond(BigDecimal plafond) {
        this.plafond = plafond;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }   
}