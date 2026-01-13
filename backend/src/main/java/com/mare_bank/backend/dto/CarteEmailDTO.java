package com.mare_bank.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CarteEmailDTO {
    private Long id;
    private String numeroCarta;
    private LocalDate scadenza;
    private BigDecimal saldo;
    private String emailUtente;
    private String nometipologia;

    public CarteEmailDTO(Long id, String numeroCarta, LocalDate scadenza, BigDecimal saldo,
                         String emailUtente, String nometipologia) {
        this.id = id;
        this.numeroCarta = numeroCarta;
        this.scadenza = scadenza;
        this.saldo = saldo;
        this.emailUtente = emailUtente;
        this.nometipologia = nometipologia;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroCarta() {
        return numeroCarta;
    }

    public void setNumeroCarta(String numeroCarta) {
        this.numeroCarta = numeroCarta;
    }

    public LocalDate getScadenza() {
        return scadenza;
    }

    public void setScadenza(LocalDate scadenza) {
        this.scadenza = scadenza;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public String getEmailUtente() {
        return emailUtente;
    }

    public void setEmailUtente(String emailUtente) {
        this.emailUtente = emailUtente;
    }

    public String getNometipologia() {
        return nometipologia;
    }

    public void setNometipologia(String nometipologia) {
        this.nometipologia = nometipologia;
    }
}
