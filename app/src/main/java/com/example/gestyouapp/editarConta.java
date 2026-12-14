package com.example.gestyouapp;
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

import java.util.Locale;

/**
 * Tela de edição de conta (RF05). Recebe só o id pela Intent
 * e busca a conta no banco.
 */
public class editarConta extends AppCompatActivity {

    private contasDao dao;
    private EditText etDescricao, etValor;
    private int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_editar_conta);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dao = new contasDao(this);
        etDescricao = findViewById(R.id.etDescricao);
        etValor = findViewById(R.id.etValor);
        Button btnSalvar = findViewById(R.id.btnSalvar);

        id = getIntent().getIntExtra("id", -1);
        Conta c = buscar();
        if (c == null) {
            aviso("Conta não encontrada");
            finish();
            return;
        }

        // Ao girar a tela, o Android já guarda o que foi digitado.
        // Só preenche com os dados do banco na primeira vez.
        if (savedInstanceState == null) {
            etDescricao.setText(c.getDescricao());
            etValor.setText(String.format(Locale.getDefault(), "%.2f", c.getValor()));
        }

        btnSalvar.setOnClickListener(v -> salvar());
    }

    /** Busca a conta pelo id recebido; devolve null se o id não existir ou o banco falhar. */
    private Conta buscar() {
        if (id == -1) {
            return null;
        }
        try {
            return dao.buscarPorId(id);
        } catch (SQLiteException e) {
            Log.e("DB", "Falha ao buscar", e);
            return null;
        }
    }

    /** Valida os campos, atualiza a conta no banco e volta para a lista. */
    private void salvar() {
        String descricao = etDescricao.getText().toString();
        String valorTexto = etValor.getText().toString();
        try {
            double valor = ContasValidador.validar(descricao, valorTexto);
            int linhas = dao.atualizar(new Conta(id, descricao, valor));
            if (linhas == 0) {
                aviso("Não foi possível salvar");
            } else {
                aviso("Conta atualizada");
                finish();
            }
        } catch (DadosInvalidosException e) {
            aviso(e.getMessage());
        } catch (SQLiteException e) {
            Log.e("DB", "Falha ao atualizar", e);
            aviso("Não foi possível salvar");
        }
    }

    /** Mostra uma mensagem curta ao usuário. */
    private void aviso(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
    }
}