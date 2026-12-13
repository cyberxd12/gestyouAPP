package com.example.gestyouapp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * Abre o banco do GestYou e cria a tabela conta na primeira vez.
 */
public class DbHelper extends SQLiteOpenHelper {

    private static final String NOME_BANCO = "gestyou.db";
    private static final int VERSAO = 1;

    /**
     * Cria o helper do banco.
     *
     * @param context contexto do app, usado para achar a pasta do banco
     */
    public DbHelper(Context context) {
        super(context, NOME_BANCO, null, VERSAO);
    }

    /**
     * Cria a tabela conta. Roda uma vez, na primeira vez que o banco é aberto.
     *
     * @param db banco que está sendo criado
     */
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE conta ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "descricao TEXT NOT NULL,"
                + "valor REAL NOT NULL)");
    }

    /**
     * Recria a tabela quando a versão do banco sobe.
     *
     * @param db     banco que está sendo atualizado
     * @param antiga versão que estava no aparelho
     * @param nova   versão nova do banco
     */
    @Override
    public void onUpgrade(SQLiteDatabase db, int antiga, int nova) {
        db.execSQL("DROP TABLE IF EXISTS conta");
        onCreate(db);
    }
}