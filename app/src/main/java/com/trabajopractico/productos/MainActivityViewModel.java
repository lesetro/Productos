package com.trabajopractico.productos;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

// ViewModel asociado a MainActivity. Maneja la logica del menu

public class MainActivityViewModel extends AndroidViewModel {

    private MutableLiveData<Boolean> mostrarDialogoSalir = null;

    public MainActivityViewModel(@NonNull Application application) {

        super(application);
    }

    public LiveData<Boolean> getMostrarDialogoSalir() {
        if (mostrarDialogoSalir == null) {
            mostrarDialogoSalir = new MutableLiveData<>();
        }
        return mostrarDialogoSalir;
    }

    public void solicitarSalir() {
        if (mostrarDialogoSalir == null) {
            mostrarDialogoSalir = new MutableLiveData<>();
        }
        mostrarDialogoSalir.setValue(true);
    }

    public void confirmarSalir() {
        if (mostrarDialogoSalir == null) {
            mostrarDialogoSalir = new MutableLiveData<>();
        }
        mostrarDialogoSalir.setValue(false);
    }

    public void cancelarSalir() {
        if (mostrarDialogoSalir == null) {
            mostrarDialogoSalir = new MutableLiveData<>();
        }
        mostrarDialogoSalir.setValue(false);
    }
}
