package com.example.movibus.ui.inicio.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.movibus.data.model.Terminal;

import java.util.ArrayList;
import java.util.List;

public class inicioViewmodel extends ViewModel {


    private final MutableLiveData<List<Terminal>> terminales = new MutableLiveData<>();
    private final MutableLiveData<String> error = new MutableLiveData<>();
    public LiveData<List<Terminal>>  getTerminales(){return terminales;}
    public LiveData<String> getError() {return error;}



    public void cargarTerminales() {

        // --- AVISO: Lógica de base de datos irá aquí ---
        // Por ahora, usamos datos de prueba para no bloquear el desarrollo de la UI.
        // En la siguiente fase, reemplazaremos esto con la llamada real al Repositorio.

        List<Terminal> listaDePrueba = new ArrayList<>();
        listaDePrueba.add(new Terminal(1, "Trujillo - Terrapuerto"));
        listaDePrueba.add(new Terminal(2, "Lima - Plaza Norte"));
        listaDePrueba.add(new Terminal(3, "Chiclayo - Agencia Central"));
        listaDePrueba.add(new Terminal(4, "Piura - Terminal Terrestre"));
        listaDePrueba.add(new Terminal(5, "Arequipa - Terrapuerto"));
        listaDePrueba.add(new Terminal(6, "Cusco - Terminal Terrestre"));

        terminales.setValue(listaDePrueba);

        // Ejemplo de cómo manejarías un error
        // error.setValue("No se pudo conectar a la base de datos.");
    }

}
