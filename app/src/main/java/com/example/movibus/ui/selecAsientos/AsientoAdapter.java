package com.example.movibus.ui.selecAsientos;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.movibus.R;
import com.example.movibus.data.model.Asiento;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class AsientoAdapter extends RecyclerView.Adapter<AsientoAdapter.AsientoViewHolder> {

    private  List<Asiento> asientos;
    private final OnSeatClickListener listener;
    private final Context context;

    public interface OnSeatClickListener {
        void onSeatClick(Asiento asiento);
    }

    public AsientoAdapter(Context context, List<Asiento> asientos, OnSeatClickListener listener) {
        this.context = context;
        this.asientos = asientos;
        this.listener = listener;
    }

    // 🔑 MÉTODO SETTER: Permite que el ViewModel actualice la lista.
    public void updateAsientos(List<Asiento> newAsientos) {
        this.asientos = newAsientos;
        // Notificar al RecyclerView que la data ha cambiado
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AsientoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_asiento_base, parent, false);
        return new AsientoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AsientoViewHolder holder, int position) {

        if (asientos == null || asientos.size() <= position) return;
        Asiento asiento = asientos.get(position);

        // 🔑 1. Configurar la apariencia y el estado
        configurarAsiento(holder.btnSeat, asiento);

        // 🔑 2. Configurar el evento de click (solo si está disponible)
        if (asiento.getEstado() == Asiento.Estado.DISPONIBLE || asiento.getEstado() == Asiento.Estado.SELECCIONADO) {
            holder.btnSeat.setOnClickListener(v -> listener.onSeatClick(asiento));
        } else {
            holder.btnSeat.setOnClickListener(null); // Desactivar clic
        }
    }

    private void configurarAsiento(MaterialButton button, Asiento asiento) {

        // Asientos de pasillo/espacios vacíos
        if (asiento.getEstado() == Asiento.Estado.PASILLO) {
            button.setVisibility(View.INVISIBLE);
            return;
        }

        button.setVisibility(View.VISIBLE);
        button.setText(asiento.getNumero());

        // Manejo de colores según el estado
        switch (asiento.getEstado()) {
            case DISPONIBLE:
                // Blanco con borde gris/púrpura
                button.setBackgroundTintList(ContextCompat.getColorStateList(context, android.R.color.white));
                button.setStrokeColor(ContextCompat.getColorStateList(context, R.color.purple)); // Asumimos R.color.purple para el borde
                button.setStrokeWidth(2);
                button.setTextColor(Color.BLACK);
                button.setEnabled(true);
                break;
            case SELECCIONADO:
                // Morado (o el color principal de la app)
                button.setBackgroundTintList(ContextCompat.getColorStateList(context, R.color.purple));
                button.setStrokeColor(ContextCompat.getColorStateList(context, R.color.purple));
                button.setTextColor(Color.WHITE);
                button.setEnabled(true);
                break;
            case OCUPADO:
                // Gris para asientos ya comprados o bloqueados
                button.setBackgroundTintList(ContextCompat.getColorStateList(context, R.color.black)); // Usamos black o un gris oscuro
                button.setStrokeColor(ContextCompat.getColorStateList(context, R.color.black));
                button.setTextColor(Color.WHITE);
                button.setEnabled(false);
                break;
        }
    }

    @Override
    public int getItemCount() {
        return asientos != null ? asientos.size() : 0;
    }

    static class AsientoViewHolder extends RecyclerView.ViewHolder {
        MaterialButton btnSeat;

        public AsientoViewHolder(@NonNull View itemView) {
            super(itemView);
            btnSeat = itemView.findViewById(R.id.btn_seat);
        }
    }
}