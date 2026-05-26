package com.bank.dto;

import java.math.BigDecimal;

public record ContaResponse(

        Long id,

        BigDecimal saldo,

        BigDecimal chequeEspecial,

        BigDecimal valorUsadoChequeEspecial,

        BigDecimal taxaPendente,

        boolean usandoChequeEspecial

) {
}