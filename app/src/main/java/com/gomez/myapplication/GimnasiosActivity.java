package com.gomez.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.gomez.myapplication.databinding.ActivityGimnasiosBinding;

public class GimnasiosActivity extends AppCompatActivity {

    // paso 1 declaro la variable binding
    private ActivityGimnasiosBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // paso 2 asigno en la variable el activity
        binding = ActivityGimnasiosBinding.inflate(getLayoutInflater());

        // paso 3 seteo o configuro
        setContentView(binding.getRoot());

        // paso 4 funcion onclick
        // Botón volver
        binding.btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irMain = new Intent(GimnasiosActivity.this, MainActivity.class);
                startActivity(irMain);
                finish();
            }
        });

        // Botones Sede Central
        binding.btnSedeCentralDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(GimnasiosActivity.this, "Sede Central Medellín: Calle 50 #45-20. Tel: (604) 444-1234", Toast.LENGTH_LONG).show();
            }
        });

        binding.btnSelectCentral.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(GimnasiosActivity.this, "¡Sede Central Medellín seleccionada como tu gimnasio principal!", Toast.LENGTH_SHORT).show();
            }
        });

        // Botones Sede Poblado
        binding.btnSedePobladoDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(GimnasiosActivity.this, "Sede Poblado: Cra 43A #10-12. Tel: (604) 444-5678", Toast.LENGTH_LONG).show();
            }
        });

        binding.btnSelectPoblado.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(GimnasiosActivity.this, "¡Sede Poblado seleccionada como tu gimnasio principal!", Toast.LENGTH_SHORT).show();
            }
        });

        // Botones Sede Chapinero
        binding.btnSedeChapineroDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(GimnasiosActivity.this, "Sede Chapinero Bogotá: Cra 7 #58-30. Tel: (601) 310-9876", Toast.LENGTH_LONG).show();
            }
        });

        binding.btnSelectChapinero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(GimnasiosActivity.this, "¡Sede Chapinero seleccionada como tu gimnasio principal!", Toast.LENGTH_SHORT).show();
            }
        });

        // Barra inferior
        binding.navHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irMain = new Intent(GimnasiosActivity.this, MainActivity.class);
                startActivity(irMain);
                finish();
            }
        });

        binding.navTienda.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irTienda = new Intent(GimnasiosActivity.this, TiendaActivity.class);
                startActivity(irTienda);
                finish();
            }
        });

        binding.navDumbbell.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(GimnasiosActivity.this, "Ya estás en la sección de Sedes y Gimnasios", Toast.LENGTH_SHORT).show();
            }
        });

        binding.navShield.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irRanking = new Intent(GimnasiosActivity.this, Ranking.class);
                startActivity(irRanking);
                finish();
            }
        });

        binding.navTrophy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irDesafio = new Intent(GimnasiosActivity.this, Desafio.class);
                startActivity(irDesafio);
            }
        });

        binding.navDots.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irUsuarios = new Intent(GimnasiosActivity.this, UsuariosActivity.class);
                startActivity(irUsuarios);
                finish();
            }
        });
    }
}
