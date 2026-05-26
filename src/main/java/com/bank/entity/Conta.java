package com.bank.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
@Table(name = "TB_CONTA")
public class Conta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal saldo;

    private BigDecimal chequeEspecial;

    private BigDecimal valorUsadoChequeEspecial;

    private BigDecimal taxaPendente;

    public Conta() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public BigDecimal getChequeEspecial() {
        return chequeEspecial;
    }

    public void setChequeEspecial(BigDecimal chequeEspecial) {
        this.chequeEspecial = chequeEspecial;
    }

    public BigDecimal getValorUsadoChequeEspecial() {
        return valorUsadoChequeEspecial;
    }

    public void setValorUsadoChequeEspecial(BigDecimal valorUsadoChequeEspecial) {
        this.valorUsadoChequeEspecial = valorUsadoChequeEspecial;
    }

    public BigDecimal getTaxaPendente() {
        return taxaPendente;
    }

    public void setTaxaPendente(BigDecimal taxaPendente) {
        this.taxaPendente = taxaPendente;
    }
}