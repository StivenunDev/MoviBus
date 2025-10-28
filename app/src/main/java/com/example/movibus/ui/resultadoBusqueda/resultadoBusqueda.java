package com.example.movibus.ui.resultadoBusqueda;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.movibus.data.model.viajeProgramado;
import com.example.movibus.databinding.FragmentResultadoBusquedaBinding;

import java.util.ArrayList;
import java.util.List;

public class resultadoBusqueda extends Fragment {

    private FragmentResultadoBusquedaBinding binding;
    private resultadoBusquedaAdapter adapter;
    private List<viajeProgramado> resultadosDePrueba = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentResultadoBusquedaBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setupRecyclerView();
        loadDummyData();
    }

    private void setupRecyclerView() {
        adapter = new resultadoBusquedaAdapter(resultadosDePrueba);
        binding.recyclerViewResultados.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerViewResultados.setAdapter(adapter);
    }

    private void loadDummyData() {
        // --- DATOS DE PRUEBA ---
        resultadosDePrueba.add(new viajeProgramado("19:31 pm", "El Ejercito, Trujillo", "06:37 am", "28 de Julio, Lima", 54, "11h 6m", 60.00, "Superciva 160°/140°"));
        resultadosDePrueba.add(new viajeProgramado("20:00 pm", "Terrapuerto", "07:00 am", "Plaza Norte, Lima", 30, "11h 0m", 75.00, "Servicio VIP 180°"));
        resultadosDePrueba.add(new viajeProgramado("20:30 pm", "El Ejercito, Trujillo", "08:00 am", "Javier Prado, Lima", 15, "11h 30m", 55.00, "Económico"));
        adapter.notifyDataSetChanged(); // Notifica al adaptador que los datos han cambiado
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}