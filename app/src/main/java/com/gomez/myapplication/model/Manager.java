package com.gomez.myapplication.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;

import java.util.ArrayList;

public class Manager {
    private final ConexionDb conexion;

    public Manager(Context context) {
        conexion = new ConexionDb(context);
    }

    public long insertarUsuario(Usuario usuario) {
        ContentValues datos = new ContentValues();
        datos.put("nombre", usuario.getNombre());
        datos.put("correo", usuario.getCorreo());
        return conexion.getWritableDatabase().insertOrThrow("usuario", null, datos);
    }

    public long insertarGimnasio(Gimnasio gimnasio) {
        ContentValues datos = new ContentValues();
        datos.put("nombre", gimnasio.getNombre());
        datos.put("ciudad", gimnasio.getCiudad());
        return conexion.getWritableDatabase().insertOrThrow("gimnasio", null, datos);
    }

    public ArrayList<Usuario> listarUsuarios() {
        ArrayList<Usuario> usuarios = new ArrayList<>();
        try (Cursor filas = conexion.getReadableDatabase().rawQuery(
                "SELECT nombre, correo FROM usuario ORDER BY nombre COLLATE NOCASE, id", null)) {
            while (filas.moveToNext()) {
                usuarios.add(new Usuario(filas.getString(0), filas.getString(1)));
            }
        }
        return usuarios;
    }

    public ArrayList<Gimnasio> listarGimnasios() {
        ArrayList<Gimnasio> gimnasios = new ArrayList<>();
        try (Cursor filas = conexion.getReadableDatabase().rawQuery(
                "SELECT nombre, ciudad FROM gimnasio ORDER BY nombre, ciudad", null)) {
            while (filas.moveToNext()) {
                gimnasios.add(new Gimnasio(filas.getString(0), filas.getString(1)));
            }
        }
        return gimnasios;
    }

    public int contarUsuarios() {
        try (Cursor fila = conexion.getReadableDatabase().rawQuery("SELECT COUNT(*) FROM usuario", null)) {
            fila.moveToFirst();
            return fila.getInt(0);
        }
    }

    public void cerrar() {
        conexion.close();
    }
}
