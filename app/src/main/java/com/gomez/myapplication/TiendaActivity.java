package com.gomez.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.gomez.myapplication.databinding.ActivityTiendaBinding;

public class TiendaActivity extends AppCompatActivity {

    // paso 1 declaro la variable binding
    private ActivityTiendaBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // paso 2 asigno en la variable el activity
        binding = ActivityTiendaBinding.inflate(getLayoutInflater());

        // paso 3 seteo o configuro
        setContentView(binding.getRoot());
        BarraInferior.conectar(this, binding.barra, R.id.tabTienda);

        // paso 4 funcion onclick
        // Botón volver
        binding.btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Botón canjear puntos del encabezado
        binding.btnCanjearPuntos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TiendaActivity.this, "Tienes 750 puntos disponibles para canjear", Toast.LENGTH_SHORT).show();
            }
        });

        // Botón canjear botella
        binding.btnCanjearBotella.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TiendaActivity.this, "¡Canjeaste Botella Deportiva por 500 puntos!", Toast.LENGTH_SHORT).show();
            }
        });

        // Botón canjear toalla
        binding.btnCanjearToalla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TiendaActivity.this, "¡Canjeaste Toalla de Gimnasio por 300 puntos!", Toast.LENGTH_SHORT).show();
            }
        });

        // Botón canjear creatina
        binding.btnCanjearCreatina.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TiendaActivity.this, "¡Canjeaste Creatina Monohidrato por 1200 puntos!", Toast.LENGTH_SHORT).show();
            }
        });

        // Botón canjear proteína
        binding.btnCanjearProteina.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TiendaActivity.this, "¡Canjeaste Proteína Whey por 1500 puntos!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
