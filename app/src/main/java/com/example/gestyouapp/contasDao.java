package com.example.gestyouapp;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe que fala com a tabela conta do banco SQLite.
 * Todo valor digitado pelo usuário entra por ContentValues ou por "?",
 * e nunca concatenado no SQL.
 */
public class contasDao {

    private static final String TAG = "DB";

    private final DbHelper helper;

    /**
     * Cria o DAO.
     *
     * @param context contexto do app, usado pelo banco para achar a pasta do app
     */
    public contasDao(Context context) {
        helper = new DbHelper(context);
    }

    /**
     * Grava uma conta nova (RF01).
     *
     * @param descricao descrição já validada
     * @param valor     valor já validado, maior que zero
     * @return o id da linha nova, ou -1 se o banco não conseguir gravar
     */
    public long adicionar(String descricao, double valor) {
        ContentValues v = new ContentValues();
        v.put("descricao", descricao.trim());
        v.put("valor", valor);
        SQLiteDatabase db = helper.getWritableDatabase();
        long id = db.insert("conta", null, v);
        db.close();
        Log.i(TAG, "Conta salva com id " + id);
        return id;
    }

    /**
     * Lista todas as contas, em ordem de descrição (RF04).
     *
     * @return a lista de contas; vazia se não houver nenhuma
     */
    public List<Conta> listar() {
        List<Conta> lista = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT id, descricao, valor FROM conta ORDER BY descricao", null);
        while (c.moveToNext()) {
            lista.add(new Conta(c.getInt(0), c.getString(1), c.getDouble(2)));
        }
        c.close();
        db.close();
        return lista;
    }

    /**
     * Busca uma conta pelo id (RF05).
     *
     * @param id identificador da linha na tabela conta
     * @return a conta encontrada, ou null se o id não existir
     */
    public Conta buscarPorId(int id) {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT id, descricao, valor FROM conta WHERE id = ?",
                new String[] { String.valueOf(id) });
        Conta achada = null;
        if (c.moveToFirst()) {
            achada = new Conta(c.getInt(0), c.getString(1), c.getDouble(2));
        } else {
            Log.w(TAG, "Nenhuma conta com id " + id);
        }
        c.close();
        db.close();
        return achada;
    }

    /**
     * Atualiza a descrição e o valor de uma conta (RF05).
     *
     * @param conta conta com o id da linha e os dados novos, já validados
     * @return o número de linhas alteradas (0 se o id não existir)
     */
    public int atualizar(Conta conta) {
        ContentValues v = new ContentValues();
        v.put("descricao", conta.getDescricao().trim());
        v.put("valor", conta.getValor());
        SQLiteDatabase db = helper.getWritableDatabase();
        int linhas = db.update("conta", v, "id = ?",
                new String[] { String.valueOf(conta.getId()) });
        db.close();
        Log.i(TAG, "Conta " + conta.getId() + " atualizada: " + linhas + " linha(s)");
        return linhas;
    }

    /**
     * Exclui uma conta pelo id (RF06: a tela pede confirmação antes de chamar).
     *
     * @param id identificador da linha na tabela conta
     * @return o número de linhas removidas (0 se o id não existir)
     */
    public int excluir(int id) {
        SQLiteDatabase db = helper.getWritableDatabase();
        int linhas = db.delete("conta", "id = ?",
                new String[] { String.valueOf(id) });
        db.close();
        Log.i(TAG, "Conta " + id + " excluída: " + linhas + " linha(s)");
        return linhas;
    }
}
