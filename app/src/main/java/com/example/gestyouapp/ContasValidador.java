package com.example.gestyouapp;

/**
 * Regras de validação de uma conta (RF02 e RF03).
 * É uma classe Java simples, fora da Activity, para poder ser testada com JUnit
 * sem emulador.
 */
public final class ContasValidador {

    /** Mensagem quando a descrição está vazia ou só tem espaços (RF02). */
    public static final String MSG_DESCRICAO = "Informe a descrição";

    /** Mensagem quando o valor não é um número válido (RF03). */
    public static final String MSG_VALOR_INVALIDO = "Informe um valor válido, como 150,00";

    /** Mensagem quando o valor é zero (RF03). */
    public static final String MSG_VALOR_ZERO = "O valor deve ser maior que zero";

    /** Número com até duas casas decimais, separadas por vírgula ou ponto. */
    private static final String FORMATO_VALOR = "\\d+([.,]\\d{1,2})?";

    private ContasValidador() {
        // classe utilitária: não deve ser instanciada
    }

    /**
     * Confere os dados de uma conta e converte o valor digitado em número.
     *
     * @param descricao  obrigatória, sem ser só espaços
     * @param valorTexto valor digitado pelo usuário, com vírgula ou ponto e até
     *                   duas casas decimais, maior que zero (ex.: "150,00")
     * @return o valor convertido em número
     * @throws DadosInvalidosException se a descrição estiver vazia ou se o valor
     *                                 não for um número maior que zero
     */
    public static double validar(String descricao, String valorTexto)
            throws DadosInvalidosException {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new DadosInvalidosException(MSG_DESCRICAO);
        }
        return converterValor(valorTexto);
    }

    /**
     * Converte o valor digitado em número, conferindo o formato e se é maior que zero.
     *
     * @param valorTexto valor digitado, como "150,00" ou "150.5"
     * @return o valor convertido em número
     * @throws DadosInvalidosException se o texto não for um número com até duas
     *                                 casas decimais, ou se for zero
     */
    public static double converterValor(String valorTexto) throws DadosInvalidosException {
        if (valorTexto == null || !valorTexto.trim().matches(FORMATO_VALOR)) {
            throw new DadosInvalidosException(MSG_VALOR_INVALIDO);
        }
        double valor = Double.parseDouble(valorTexto.trim().replace(',', '.'));
        if (valor <= 0) {
            throw new DadosInvalidosException(MSG_VALOR_ZERO);
        }
        return valor;
    }
}