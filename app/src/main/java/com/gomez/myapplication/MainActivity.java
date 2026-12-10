package com.gomez.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.gomez.myapplication.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    // paso 1 declaro la variable binding
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // paso 2 asigno en la variable el activity
        binding = ActivityMainBinding.inflate(getLayoutInflater());

        // paso 3 seteo o configuro
        setContentView(binding.getRoot());
        BarraInferior.conectar(this, binding.barra, R.id.tabInicio);

        binding.btnUsuarios.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent pantalla = new Intent(MainActivity.this, RegistrosActivity.class);
                pantalla.putExtra(RegistrosActivity.EXTRA_USUARIOS, true);
                startActivity(pantalla);
            }
        });
        binding.btnGimnasios.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, RegistrosActivity.class));
            }
        });

        // paso 4 funcion onclick para las rutinas
        binding.btnRutina1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Rutina 1", Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnRutina2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Rutina 2", Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnRutina3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Rutina 3", Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnRutina4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Rutina 4", Toast.LENGTH_SHORT).show();
            }
        });

        // Reto activo del día (abre Desafío de Sebastián)
        binding.cardReto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irDesafio = new Intent(MainActivity.this, Desafio.class);
                startActivity(irDesafio);
            }
        });

        binding.btnRutina5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Nodo Desafío Titán (abre Desafío de Sebastián)
                Intent irDesafio = new Intent(MainActivity.this, Desafio.class);
                irDesafio.putExtra(Desafio.EXTRA_TITAN, true);
                startActivity(irDesafio);
            }
        });

        if (savedInstanceState == null && getIntent().getBooleanExtra(BarraInferior.MOSTRAR_RUTINAS, false)) {
            mostrarSeccion(true);
        } else if (savedInstanceState != null && savedInstanceState.getBoolean("enRutinas")) {
            BarraInferior.marcar(binding.barra, R.id.tabRutinas);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle estado) {
        super.onSaveInstanceState(estado);
        estado.putBoolean("enRutinas", binding.barra.tabRutinas.isSelected());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        mostrarSeccion(intent.getBooleanExtra(BarraInferior.MOSTRAR_RUTINAS, false));
    }

    void mostrarSeccion(boolean rutinas) {
        BarraInferior.marcar(binding.barra, rutinas ? R.id.tabRutinas : R.id.tabInicio);
        binding.scrollContenido.post(() -> binding.scrollContenido.smoothScrollTo(
                0, rutinas ? binding.tituloRutinas.getTop() : 0));
    }
}
