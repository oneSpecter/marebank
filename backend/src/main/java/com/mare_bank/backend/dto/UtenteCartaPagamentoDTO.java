package com.mare_bank.backend.dto;

import jakarta.validation.constraints.Email;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class UtenteCartaPagamentoDTO {
    private Long id;
    private String nome;
    private String cognome;
    private String email;
    private BigDecimal saldoTot;
    private List<CartaPagamentoDTO> carte;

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

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public BigDecimal getSaldoTot() {
        return saldoTot;
    }

    public void setSaldoTot(BigDecimal saldoTot) {
        this.saldoTot = saldoTot;
    }

    public List<CartaPagamentoDTO> getCarte() {
        return carte;
    }

    public void setCarte(List<CartaPagamentoDTO> carte) {
        this.carte = carte;
    }
}