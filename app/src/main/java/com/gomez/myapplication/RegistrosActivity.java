package com.gomez.myapplication;

import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.text.InputType;
import android.util.Patterns;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.gomez.myapplication.databinding.ActivityRegistrosBinding;
import com.gomez.myapplication.model.Gimnasio;
import com.gomez.myapplication.model.Manager;
import com.gomez.myapplication.model.Usuario;

public class RegistrosActivity extends AppCompatActivity {
    public static final String EXTRA_USUARIOS = "mostrar_usuarios";
    private ActivityRegistrosBinding binding;
    private Manager manager;
    private boolean usuarios;

    @Override
    protected void onCreate(Bundle estado) {
        super.onCreate(estado);
        binding = ActivityRegistrosBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        BarraInferior.conectar(this, binding.barra, R.id.tabMas);
        manager = new Manager(this);
        usuarios = getIntent().getBooleanExtra(EXTRA_USUARIOS, false);

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vista.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });
        binding.titulo.setText(usuarios ? R.string.reg_usuarios : R.string.reg_gimnasios);
        binding.etiquetaNombre.setHint(usuarios ? R.string.reg_nombre_usuario : R.string.reg_nombre_gimnasio);
        binding.etiquetaDetalle.setHint(usuarios ? R.string.reg_correo : R.string.reg_ciudad);
        binding.detalle.setInputType(InputType.TYPE_CLASS_TEXT | (usuarios
                ? InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS : InputType.TYPE_TEXT_FLAG_CAP_WORDS));

        binding.guardar.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                guardar();
            }
        });
        binding.listar.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                listar();
                binding.resultado.requestFocus();
                binding.resultado.announceForAccessibility(binding.resultado.getText());
            }
        });
        binding.volver.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                finish();
            }
        });
        listar();
    }

    private void guardar() {
        String nombre = binding.nombre.getText().toString().trim();
        String detalle = binding.detalle.getText().toString().trim();
        binding.etiquetaNombre.setError(null);
        binding.etiquetaDetalle.setError(null);
        if (nombre.isEmpty()) {
            binding.etiquetaNombre.setError(getString(R.string.reg_falta_nombre));
            binding.nombre.requestFocus();
            return;
        }
        if (detalle.isEmpty() || (usuarios && !Patterns.EMAIL_ADDRESS.matcher(detalle).matches())) {
            binding.etiquetaDetalle.setError(getString(usuarios ? R.string.reg_falta_correo : R.string.reg_falta_ciudad));
            binding.detalle.requestFocus();
            return;
        }
        try {
            if (usuarios) {
                manager.insertarUsuario(new Usuario(nombre, detalle));
            } else {
                manager.insertarGimnasio(new Gimnasio(nombre, detalle));
            }
        } catch (SQLiteConstraintException e) {
            binding.etiquetaDetalle.setError(getString(usuarios ? R.string.reg_correo_repetido : R.string.reg_gym_repetido));
            return;
        } catch (SQLiteException e) {
            Toast.makeText(this, R.string.reg_error_guardar, Toast.LENGTH_LONG).show();
            return;
        }
        binding.nombre.setText("");
        binding.detalle.setText("");
        Toast.makeText(this, R.string.reg_guardado, Toast.LENGTH_SHORT).show();
        listar();
    }

    private void listar() {
        StringBuilder texto = new StringBuilder();
        try {
            if (usuarios) {
                for (Usuario usuario : manager.listarUsuarios()) {
                    agregarFila(texto, usuario.getNombre(), usuario.getCorreo());
                }
            } else {
                for (Gimnasio gimnasio : manager.listarGimnasios()) {
                    agregarFila(texto, gimnasio.getNombre(), gimnasio.getCiudad());
                }
            }
            binding.resultado.setText(texto.length() == 0 ? getString(R.string.reg_vacio) : texto.toString());
        } catch (SQLiteException e) {
            binding.resultado.setText(R.string.reg_error_listar);
        }
    }

    private void agregarFila(StringBuilder texto, String nombre, String detalle) {
        if (texto.length() > 0) texto.append("\n\n");
        texto.append(nombre).append("\n").append(detalle);
    }

    @Override
    protected void onDestroy() {
        manager.cerrar();
        super.onDestroy();
    }
}
