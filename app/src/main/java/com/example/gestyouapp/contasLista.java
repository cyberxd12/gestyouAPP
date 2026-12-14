package com.example.gestyouapp;


import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

/**
 * Tela da lista de contas (RF04). Um toque abre a edição (RF05)
 * e um toque longo pede confirmação para excluir (RF06).
 */
public class contasLista extends AppCompatActivity implements ContaAdapter.OuvinteConta {

    private contasDao dao;
    private ContaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_contas_lista);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dao = new contasDao(this);

        RecyclerView listConta = findViewById(R.id.listConta);
        listConta.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ContaAdapter(new ArrayList<>());
        adapter.setOuvinte(this);
        listConta.setAdapter(adapter);
    }

    /** Recarrega a lista sempre que a tela volta a aparecer, por exemplo depois da edição. */
    @Override
    protected void onResume() {
        super.onResume();
       carregar();
    }

    /** Busca as contas no banco e entrega ao adapter. */
    private void carregar() {
        try {
            adapter.atualizar(dao.listar());
        } catch (SQLiteException e) {
            Log.e("DB", "Falha ao listar", e);
            aviso("Não foi possível carregar as contas");
        }
    }

    /** Toque simples: abre a edição levando só o id da conta. */
    @Override
    public void aoTocar(Conta c) {
        Intent intent = new Intent(this, editarConta.class);
        intent.putExtra("id", c.getId());
        startActivity(intent);
    }

    /** Toque longo: pede confirmação antes de excluir. */
    @Override
    public void aoSegurar(Conta c) {
        new AlertDialog.Builder(this)
                .setTitle("Excluir conta")
                .setMessage("Excluir " + c.getDescricao() + "?")
                .setPositiveButton("Excluir", (d, w) -> excluir(c))
                .setNegativeButton("Cancelar", null)
                .show();
    }

    /** Exclui a conta no banco e atualiza a lista. */
    private void excluir(Conta c) {
        try {
            dao.excluir(c.getId());
            aviso("Conta excluída");
            carregar();
        } catch (SQLiteException e) {
            Log.e("DB", "Falha ao excluir", e);
            aviso("Não foi possível excluir");
        }
    }

    /** Mostra uma mensagem curta ao usuário. */
    private void aviso(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
    }
}