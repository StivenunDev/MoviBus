package com.example.movibus.ui.resultadoBusqueda;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.movibus.R;
import com.example.movibus.data.model.viajeProgramado; // Import del modelo
import java.util.List;
import java.util.Locale;
import com.google.android.material.button.MaterialButton;

public class resultadoBusquedaAdapter extends RecyclerView.Adapter<resultadoBusquedaAdapter.ResultViewHolder> {

    private final List<viajeProgramado> viajes;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(viajeProgramado viaje);
    }
    public resultadoBusquedaAdapter(List<viajeProgramado> viajes, OnItemClickListener listener) {
        this.viajes = viajes;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ResultViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_resultado_busqueda, parent, false);
        return new ResultViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ResultViewHolder holder, int position) {
        viajeProgramado viaje = viajes.get(position);
        holder.bind(viaje);

        // 🔑 Modificación: Asignar el click listener al botón 'btn_buscar'
        holder.buscarButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(viaje);
            }
        });
    }

    @Override
    public int getItemCount() {
        return viajes.size();
    }

    static class ResultViewHolder extends RecyclerView.ViewHolder {
        // 🔑 Se elimina la referencia al TextView de precio
        private TextView serviceType, departureTime, departureTerminal, arrivalTime, arrivalTerminal, duration, seatsAvailable;
        private MaterialButton buscarButton; // 🔑 Nuevo: Referencia al botón

        public ResultViewHolder(@NonNull View itemView) {
            super(itemView);

            // ... (búsqueda de TextViews existentes)
            serviceType = itemView.findViewById(R.id.service_type_text);
            departureTime = itemView.findViewById(R.id.departure_time_text);
            departureTerminal = itemView.findViewById(R.id.departure_terminal_text);
            arrivalTime = itemView.findViewById(R.id.arrival_time_text);
            arrivalTerminal = itemView.findViewById(R.id.arrival_terminal_text);
            duration = itemView.findViewById(R.id.duration_text);
            seatsAvailable = itemView.findViewById(R.id.seats_available_text);

            // 🔑 Encontrar el nuevo botón por su ID
            buscarButton = itemView.findViewById(R.id.btn_buscar);
        }

        public void bind(viajeProgramado viaje) {
            serviceType.setText(viaje.getServicio());
            departureTime.setText(viaje.getHoraSalida());
            departureTerminal.setText(viaje.getTerminalSalida());
            arrivalTime.setText(viaje.getHoraLlegada());
            arrivalTerminal.setText(viaje.getTerminalLlegada());
            duration.setText(viaje.getDuracionViaje());
            seatsAvailable.setText(String.format(Locale.getDefault(), "%d Disponibles", viaje.getAsientosDisponibles()));

            // 🔑 Modificación: Formatear el texto del botón con el precio
            buscarButton.setText(String.format(Locale.getDefault(), "S/. %.2f >>", viaje.getPrecio()));
        }
    }


}