package com.mare_bank.backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "carte_pagamento")
public class CartaPagamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_carta", length = 16)
    private String numeroCarta;

    @Column(name = "scadenza")
    private LocalDate scadenza;

    @Column(name = "saldo", precision = 12, scale = 2)
    private BigDecimal saldo;

    @Column(name = "id_utente")
    private Long idUtente;

    @Column(name = "id_tipologia")
    private Long idTipologiaCarta;

    @Column(name = "created_by")
    private Long createdBy;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_by")
    private Long updatedBy;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        createdBy = 0L;
        updatedAt = LocalDateTime.now();
        updatedBy = 0L;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
        updatedBy = 0L;
    }

    // Costruttori
    public CartaPagamento() {}

    public CartaPagamento(String numeroCarta, LocalDate scadenza,
                         BigDecimal saldo, Long idUtente, Long idTipologiaCarta) {
        this.numeroCarta = numeroCarta;
        this.scadenza = scadenza;
        this.saldo = saldo;
        this.idUtente = idUtente;
        this.idTipologiaCarta = idTipologiaCarta;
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

    public Long getidUtente() {
        return idUtente;
    }

    public void setUtente(Long idUtente) {
        this.idUtente = idUtente;
    }


    public Long getidTipologiaCarta() {
        return idTipologiaCarta;
    }

    public void setidTipologiaCarta(Long idTipologiaCarta) {
        this.idTipologiaCarta = idTipologiaCarta;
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

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}