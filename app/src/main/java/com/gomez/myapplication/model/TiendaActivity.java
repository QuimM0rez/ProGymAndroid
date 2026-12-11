package com.gomez.myapplication.model;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.gomez.myapplication.Desafio;
import com.gomez.myapplication.LoginActivity;
import com.gomez.myapplication.MainActivity;
import com.gomez.myapplication.Ranking;
import com.gomez.myapplication.databinding.ActivityTiendaBinding;

public class TiendaActivity extends AppCompatActivity {

    private ActivityTiendaBinding binding;
    private TiendaDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityTiendaBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new TiendaDbHelper(this);

        binding.btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irMain = new Intent(TiendaActivity.this, MainActivity.class);
                startActivity(irMain);
                finish();
            }
        });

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

        binding.btnCanjearBotella.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                procesarCanje(TiendaDbHelper.ITEM_BOTELLA, TiendaDbHelper.COSTO_BOTELLA);
            }
        });

        binding.btnCanjearToalla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                procesarCanje(TiendaDbHelper.ITEM_TOALLA, TiendaDbHelper.COSTO_TOALLA);
            }
        });

        binding.btnCanjearCreatina.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                procesarCanje(TiendaDbHelper.ITEM_CREATINA, TiendaDbHelper.COSTO_CREATINA);
            }
        });

        binding.btnCanjearProteina.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                procesarCanje(TiendaDbHelper.ITEM_PROTEINA, TiendaDbHelper.COSTO_PROTEINA);
            }
        });

        binding.navHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irMain = new Intent(TiendaActivity.this, MainActivity.class);
                startActivity(irMain);
                finish();
            }
        });

        binding.navTienda.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TiendaActivity.this, "Ya estás en la Tienda de Recompensas", Toast.LENGTH_SHORT).show();
            }
        });

        binding.navDumbbell.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irMain = new Intent(TiendaActivity.this, MainActivity.class);
                startActivity(irMain);
                finish();
            }
        });

        binding.navShield.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irRanking = new Intent(TiendaActivity.this, Ranking.class);
                startActivity(irRanking);
            }
        });

        binding.navTrophy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irDesafio = new Intent(TiendaActivity.this, Desafio.class);
                startActivity(irDesafio);
            }
        });

        binding.navDots.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irLogin = new Intent(TiendaActivity.this, LoginActivity.class);
                startActivity(irLogin);
                finish();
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