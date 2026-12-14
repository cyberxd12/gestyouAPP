package com.example.gestyouapp;


import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/*
 * Tela de cadastro de conta que Também abre a lista de contas.
 */
public class MainActivity extends AppCompatActivity {

    private contasDao dao;
    private EditText etDescricao, etValor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dao = new contasDao(this);
        etDescricao = findViewById(R.id.etDescricao);
        etValor = findViewById(R.id.etValor);
        Button btnSalvar = findViewById(R.id.btnSalvar);
        Button btnVerContas = findViewById(R.id.btnVerContas);

        btnSalvar.setOnClickListener(v -> salvar());

        btnVerContas.setOnClickListener(v -> {
            Intent intent = new Intent(this, contasLista.class);
            startActivity(intent);
        });
    }

    /* Valida os campos e grava a conta no banco. */
    private void salvar() {
        String descricao = etDescricao.getText().toString();
        String valorTexto = etValor.getText().toString();
        try {
            double valor = ContasValidador.validar(descricao, valorTexto);
            long id = dao.adicionar(descricao, valor);
            if (id == -1) {
                aviso("Não foi possível salvar");
            } else {
                aviso("Conta salva");
                etDescricao.setText("");
                etValor.setText("");
            }
        } catch (DadosInvalidosException e) {
            aviso(e.getMessage());
        } catch (SQLiteException e) {
            Log.e("DB", "Falha ao salvar", e);
            aviso("Não foi possível salvar");
        }
    }

    /* Mostra uma mensagem curta ao usuário. */
    private void aviso(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
    }
}