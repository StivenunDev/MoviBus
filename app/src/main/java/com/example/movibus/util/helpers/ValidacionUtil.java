package com.example.movibus.util.helpers;

import com.example.movibus.data.model.Persona;
import com.google.android.material.textfield.TextInputEditText;

import java.time.format.DateTimeFormatter;

public class ValidacionUtil {
private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static boolean validarFechaNacimiento(
            TextInputEditText input,
            Persona persona) {

        if (persona.getFecha_nacimiento() == null) {
            input.setError("Selecciona una fecha");
            return false;
        } else {
            input.setError(null);
            return true;
        }
    }

    // Puedes agregar más validaciones
    public static boolean validarNombre(TextInputEditText input, Persona persona) {
        String nombre = input.getText().toString().trim();
        if (nombre.isEmpty()) {
            input.setError("Escribe un nombre");
            return false;
        } else {
            persona.setNombre(nombre);
            input.setError(null);
            return true;
        }
    }
}
