package com.bank.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.bank.dto.ContaResponse;
import com.bank.entity.Conta;
import com.bank.exception.ContaException;
import com.bank.repository.ContaRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ContaService {

    private final ContaRepository repository;

    public ContaService(ContaRepository repository) {
        this.repository = repository;
    }

    public ContaResponse criarConta(BigDecimal depositoInicial) {

        BigDecimal chequeEspecial;

        if (depositoInicial.compareTo(new BigDecimal("500")) <= 0) {
            chequeEspecial = new BigDecimal("50");
        } else {
            chequeEspecial = depositoInicial.multiply(new BigDecimal("0.50"));
        }

        Conta conta = new Conta();

        conta.setSaldo(depositoInicial);
        conta.setChequeEspecial(chequeEspecial);
        conta.setValorUsadoChequeEspecial(BigDecimal.ZERO);
        conta.setTaxaPendente(BigDecimal.ZERO);

        conta = repository.save(conta);

        return converterParaResponse(conta);
    }

    public ContaResponse buscarConta(Long id) {

        Conta conta = repository.findById(id)
                .orElseThrow(() ->
                        new ContaException("Conta não encontrada."));

        return converterParaResponse(conta);
    }

    public BigDecimal consultarSaldo(Long id) {

        Conta conta = buscarContaEntity(id);

        return conta.getSaldo();
    }

    public BigDecimal consultarChequeEspecial(Long id) {

        Conta conta = buscarContaEntity(id);

        return conta.getChequeEspecial();
    }

    public boolean usandoChequeEspecial(Long id) {

        Conta conta = buscarContaEntity(id);

        return conta.getValorUsadoChequeEspecial()
                .compareTo(BigDecimal.ZERO) > 0;
    }

    public ContaResponse depositar(Long id, BigDecimal valor) {

        Conta conta = buscarContaEntity(id);

        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ContaException("Valor de depósito inválido.");
        }

        /*
         * Se houver taxa pendente do cheque especial,
         * o depósito primeiro quita a taxa.
         */
        if (conta.getTaxaPendente().compareTo(BigDecimal.ZERO) > 0) {

            BigDecimal taxa = conta.getTaxaPendente();

            if (valor.compareTo(taxa) >= 0) {

                valor = valor.subtract(taxa);

                conta.setTaxaPendente(BigDecimal.ZERO);
                conta.setValorUsadoChequeEspecial(BigDecimal.ZERO);

            } else {

                conta.setTaxaPendente(
                        taxa.subtract(valor));

                repository.save(conta);

                return converterParaResponse(conta);
            }
        }

        conta.setSaldo(
                conta.getSaldo().add(valor));

        repository.save(conta);

        return converterParaResponse(conta);
    }

    public ContaResponse sacar(Long id, BigDecimal valor) {

        Conta conta = buscarContaEntity(id);

        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ContaException("Valor de saque inválido.");
        }

        BigDecimal limiteTotal =
                conta.getSaldo()
                        .add(conta.getChequeEspecial());

        if (valor.compareTo(limiteTotal) > 0) {
            throw new ContaException("Saldo insuficiente.");
        }

        if (valor.compareTo(conta.getSaldo()) <= 0) {

            conta.setSaldo(
                    conta.getSaldo().subtract(valor));

        } else {

            BigDecimal usadoCheque =
                    valor.subtract(conta.getSaldo());

            conta.setSaldo(BigDecimal.ZERO);

            conta.setValorUsadoChequeEspecial(
                    conta.getValorUsadoChequeEspecial()
                            .add(usadoCheque));

            BigDecimal taxa =
                    usadoCheque.multiply(
                            new BigDecimal("0.20"));

            conta.setTaxaPendente(
                    conta.getTaxaPendente()
                            .add(taxa));
        }

        repository.save(conta);

        return converterParaResponse(conta);
    }

    public ContaResponse pagarBoleto(Long id, BigDecimal valor) {

        return sacar(id, valor);
    }

    private Conta buscarContaEntity(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ContaException(
                                "Conta não encontrada."));
    }

    private ContaResponse converterParaResponse(
            Conta conta) {

        return new ContaResponse(
                conta.getId(),
                conta.getSaldo(),
                conta.getChequeEspecial(),
                conta.getValorUsadoChequeEspecial(),
                conta.getTaxaPendente(),
                conta.getValorUsadoChequeEspecial()
                        .compareTo(BigDecimal.ZERO) > 0
        );
    }
}