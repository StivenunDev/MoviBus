package com.example.movibus.ui.infoPasajeros;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.movibus.R;
import com.example.movibus.data.model.Asiento;
import com.example.movibus.data.model.Persona;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class PasajeroFormAdapter extends RecyclerView.Adapter<PasajeroFormAdapter.ViewHolder> {

    // Mantenemos la lista de datos del pasajero (vacía al inicio)
    private final List<Persona> pasajeros;
    private final Asiento[] asientos;

    public PasajeroFormAdapter(Asiento[] asientos) {
        this.asientos = asientos;
        this.pasajeros = new ArrayList<>();
        // Inicializar la lista de pasajeros con objetos vacíos (uno por asiento)
        for (int i = 0; i < asientos.length; i++) {
            this.pasajeros.add(new Persona(null, null, null, null, null));
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pasajero_form, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Objeto Asiento para el título
        Asiento asiento = asientos[position];
        // Objeto Persona para almacenar/recuperar datos
        Persona persona = pasajeros.get(position);

        // 1. Configurar el título dinámico
        holder.title.setText(String.format("Pasajero %d - Asiento %s", position + 1, asiento.getNumero_asiento()));

        // 2. Cargar datos existentes (si los hay)
        // 🔑 2. Cargar datos existentes (si los hay)
        // Nombre y apellidos
        holder.inputNombres.setText(persona.getNombre() != null ? persona.getNombre() : "");
        holder.inputApellidos.setText(persona.getApellido() != null ? persona.getApellido() : "");
        // Número de documento
        holder.inputNumDocumento.setText(persona.getNumero_documento() != null ? persona.getNumero_documento() : "");
        // Fecha de nacimiento (si la guardas como String; si usas Date, adapta)
        holder.inputFechaNacimiento.setText(persona.getFecha_nacimiento() != null ? persona.getTipo_documento() : "");
        // Tipo de documento
        holder.inputTipoDocumento.setText(persona.getTipo_documento() != null ? persona.getTipo_documento() : "");

        // ... (cargar otros campos)

        //   3. Implementar TextWatchers para guardar los datos de forma reactiva (omito el código detallado por brevedad, pero es esencial)
        // Nombre
        holder.inputNombres.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                String text = holder.inputNombres.getText() != null ? holder.inputNombres.getText().toString().trim() : "";
                persona.setNombre(text.isEmpty() ? null : text);
            }
        });

        // Apellidos
        holder.inputApellidos.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                String text = holder.inputApellidos.getText() != null ? holder.inputApellidos.getText().toString().trim() : "";
                persona.setApellido(text.isEmpty() ? null : text);
            }
        });

        // Número de documento
        holder.inputNumDocumento.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                String text = holder.inputNumDocumento.getText() != null ? holder.inputNumDocumento.getText().toString().trim() : "";
                persona.setNumero_documento(text.isEmpty() ? null : text);
            }
        });

        // Fecha de nacimiento
        holder.inputFechaNacimiento.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                String text = holder.inputFechaNacimiento.getText() != null ? holder.inputFechaNacimiento.getText().toString().trim() : "";
                persona.setFecha_nacimiento(text.isEmpty() ? null : text);
            }
        });

        // Tipo de documento
        holder.inputTipoDocumento.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                String text = holder.inputTipoDocumento.getText() != null ? holder.inputTipoDocumento.getText().toString().trim() : "";
                persona.setTipo_documento(text.isEmpty() ? null : text);
            }
        });

        // Extra: si quieres actualizar inmediatamente en cada tecla, cambia a TextWatcher.
        // Actualmente usamos OnFocusChangeListener para evitar problemas de listeners duplicados en RecyclerView.
    }

    @Override
    public int getItemCount() {
        return asientos.length;
    }

    // Método público para obtener la lista final de pasajeros (llamado antes de navegar a Pago)
    public List<Persona> getPasajerosData() {
        // Nota: Se recomienda validar esta lista antes de devolverla
        return pasajeros;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        TextInputEditText inputNombres, inputApellidos, inputNumDocumento, inputFechaNacimiento, inputTipoDocumento;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.lbl_pasajero_title);
            inputNombres = itemView.findViewById(R.id.input_nombres);
            inputApellidos = itemView.findViewById(R.id.input_apellidos);
            inputNumDocumento = itemView.findViewById(R.id.input_numero_documento);
            inputFechaNacimiento = itemView.findViewById(R.id.input_fecha_nacimiento);
            inputTipoDocumento = itemView.findViewById(R.id.input_tipo_documento);
        }
    }
}