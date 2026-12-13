package com.example.gestyouapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Liga a lista de contas às linhas do item_conta.xml (RF04).
 * Avisa a tela quando uma linha é tocada ou segurada.
 */
public class ContaAdapter extends RecyclerView.Adapter<ContaAdapter.ContaHolder> {

    /** Contrato com a tela: o adapter só avisa o toque, quem decide o que fazer é a tela. */
    public interface OuvinteConta {
        void aoTocar(Conta c);

        void aoSegurar(Conta c);
    }

    private final List<Conta> dados = new ArrayList<>();
    private OuvinteConta ouvinte;

    public ContaAdapter(List<Conta> iniciais) {
        dados.addAll(iniciais);
    }

    public void setOuvinte(OuvinteConta ouvinte) {
        this.ouvinte = ouvinte;
    }

    /** Troca os dados da lista e redesenha as linhas. */
    public void atualizar(List<Conta> novos) {
        dados.clear();
        dados.addAll(novos);
        notifyDataSetChanged();
    }

    /** Guarda os componentes de uma linha, para não procurar os TextView a cada rolagem. */
    static class ContaHolder extends RecyclerView.ViewHolder {
        final TextView tvDescricao, tvValor;

        ContaHolder(View itemView) {
            super(itemView);
            tvDescricao = itemView.findViewById(R.id.tvDescricao);
            tvValor = itemView.findViewById(R.id.tvValor);
        }
    }

    @Override
    public ContaHolder onCreateViewHolder(ViewGroup pai, int tipo) {
        View v = LayoutInflater.from(pai.getContext())
                .inflate(R.layout.item_conta, pai, false);
        return new ContaHolder(v);
    }

    @Override
    public void onBindViewHolder(ContaHolder h, int posicao) {
        Conta c = dados.get(posicao);
        h.tvDescricao.setText(c.getDescricao());
        h.tvValor.setText(String.format(Locale.getDefault(), "R$ %.2f", c.getValor()));

        h.itemView.setOnClickListener(v -> {
            if (ouvinte != null) ouvinte.aoTocar(c);
        });
        h.itemView.setOnLongClickListener(v -> {
            if (ouvinte != null) ouvinte.aoSegurar(c);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return dados.size();
    }
}