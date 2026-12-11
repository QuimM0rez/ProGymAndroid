package com.gomez.myapplication.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class TiendaDbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "tienda.db";
    private static final int DATABASE_VERSION = 1;

    public static final String ITEM_BOTELLA = "Botella Deportiva";
    public static final int COSTO_BOTELLA = 500;

    public static final String ITEM_TOALLA = "Toalla de Gimnasio";
    public static final int COSTO_TOALLA = 300;

    public static final String ITEM_CREATINA = "Creatina Monohidrato";
    public static final int COSTO_CREATINA = 1200;

    public static final String ITEM_PROTEINA = "Proteína Whey";
    public static final int COSTO_PROTEINA = 1500;

    private static final String TABLE_PUNTOS = "puntos_usuario";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_PUNTOS = "puntos";

    private static final String TABLE_CANJES = "canjes";
    private static final String COLUMN_CANJE_ID = "id";
    private static final String COLUMN_RECOMPENSA = "recompensa";
    private static final String COLUMN_COSTO = "costo";

    public TiendaDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createPuntosTable = "CREATE TABLE " + TABLE_PUNTOS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_PUNTOS + " INTEGER NOT NULL)";
        db.execSQL(createPuntosTable);

        String createCanjesTable = "CREATE TABLE " + TABLE_CANJES + " (" +
                COLUMN_CANJE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_RECOMPENSA + " TEXT NOT NULL, " +
                COLUMN_COSTO + " INTEGER NOT NULL)";
        db.execSQL(createCanjesTable);

        ContentValues values = new ContentValues();
        values.put(COLUMN_PUNTOS, 750);
        db.insert(TABLE_PUNTOS, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PUNTOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CANJES);
        onCreate(db);
    }

    public int obtenerPuntos() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + COLUMN_PUNTOS + " FROM " + TABLE_PUNTOS + " WHERE " + COLUMN_ID + " = 1", null);
        int puntos = 0;
        if (cursor.moveToFirst()) {
            puntos = cursor.getInt(0);
        }
        cursor.close();
        return puntos;
    }

    public boolean canjearRecompensa(String nombreRecompensa, int costo) {
        int puntosActuales = obtenerPuntos();
        if (puntosActuales >= costo) {
            int nuevosPuntos = puntosActuales - costo;
            SQLiteDatabase db = this.getWritableDatabase();

            ContentValues valuesPuntos = new ContentValues();
            valuesPuntos.put(COLUMN_PUNTOS, nuevosPuntos);
            db.update(TABLE_PUNTOS, valuesPuntos, COLUMN_ID + " = ?", new String[]{"1"});

            ContentValues valuesCanje = new ContentValues();
            valuesCanje.put(COLUMN_RECOMPENSA, nombreRecompensa);
            valuesCanje.put(COLUMN_COSTO, costo);
            db.insert(TABLE_CANJES, null, valuesCanje);

            return true;
        }
        return false;
    }
}
