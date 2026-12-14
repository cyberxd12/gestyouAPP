package com.example.gestyouapp;

/**
 * Representa uma conta do GestYou: uma descrição e um valor.
 * É uma classe de modelo simples: guarda os dados e não conhece tela nem banco.
 */
public class Conta {

    private final int id;
    private final String descricao;
    private final double valor;

    /**
     * Cria uma conta.
     *
     * @param id        identificador da linha na tabela conta (0 para conta ainda não salva)
     * @param descricao texto que identifica a conta, como "Conta de luz"
     * @param valor     valor da conta em reais, maior que zero
     */
    public Conta(int id, String descricao, double valor) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
    }

    /** @return o identificador da conta */
    public int getId() {
        return id;
    }

    /** @return a descrição da conta */
    public String getDescricao() {
        return descricao;
    }

    /** @return o valor da conta em reais */
    public double getValor() {
        return valor;
    }
}
