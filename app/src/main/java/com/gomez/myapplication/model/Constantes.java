package com.gomez.myapplication.model;

public class Constantes {
    public static final String DB_NAME = "progym.db";
    public static final int DB_VERSION = 1;

    public static final String TABLA_USUARIO = "CREATE TABLE usuario (id INTEGER PRIMARY KEY, "
            + "nombre TEXT NOT NULL, correo TEXT NOT NULL COLLATE NOCASE UNIQUE)";
    public static final String TABLA_GIMNASIO = "CREATE TABLE gimnasio (id INTEGER PRIMARY KEY, "
            + "nombre TEXT NOT NULL COLLATE NOCASE, ciudad TEXT NOT NULL COLLATE NOCASE, UNIQUE(nombre, ciudad))";
}
