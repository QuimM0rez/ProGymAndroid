package com.gomez.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.gomez.myapplication.databinding.ActivityTiendaBinding;
import com.gomez.myapplication.model.TiendaDbHelper;

public class TiendaActivity extends AppCompatActivity {

    // paso 1 declaro la variable binding
    private ActivityTiendaBinding binding;
    private TiendaDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // paso 2 asigno en la variable el activity
        binding = ActivityTiendaBinding.inflate(getLayoutInflater());

        // paso 3 seteo o configuro
        setContentView(binding.getRoot());
        BarraInferior.conectar(this, binding.barra, R.id.tabTienda);

        dbHelper = new TiendaDbHelper(this);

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
                int puntos = dbHelper.obtenerPuntos();
                Toast.makeText(
                        TiendaActivity.this,
                        "Tienes " + puntos + " puntos disponibles para canjear",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        // Botón canjear botella
        binding.btnCanjearBotella.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                procesarCanje(TiendaDbHelper.ITEM_BOTELLA, TiendaDbHelper.COSTO_BOTELLA);
            }
        });

        // Botón canjear toalla
        binding.btnCanjearToalla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                procesarCanje(TiendaDbHelper.ITEM_TOALLA, TiendaDbHelper.COSTO_TOALLA);
            }
        });

        // Botón canjear creatina
        binding.btnCanjearCreatina.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                procesarCanje(TiendaDbHelper.ITEM_CREATINA, TiendaDbHelper.COSTO_CREATINA);
            }
        });

        // Botón canjear proteína
        binding.btnCanjearProteina.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                procesarCanje(TiendaDbHelper.ITEM_PROTEINA, TiendaDbHelper.COSTO_PROTEINA);
            }
        });
    }

    private void procesarCanje(String nombreRecompensa, int costo) {
        boolean exito = dbHelper.canjearRecompensa(nombreRecompensa, costo);
        if (exito) {
            int restantes = dbHelper.obtenerPuntos();
            Toast.makeText(
                    this,
                    "¡Canjeaste " + nombreRecompensa + " por " + costo + " puntos! Saldo: " + restantes,
                    Toast.LENGTH_SHORT
            ).show();
        } else {
            int actuales = dbHelper.obtenerPuntos();
            Toast.makeText(
                    this,
                    "Puntos insuficientes (" + actuales + "/" + costo + ")",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
