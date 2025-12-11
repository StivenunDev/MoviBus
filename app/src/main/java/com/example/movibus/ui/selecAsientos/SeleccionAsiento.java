package com.example.movibus.ui.selecAsientos;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;

import com.example.movibus.R;
import com.example.movibus.data.model.Asiento;
import com.example.movibus.data.model.viajeProgramado;
import com.example.movibus.databinding.FragmentSeleccionAsientoBinding;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class SeleccionAsiento extends Fragment implements AsientoAdapter.OnSeatClickListener {

    private FragmentSeleccionAsientoBinding binding;
    private SeleccionAsientoViewModel viewModel;
    private viajeProgramado viajeSeleccionado;

    // 🔑 Almacenamos los adaptadores en un mapa para acceso escalable por piso.
    private final Map<Integer, AsientoAdapter> adapterMap = new HashMap<>();

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        viewModel = new ViewModelProvider(this).get(SeleccionAsientoViewModel.class);

        // 🔑 1. Recuperar argumentos y pasar el viaje al ViewModel
        if (getArguments() != null) {
            viajeSeleccionado = (viajeProgramado) getArguments().getSerializable("viajeSeleccionado");
            if (viajeSeleccionado != null) {
                viewModel.setViajeActual(viajeSeleccionado);
            }
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Asumiendo que has creado el FragmentSeleccionAsientoBinding
        binding = FragmentSeleccionAsientoBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        configurarUIInicial();
        setupRecyclerViews();
        setupObservers();
        setupListeners();
    }

    private void configurarUIInicial() {
        if (viajeSeleccionado == null || getArguments() == null) return;

        // Recuperar argumentos de contexto
        String origen = getArguments().getString("origenNombre", "Origen Desconocido");
        String destino = getArguments().getString("destinoNombre", "Destino Desconocido");
        long fechaIdaMillis = getArguments().getLong("fechaIda", 0L);

        SimpleDateFormat sdf = new SimpleDateFormat("EEE, d MMM", new Locale("es", "ES"));
        String fechaIda = (fechaIdaMillis > 0) ? sdf.format(new Date(fechaIdaMillis)) : "Fecha Desconocida";

        // 🔑 Actualizar Encabezado
        String routeText = String.format("%s → %s (%s)", origen, destino, fechaIda);
        String departureInfo = String.format("%s | %s", viajeSeleccionado.getHoraSalida(), viajeSeleccionado.getServicio());

        binding.lblRouteDate.setText(routeText);
        binding.lblDepartureInfo.setText(departureInfo);
    }

    private void setupRecyclerViews() {
// 🔑 Inicializar los adaptadores (Piso 1 y Piso 2) en el mapa.
        // Se inicializan con listas vacías; la data real viene del LiveData.

        // Configuración para PISO 1 (Visible)
        adapterMap.put(1, new AsientoAdapter(getContext(), new ArrayList<>(), this));
        binding.recyclerPiso1.setLayoutManager(new GridLayoutManager(getContext(), 5));
        binding.recyclerPiso1.setAdapter(adapterMap.get(1));

        // Configuración para PISO 2 (Oculto, pero listo para ser rellenado)

        adapterMap.put(2, new AsientoAdapter(getContext(), new ArrayList<>(), this));
        binding.recyclerPiso2.setLayoutManager(new GridLayoutManager(getContext(), 5));
        binding.recyclerPiso2.setAdapter(adapterMap.get(2));

        // Aseguramos que el Piso 2 esté oculto
        binding.lblPiso2Title.setVisibility(View.GONE);
        binding.recyclerPiso2.setVisibility(View.GONE);
    }

    private void setupObservers() {

        // 🔑 Observador PRINCIPAL: Responde a los cambios en el mapa de asientos (incluye Piso 1 y Piso 2)
        viewModel.getMapaAsientos().observe(getViewLifecycleOwner(), mapaAsientos -> {

            boolean hasPiso2 = mapaAsientos.containsKey(2) && !mapaAsientos.get(2).isEmpty();

            // === PISO 1 ===
            if (mapaAsientos.containsKey(1)) {
                List<Asiento> asientosPiso1 = mapaAsientos.get(1);
                AsientoAdapter adapter = adapterMap.get(1);

                adapter.updateAsientos(asientosPiso1);
                // Actualizar el título dependiendo si es bus de 1 o 2 pisos
                binding.lblPiso1Title.setText(hasPiso2 ? "Primer piso" : "Elige tus asientos");

            }

            // === PISO 2 (Control de Visibilidad para Escalabilidad) ===
            if (hasPiso2) {
                List<Asiento> asientosPiso2 = mapaAsientos.get(2);
                AsientoAdapter adapter = adapterMap.get(2);
                adapter.updateAsientos(asientosPiso2);


                binding.lblPiso2Title.setVisibility(View.VISIBLE);
                binding.recyclerPiso2.setVisibility(View.VISIBLE);

            } else {
                // Ocultar si la data del piso 2 está vacía
                binding.lblPiso2Title.setVisibility(View.GONE);
                binding.recyclerPiso2.setVisibility(View.GONE);
            }
        });

        // 🔑 Observador de Precio Total y Botón de Continuar (se mantiene igual)
        viewModel.getPrecioTotal().observe(getViewLifecycleOwner(), total -> {
            // ... (Lógica de actualización de precio y contador se mantiene)
            binding.lblTotalPrice.setText(String.format(Locale.getDefault(), "S/. %.2f", total));

            List<Asiento> seleccionados = viewModel.getAsientosSeleccionados().getValue();
            int numSeats = (seleccionados != null) ? seleccionados.size() : 0;

            binding.lblSeatsSelected.setText(String.format(Locale.getDefault(), "%d asientos seleccionados", numSeats));

            binding.btnContinuePassenger.setEnabled(numSeats > 0);
        });
    }
    private void setupListeners() {
        // 🔑 Listener para el botón Continuar
        binding.btnContinuePassenger.setOnClickListener(v -> {
            // Lógica de navegación al Fragmento de Información del Pasajero
            Toast.makeText(getContext(), "Navegando a Ingreso de Pasajeros...", Toast.LENGTH_SHORT).show();
            // Próximo paso: NavHostFragment.findNavController(v).navigate(R.id.action_seleccionAsientoFragmento_to_infoPasajeroFragmento);
        });

        // Nota: El botón de retroceso (hardware o toolbar) está manejado por Navigation Component.
    }

    // 🔑 Implementación del Clic en el Asiento
    @Override
    public void onSeatClick(Asiento asiento) {
        viewModel.toggleAsiento(asiento);
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}