package com.example.gestyouapp;

/**
 * Exceção própria do GestYou para dados digitados que não seguem as regras do app.
 * A mensagem é pensada para ser mostrada ao usuário.
 */
public class DadosInvalidosException extends Exception {

    /**
     * Cria a exceção com a mensagem que explica o problema.
     *
     * @param mensagem texto que diz ao usuário o que corrigir
     */
    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
}
