package com.trabajopractico.productos;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.trabajopractico.productos.modelo.Producto;

// ViewModel de CargarActivity.
// la Activity solo lee los EditText y dispara guardarProducto(...).
public class CargarActivityViewModel extends AndroidViewModel {

    private MutableLiveData<String> mensaje = null;
    private MutableLiveData<Boolean> productoGuardado = null;

    public CargarActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<String> getMensaje() {
        if (mensaje == null) {
            mensaje = new MutableLiveData<>();
        }
        return mensaje;
    }

    public LiveData<Boolean> getProductoGuardado() {
        if (productoGuardado == null) {
            productoGuardado = new MutableLiveData<>();
        }
        return productoGuardado;
    }

    public void guardarProducto(String codigo, String descripcion, String precioStr) {

        if (mensaje == null) {
            mensaje = new MutableLiveData<>();
        }
        if (productoGuardado == null) {
            productoGuardado = new MutableLiveData<>();
        }

        // Validacion 1: campos no vacios.
        if (codigo == null || codigo.trim().isEmpty()) {
            mensaje.setValue("El código no puede estar vacío");
            return;
        }
        if (descripcion == null || descripcion.trim().isEmpty()) {
            mensaje.setValue("La descripción no puede estar vacía");
            return;
        }
        if (precioStr == null || precioStr.trim().isEmpty()) {
            mensaje.setValue("El precio no puede estar vacío");
            return;
        }

        String codigoTrim = codigo.trim();
        String descripcionTrim = descripcion.trim();

        // Validacion 2: precio numerico y positivo.
        double precio;
        try {
            precio = Double.parseDouble(precioStr.trim());
        } catch (NumberFormatException e) {
            mensaje.setValue("El precio debe ser un número válido");
            return;
        }
        if (precio < 0) {
            mensaje.setValue("El precio no puede ser negativo");
            return;
        }

        // Validacion 3: codigo no repetido.
        for (Producto p : MainActivity.productos) {
            if (p.getCodigo().equalsIgnoreCase(codigoTrim)) {
                mensaje.setValue("Ya existe un producto con el código " + codigoTrim);
                return;
            }
        }

        // Alta efectiva.
        MainActivity.productos.add(new Producto(codigoTrim, descripcionTrim, precio));
        mensaje.setValue("Producto agregado correctamente");
        productoGuardado.setValue(true);
    }

    // Llamado desde la Activity luego de limpiar los campos, para que un
    // proximo alta no re-dispare el evento.
    public void resetearProductoGuardado() {
        if (productoGuardado == null) {
            productoGuardado = new MutableLiveData<>();
        }
        productoGuardado.setValue(false);
    }
}
