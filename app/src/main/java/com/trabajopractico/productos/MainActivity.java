package com.trabajopractico.productos;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.trabajopractico.productos.databinding.ActivityMainBinding;
import com.trabajopractico.productos.modelo.Producto;

import java.util.ArrayList;

// Activity principal: funciona como menu navegable.
// Tiene el ArrayList<Producto> publico y estatico que pide el enunciado:
// Los ViewModels la leen y le escriben.
public class MainActivity extends AppCompatActivity {

    // Lista compartida en memoria
    public static ArrayList<Producto> productos = new ArrayList<>();

    private ActivityMainBinding binding;
    private MainActivityViewModel vm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        vm = ViewModelProvider.AndroidViewModelFactory.getInstance(getApplication())
                .create(MainActivityViewModel.class);
        setContentView(binding.getRoot());

        vm.getMostrarDialogoSalir().observe(this, new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean mostrar) {
                if (mostrar != null && mostrar) {
                    mostrarDialogoSalir();
                }
            }
        });

        binding.btnCargar.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CargarActivity.class))
        );

        binding.btnListar.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ListarActivity.class))
        );

        binding.btnSalir.setOnClickListener(v -> vm.solicitarSalir());
    }

    private void mostrarDialogoSalir() {
        new AlertDialog.Builder(this)
                .setTitle("Salir")
                .setMessage("¿Está seguro que desea salir de la aplicación?")
                .setPositiveButton("Sí", (dialog, which) -> {
                    vm.confirmarSalir();
                    finishAffinity();
                })
                .setNegativeButton("No", (dialog, which) -> {
                    vm.cancelarSalir();
                    dialog.dismiss();
                })
                .setCancelable(false)
                .show();
    }
}
