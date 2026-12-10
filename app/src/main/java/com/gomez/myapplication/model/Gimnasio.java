package com.gomez.myapplication.model;

public class Gimnasio {
    private final String nombre;
    private final String ciudad;

    public Gimnasio(String nombre, String ciudad) {
        this.nombre = nombre;
        this.ciudad = ciudad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCiudad() {
        return ciudad;
    }
}
