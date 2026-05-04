package com.trabajopractico.productos;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.trabajopractico.productos.databinding.ActivityCargarBinding;

// Activity de carga. Solo lee los EditText y se los pasa al ViewModel.
// La validacion (vacios, codigo duplicado, precio invaldo) la hace el VM.
public class CargarActivity extends AppCompatActivity {

    private ActivityCargarBinding binding;
    private CargarActivityViewModel vm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCargarBinding.inflate(getLayoutInflater());
        vm = ViewModelProvider.AndroidViewModelFactory.getInstance(getApplication())
                .create(CargarActivityViewModel.class);
        setContentView(binding.getRoot());

        vm.getMensaje().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String mensaje) {
                if (mensaje != null && !mensaje.isEmpty()) {
                    Toast.makeText(CargarActivity.this, mensaje, Toast.LENGTH_SHORT).show();
                }
            }
        });

        vm.getProductoGuardado().observe(this, new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean exito) {
                if (exito != null && exito) {
                    binding.etCodigo.setText("");
                    binding.etDescripcion.setText("");
                    binding.etPrecio.setText("");
                    binding.etCodigo.requestFocus();
                    vm.resetearProductoGuardado();
                }
            }
        });

        binding.btnGuardar.setOnClickListener(v ->
                vm.guardarProducto(
                        binding.etCodigo.getText().toString(),
                        binding.etDescripcion.getText().toString(),
                        binding.etPrecio.getText().toString()
                )
        );

        binding.btnVolver.setOnClickListener(v -> finish());
    }
}
