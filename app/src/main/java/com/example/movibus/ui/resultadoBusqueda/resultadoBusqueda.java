package com.example.movibus.ui.resultadoBusqueda;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.movibus.R;
import com.example.movibus.data.model.viajeProgramado;
import com.example.movibus.databinding.FragmentResultadoBusquedaBinding;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import java.util.ArrayList;
import java.util.List;

import android.widget.ImageButton;
import androidx.navigation.Navigation;

import androidx.navigation.fragment.NavHostFragment; // Nuevo import
import com.example.movibus.data.model.viajeProgramado;

public class resultadoBusqueda extends Fragment implements resultadoBusquedaAdapter.OnItemClickListener{

    private FragmentResultadoBusquedaBinding binding;
    private resultadoBusquedaAdapter adapter;
    private List<viajeProgramado> resultadosDePrueba = new ArrayList<>();

    // Variables para almacenar los argumentos
    private String origenNombre;
    private String destinoNombre;
    private long fechaIdaMillis;
    private long fechaRegresoMillis; // Opcional


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Leer los argumentos pasados
        if (getArguments() != null) {
            origenNombre = getArguments().getString("origenNombre");
            destinoNombre = getArguments().getString("destinoNombre");
            fechaIdaMillis = getArguments().getLong("fechaIda");
            fechaRegresoMillis = getArguments().getLong("fechaRegreso"); // Si es 0L, no hay regreso
        }
    }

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
        updateSearchInfo(); //Muestra la info de la búsqueda
        loadDummyData();
        ImageButton closeButton = view.findViewById(R.id.close_button);
        if (closeButton != null) {
            closeButton.setOnClickListener(v -> {
                // Volver al fragmento anterior (Inicio), simulando el botón de retroceso.
                Navigation.findNavController(v).popBackStack();
            });
        }
    }
    // MÉTODO para actualizar la cabecera de la búsqueda
    private void updateSearchInfo() {
        if (origenNombre != null && destinoNombre != null && fechaIdaMillis > 0) {
            // Formatear la fecha
            // Usamos Locale para asegurar el formato de día de la semana correcto
            SimpleDateFormat sdf = new SimpleDateFormat("EEE, d MMM", new Locale("es", "ES"));
            String fechaIda = sdf.format(new Date(fechaIdaMillis));

            // Construir la cadena de información
            String infoBusqueda = String.format("%s -> %s (%s)", origenNombre, destinoNombre, fechaIda);

            // Actualizar el TextView (asumiendo que tiene el ID 'lbl_informacion_busqueda' en el layout)
            binding.lblInformacionBusqueda.setText(infoBusqueda);

            // Nota: Aquí se realizaría la llamada al ViewModel/Repository para buscar viajes reales
        }
    }
    private void setupRecyclerView() {
        adapter = new resultadoBusquedaAdapter(resultadosDePrueba,this);
        binding.recyclerViewResultados.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerViewResultados.setAdapter(adapter);
    }
    @Override
    public void onItemClick(viajeProgramado viaje) {
        // 1. Crear Bundle
        Bundle bundle = new Bundle();

        // Pasar el objeto Viaje (debe ser Serializable)
        bundle.putSerializable("viajeSeleccionado", viaje);

        // Reutilizamos los argumentos de la búsqueda inicial (origen, destino, fechas)
        // Ya que son necesarios para mostrar el contexto en la pantalla de asientos.
        bundle.putString("origenNombre", origenNombre);
        bundle.putString("destinoNombre", destinoNombre);
        bundle.putLong("fechaIda", fechaIdaMillis);
        if (fechaRegresoMillis > 0) {
            bundle.putLong("fechaRegreso", fechaRegresoMillis);
        }

        // 2. Navegar al Fragmento de Selección de Asiento
        NavHostFragment.findNavController(this).navigate(R.id.action_resultadoBusqueda_to_seleccionAsientoFragmento, bundle);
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