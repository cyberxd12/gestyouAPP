package com.example.gestyouapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

/**
 * Testes das regras de validação da conta.
 * O nome de cada teste começa pelo requisito que ele prova.
 */
public class ContaValidadorTest {

    private static final double DELTA = 0.001;

    // RF01: o app deve permitir cadastrar uma conta com descrição e valor

    @Test
    public void rf01_dadosValidos_devolveValor() throws DadosInvalidosException {
        assertEquals(150.0, ContaValidador.validar("Conta de luz", "150,00"), DELTA);
    }

    @Test
    public void rf01_valorComPonto_devolveValor() throws DadosInvalidosException {
        assertEquals(89.9, ContaValidador.validar("Internet", "89.9"), DELTA);
    }

    // RF02: o app deve exigir a descrição da conta

    @Test
    public void rf02_descricaoVazia_lancaExcecao() {
        DadosInvalidosException e = assertThrows(DadosInvalidosException.class,
                () -> ContaValidador.validar("", "150,00"));
        assertEquals(ContaValidador.MSG_DESCRICAO, e.getMessage());
    }

    @Test
    public void rf02_descricaoSoEspacos_lancaExcecao() {
        DadosInvalidosException e = assertThrows(DadosInvalidosException.class,
                () -> ContaValidador.validar("   ", "150,00"));
        assertEquals(ContaValidador.MSG_DESCRICAO, e.getMessage());
    }

    // RF03: o app deve aceitar apenas valor numérico maior que zero

    @Test
    public void rf03_valorComLetras_lancaExcecao() {
        DadosInvalidosException e = assertThrows(DadosInvalidosException.class,
                () -> ContaValidador.validar("Água", "12a,00"));
        assertEquals(ContaValidador.MSG_VALOR_INVALIDO, e.getMessage());
    }

    @Test
    public void rf03_valorVazio_lancaExcecao() {
        DadosInvalidosException e = assertThrows(DadosInvalidosException.class,
                () -> ContaValidador.validar("Água", ""));
        assertEquals(ContaValidador.MSG_VALOR_INVALIDO, e.getMessage());
    }

    @Test
    public void rf03_valorNegativo_lancaExcecao() {
        assertThrows(DadosInvalidosException.class,
                () -> ContaValidador.validar("Água", "-10,00"));
    }

    @Test
    public void rf03_tresCasasDecimais_lancaExcecao() {
        assertThrows(DadosInvalidosException.class,
                () -> ContaValidador.validar("Água", "10,001"));
    }

    // Fronteira do valor: 0,00 falha e 0,01 passa

    @Test
    public void rf03_valorZero_lancaExcecao() {
        DadosInvalidosException e = assertThrows(DadosInvalidosException.class,
                () -> ContaValidador.validar("Água", "0,00"));
        assertEquals(ContaValidador.MSG_VALOR_ZERO, e.getMessage());
    }

    @Test
    public void rf03_valorUmCentavo_passa() throws DadosInvalidosException {
        assertEquals(0.01, ContaValidador.validar("Água", "0,01"), DELTA);
    }
}
