package com.gomez.myapplication;

import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.gomez.myapplication.databinding.ActivityDesafioBinding;
import com.gomez.myapplication.model.Manager;

public class Desafio extends AppCompatActivity {
    public static final String EXTRA_TITAN = "reto_titan";
    private ActivityDesafioBinding binding;
    private Manager manager;

    @Override
    protected void onCreate(Bundle estado) {
        super.onCreate(estado);
        binding = ActivityDesafioBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        BarraInferior.conectar(this, binding.barra, R.id.tabRetos);
        manager = new Manager(this);
        if (getIntent().getBooleanExtra(EXTRA_TITAN, false)) {
            binding.retoTitulo.setText(R.string.pg_titan);
            binding.retoDetalle.setText(R.string.pg_titan_detalle);
        }
        binding.btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View vista) {
                finish();
            }
        });
        binding.btnUsuarios.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View vista) {
                Intent usuarios = new Intent(Desafio.this, RegistrosActivity.class);
                usuarios.putExtra(RegistrosActivity.EXTRA_USUARIOS, true);
                startActivity(usuarios);
            }
        });
        binding.btnVolverMenu.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View vista) {
                Intent inicio = new Intent(Desafio.this, MainActivity.class);
                inicio.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(inicio);
                finish();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            int cantidad = manager.contarUsuarios();
            binding.estadoUsuarios.setText(cantidad == 0 ? getString(R.string.pg_sin_usuarios)
                    : getResources().getQuantityString(R.plurals.pg_cantidad_usuarios, cantidad, cantidad));
        } catch (SQLiteException e) {
            binding.estadoUsuarios.setText(R.string.pg_error_usuarios);
        }
    }

    @Override
    protected void onDestroy() {
        manager.cerrar();
        super.onDestroy();
    }
}
