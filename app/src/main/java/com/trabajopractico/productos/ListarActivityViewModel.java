package com.trabajopractico.productos;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.trabajopractico.productos.modelo.Producto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// ViewModel de ListarActivity.
// MutableLiveData arranca en null y se crea lazy en el getter.
// Lee la lista estatica de MainActivity, la ordena por descripcion
// y la publica para que la Activity la dibuje en el RecyclerView.
public class ListarActivityViewModel extends AndroidViewModel {

    private MutableLiveData<List<Producto>> listaMutable = null;

    public ListarActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<List<Producto>> getListaMutable() {
        if (listaMutable == null) {
            listaMutable = new MutableLiveData<>();
        }
        return listaMutable;
    }

    public void cargarListaProductos() {
        if (listaMutable == null) {
            listaMutable = new MutableLiveData<>();
        }

        // Copia defensiva para no mutar la lista original al ordenar.
        List<Producto> copia = new ArrayList<>(MainActivity.productos);

        Collections.sort(copia, new Comparator<Producto>() {
            @Override
            public int compare(Producto a, Producto b) {
                return a.getDescripcion().compareToIgnoreCase(b.getDescripcion());
            }
        });

        listaMutable.setValue(copia);
    }
}
