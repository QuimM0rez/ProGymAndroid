package com.gomez.myapplication;

import android.app.Activity;
import android.content.Intent;
import android.view.View;

import androidx.appcompat.widget.PopupMenu;

import com.gomez.myapplication.databinding.BarraInferiorBinding;

public final class BarraInferior {
    static final String MOSTRAR_RUTINAS = "mostrar_rutinas";

    private BarraInferior() {}

    static void conectar(Activity pantalla, BarraInferiorBinding barra, int activa) {
        marcar(barra, activa);
        barra.tabInicio.setOnClickListener(v -> inicio(pantalla, false));
        barra.tabRutinas.setOnClickListener(v -> inicio(pantalla, true));
        barra.tabTienda.setOnClickListener(v -> abrir(pantalla, TiendaActivity.class));
        barra.tabLiga.setOnClickListener(v -> abrir(pantalla, Ranking.class));
        barra.tabRetos.setOnClickListener(v -> abrir(pantalla, Desafio.class));
        barra.tabMas.setOnClickListener(v -> {
            PopupMenu menu = new PopupMenu(pantalla, v);
            menu.getMenu().add(0, R.string.nav_comunidad, 0, R.string.nav_comunidad);
            menu.getMenu().add(0, R.string.nav_sedes, 1, R.string.nav_sedes);
            menu.getMenu().add(0, R.string.nav_reg_usuarios, 2, R.string.nav_reg_usuarios);
            menu.getMenu().add(0, R.string.nav_reg_gimnasios, 3, R.string.nav_reg_gimnasios);
            menu.getMenu().add(0, R.string.nav_salir, 4, R.string.nav_salir);
            menu.setOnMenuItemClickListener(opcion -> {
                int id = opcion.getItemId();
                if (id == R.string.nav_salir) {
                    Intent ingreso = new Intent(pantalla, LoginActivity.class);
                    ingreso.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    pantalla.startActivity(ingreso);
                } else if (id == R.string.nav_comunidad) {
                    abrir(pantalla, UsuariosActivity.class);
                } else if (id == R.string.nav_sedes) {
                    abrir(pantalla, GimnasiosActivity.class);
                } else {
                    boolean usuarios = id == R.string.nav_reg_usuarios;
                    if (pantalla instanceof RegistrosActivity &&
                            usuarios == pantalla.getIntent().getBooleanExtra(RegistrosActivity.EXTRA_USUARIOS, false)) {
                        return true;
                    }
                    Intent registros = new Intent(pantalla, RegistrosActivity.class);
                    registros.putExtra(RegistrosActivity.EXTRA_USUARIOS, usuarios);
                    pantalla.startActivity(registros);
                    if (pantalla instanceof RegistrosActivity) pantalla.finish();
                }
                return true;
            });
            menu.show();
        });
    }

    static void marcar(BarraInferiorBinding barra, int activa) {
        for (View opcion : new View[]{barra.tabInicio, barra.tabRutinas, barra.tabLiga,
                barra.tabRetos, barra.tabTienda, barra.tabMas}) {
            opcion.setSelected(opcion.getId() == activa);
        }
    }

    private static void inicio(Activity pantalla, boolean rutinas) {
        if (pantalla instanceof MainActivity) {
            ((MainActivity) pantalla).mostrarSeccion(rutinas);
            return;
        }
        Intent intent = new Intent(pantalla, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        intent.putExtra(MOSTRAR_RUTINAS, rutinas);
        pantalla.startActivity(intent);
        pantalla.finish();
    }

    private static void abrir(Activity pantalla, Class<? extends Activity> destino) {
        if (pantalla.getClass() == destino) return;
        Intent intent = new Intent(pantalla, destino);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        pantalla.startActivity(intent);
        if (!(pantalla instanceof MainActivity)) pantalla.finish();
    }
}
