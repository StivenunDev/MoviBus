package com.example.movibus.ui.selecAsientos;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.movibus.data.model.Asiento;
import com.example.movibus.data.model.viajeProgramado;

import java.util.ArrayList;
import java.util.HashMap; // 🔑 Nuevo Import
import java.util.List;
import java.util.Map; // 🔑 Nuevo Import

public class SeleccionAsientoViewModel extends ViewModel {

    // 🔑 SCALABILITY: Usar un mapa para almacenar los asientos por piso.
    private final MutableLiveData<Map<Integer, List<Asiento>>> mapaAsientos = new MutableLiveData<>(new HashMap<>());
    private final MutableLiveData<List<Asiento>> asientosSeleccionados = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<Double> precioTotal = new MutableLiveData<>(0.0);
    private viajeProgramado viajeActual;

    // 🔑 Getter modificado
    public LiveData<Map<Integer, List<Asiento>>> getMapaAsientos() { return mapaAsientos; }
    public LiveData<List<Asiento>> getAsientosSeleccionados() { return asientosSeleccionados; }
    public LiveData<Double> getPrecioTotal() { return precioTotal; }

    public void setViajeActual(viajeProgramado viaje) {
        this.viajeActual = viaje;
        cargarMapaAsientos();
    }

    public void cargarMapaAsientos() {
        Map<Integer, List<Asiento>> nuevoMapa = new HashMap<>();
        List<Asiento> listaPiso1 = new ArrayList<>();

        // --- LÓGICA DE PRUEBA: Simulación de bus de un solo piso (PISO 1) ---
        for (int i = 1; i <= 40; i++) {
            if ((i - 1) % 4 == 2) {
                listaPiso1.add(new Asiento("", 1, Asiento.Estado.PASILLO));
            }
            Asiento.Estado estado = (i == 1 || i == 5 || i == 20) ? Asiento.Estado.OCUPADO : Asiento.Estado.DISPONIBLE;
            listaPiso1.add(new Asiento(String.valueOf(i), 1, estado));
        }

        // 🔑 Solo cargamos el PISO 1 por ahora
        nuevoMapa.put(1, listaPiso1);

        mapaAsientos.setValue(nuevoMapa);
    }

    public void toggleAsiento(Asiento asiento) {
        // ... (Lógica de selección/deselección de asientos) ...

        List<Asiento> currentSelection = asientosSeleccionados.getValue();
        if (currentSelection == null) return;

        // (Lógica de selección/deselección de asientos y remoción/adición de currentSelection)
        if (asiento.getEstado() == Asiento.Estado.SELECCIONADO) {
            asiento.setEstado(Asiento.Estado.DISPONIBLE);
            currentSelection.removeIf(s -> s.getNumero().equals(asiento.getNumero()));
        } else if (asiento.getEstado() == Asiento.Estado.DISPONIBLE) {
            asiento.setEstado(Asiento.Estado.SELECCIONADO);
            currentSelection.add(asiento);
        }

        asientosSeleccionados.setValue(currentSelection);
        calcularPrecioTotal();

        // 🔑 Forzar la emisión del LiveData del mapa para actualizar la UI
        Map<Integer, List<Asiento>> currentMap = mapaAsientos.getValue();
        if (currentMap != null) {
            mapaAsientos.setValue(currentMap);
        }
    }

    private void calcularPrecioTotal() {
        // ... (Lógica de cálculo se mantiene) ...
        if (viajeActual == null) {
            precioTotal.setValue(0.0);
            return;
        }

        List<Asiento> seleccionados = asientosSeleccionados.getValue();
        if (seleccionados == null) return;

        double precioBase = viajeActual.getPrecio();
        double total = precioBase * seleccionados.size();

        precioTotal.setValue(total);
    }
}