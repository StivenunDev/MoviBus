package com.example.movibus.ui.inicio;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.movibus.R;
import com.example.movibus.data.model.Terminal; // Asegúrate de tener este import
import java.util.List;

public class ubicacionAdapter extends RecyclerView.Adapter<ubicacionAdapter.LocationViewHolder> {

    private final List<Terminal> terminalList;
    private final OnLocationClickListener listener;

    // Interface para manejar los clics
    public interface OnLocationClickListener {
        void onLocationClick(Terminal terminal);
    }

    public ubicacionAdapter(List<Terminal> terminalList, OnLocationClickListener listener) {
        this.terminalList = terminalList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public LocationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_opcion_ubicacion, parent, false);
        return new LocationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LocationViewHolder holder, int position) {
        Terminal terminal = terminalList.get(position);
        holder.nombreUbicacion.setText(terminal.getNombre());
        holder.itemView.setOnClickListener(v -> listener.onLocationClick(terminal));
    }

    @Override
    public int getItemCount() {
        return terminalList.size();
    }

    static class LocationViewHolder extends RecyclerView.ViewHolder {
        TextView nombreUbicacion;
        public LocationViewHolder(@NonNull View itemView) {
            super(itemView);
            nombreUbicacion = itemView.findViewById(R.id.lbl_nombre_ubicacion);
        }
    }
}