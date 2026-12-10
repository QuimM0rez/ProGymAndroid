package com.gomez.myapplication.model;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class ConexionDb extends SQLiteOpenHelper {
    public ConexionDb(Context context) {
        super(context, Constantes.DB_NAME, null, Constantes.DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(Constantes.TABLA_USUARIO);
        db.execSQL(Constantes.TABLA_GIMNASIO);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int anterior, int nueva) {
        throw new IllegalStateException("Falta la migración de " + anterior + " a " + nueva);
    }
}
