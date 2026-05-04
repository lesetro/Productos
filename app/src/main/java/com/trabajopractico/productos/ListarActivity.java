package com.trabajopractico.productos;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.trabajopractico.productos.databinding.ActivityListarBinding;
import com.trabajopractico.productos.modelo.Producto;

import java.util.List;

// Activity de listado.
// inflar binding -> crear vm -> setContentView -> observe -> cargarLista.
public class ListarActivity extends AppCompatActivity {

    private ActivityListarBinding binding;
    private ListarActivityViewModel vm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityListarBinding.inflate(getLayoutInflater());
        vm = ViewModelProvider.AndroidViewModelFactory.getInstance(getApplication())
                .create(ListarActivityViewModel.class);
        setContentView(binding.getRoot());

        vm.getListaMutable().observe(this, new Observer<List<Producto>>() {
            @Override
            public void onChanged(List<Producto> productos) {
                ProductoAdapter pa = new ProductoAdapter(productos, ListarActivity.this, getLayoutInflater());
                LinearLayoutManager llm = new LinearLayoutManager(ListarActivity.this);
                binding.lista.setLayoutManager(llm);
                binding.lista.setAdapter(pa);

                if (productos.isEmpty()) {
                    binding.tvVacio.setVisibility(View.VISIBLE);
                    binding.lista.setVisibility(View.GONE);
                } else {
                    binding.tvVacio.setVisibility(View.GONE);
                    binding.lista.setVisibility(View.VISIBLE);
                }
            }
        });

        vm.cargarListaProductos();

        binding.btnVolver.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Si volvemos a esta pantalla luego de cargar un producto, refrescamos.
        vm.cargarListaProductos();
    }
}
