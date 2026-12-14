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

        // paso 4 funcion onclick
        // Botón volver
        binding.btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irMain = new Intent(UsuariosActivity.this, MainActivity.class);
                startActivity(irMain);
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

        // Barra inferior
        binding.navHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irMain = new Intent(UsuariosActivity.this, MainActivity.class);
                startActivity(irMain);
                finish();
            }
        });

        binding.navTienda.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irTienda = new Intent(UsuariosActivity.this, TiendaActivity.class);
                startActivity(irTienda);
                finish();
            }
        });

        binding.navDumbbell.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irGimnasios = new Intent(UsuariosActivity.this, GimnasiosActivity.class);
                startActivity(irGimnasios);
                finish();
            }
        });

        binding.navShield.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irRanking = new Intent(UsuariosActivity.this, Ranking.class);
                startActivity(irRanking);
                finish();
            }
        });

        binding.navTrophy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irDesafio = new Intent(UsuariosActivity.this, Desafio.class);
                startActivity(irDesafio);
            }
        });

        binding.navDots.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(UsuariosActivity.this, "Ya estás en la sección de Usuarios y Perfil", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
