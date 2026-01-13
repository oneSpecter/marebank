package com.mare_bank.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

//dto per tipologia carta
public class TipologiaCartaDTO {
    private Long id;

    @NotBlank
    private String nome;

    @NotNull
    private BigDecimal commissionePercentuale;

    @NotNull
    private BigDecimal sogliaCommissione;

    @NotNull
    private LocalDate dataInizio;

    private LocalDate dataFine;

    @NotNull
    private BigDecimal plafond;

    @NotBlank
    String descrizione;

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
