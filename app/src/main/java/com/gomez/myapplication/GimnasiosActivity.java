package com.gomez.myapplication;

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
        BarraInferior.conectar(this, binding.barra, R.id.tabMas);

        // paso 4 funcion onclick
        // Botón volver
        binding.btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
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
    }
}
