package com.gomez.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.gomez.myapplication.databinding.ActivityUsuariosBinding;

public class UsuariosActivity extends AppCompatActivity {

    // paso 1 declaro la variable binding
    private ActivityUsuariosBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // paso 2 asigno en la variable el activity
        binding = ActivityUsuariosBinding.inflate(getLayoutInflater());

        // paso 3 seteo o configuro
        setContentView(binding.getRoot());
        BarraInferior.conectar(this, binding.barra, R.id.tabMas);

        // paso 4 funcion onclick
        // Botón volver
        binding.btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Botón editar perfil
        binding.btnEditarPerfil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(UsuariosActivity.this, "Abriendo edición de perfil de David Gómez", Toast.LENGTH_SHORT).show();
            }
        });

        // Botón cerrar sesión
        binding.btnCerrarSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(UsuariosActivity.this, "Cerrando sesión...", Toast.LENGTH_SHORT).show();
                Intent irLogin = new Intent(UsuariosActivity.this, LoginActivity.class);
                irLogin.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(irLogin);
                finish();
            }
        });

        // Clics en ítems de usuarios de la comunidad
        binding.itemUsuario1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(UsuariosActivity.this, "Perfil de Juan Pérez (Sede Poblado - 1,200 XP)", Toast.LENGTH_SHORT).show();
            }
        });

        binding.itemUsuario2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(UsuariosActivity.this, "Perfil de María Rodríguez (Sede Chapinero - 850 XP)", Toast.LENGTH_SHORT).show();
            }
        });

        binding.itemUsuario3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(UsuariosActivity.this, "Perfil de Carlos Mendoza (Sede Central - 620 XP)", Toast.LENGTH_SHORT).show();
            }
        });

        binding.itemUsuario4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(UsuariosActivity.this, "Perfil de Sofía López (Sede Norte - 1,100 XP)", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
