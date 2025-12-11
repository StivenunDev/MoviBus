package com.example.movibus.ui.inicio;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.movibus.R;
import com.example.movibus.data.model.Terminal;
import com.example.movibus.databinding.FragmentInicioBinding;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

// Imports nuevos necesarios
import androidx.lifecycle.ViewModelProvider;
import com.example.movibus.ui.inicio.viewmodel.inicioViewmodel;

public class inicio extends Fragment {

    private FragmentInicioBinding binding;
    private inicioViewmodel viewModel; // Instancia del ViewModel

    //variables del slider
    private imageAdapter adaptadorSlider;
    private Handler controladorSlider = new Handler(Looper.getMainLooper());
    private Runnable sliderRunnable;
    private final int RETARDO_SLIDER = 3500;


    // --- Variables para guardar el estado de la búsqueda ---
    private List<Terminal> terminalesList = new ArrayList<>();
    private Terminal selectedOrigin = null;
    private Terminal selectedDestination = null;
    private Calendar calendarIda = Calendar.getInstance();
    private Calendar calendarRegreso = Calendar.getInstance();
    private boolean isRegresoActivo = false;


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Inicializar el ViewModel usando ViewModelProvider
        viewModel = new ViewModelProvider(this).get(inicioViewmodel.class);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Infla el layout usando ViewBinding
        binding = FragmentInicioBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        configurarImageSlider();
        setupListeners();
        setupObservers();
        actualizarFechaUI(); // Actualiza la UI de fechas al inicio
        viewModel.cargarTerminales();
    }

    // NUEVO MÉTODO para observar LiveData del ViewModel
    private void setupObservers() {
        viewModel.getTerminales().observe(getViewLifecycleOwner(), terminales -> {
// 🔑 CORRECCIÓN CLAVE 2A: Guardar la lista de terminales en la variable de instancia
            if (terminales != null) {
                this.terminalesList = terminales;
            }
        });

        viewModel.getError().observe(getViewLifecycleOwner(), error -> {
            if (error != null && !error.isEmpty()) {
                Toast.makeText(getContext(), "Error al cargar terminales: " + error, Toast.LENGTH_LONG).show();
            }
        });
    }


    // para el dialogo de login
    private void setupListeners() {
        // Listener para el texto "Iniciar sesión"
        binding.loginText.setOnClickListener(v -> mostrarDialogoLogin());
        binding.createAccountText.setOnClickListener(v -> mostrarDialogoLogin());
        // Listeners para Origen y Destino
        binding.originValue.setOnClickListener(v -> mostrarSheetUbicacion(true));
        binding.destinationValue.setOnClickListener(v -> mostrarSheetUbicacion(false));

        // Listeners para Fechas
        binding.idaLayout.setOnClickListener(v -> mostraraPickerFechas(true));
        binding.regresoLayout.setOnClickListener(v -> mostraraPickerFechas(false));

        // Listener para el botón de búsqueda
        binding.searchButton.setOnClickListener(this::realizarBusqueda);
    }





    // NUEVO MÉTODO para abrir la web
    private void abrirpaginaRegistroWeb() {
        // Reemplaza esta URL con la URL real de tu página de registro
        String url = "https://www.tu-pagina-web.com/registro";

        Intent intencion = new Intent(Intent.ACTION_VIEW);
        intencion.setData(Uri.parse(url));
        startActivity(intencion);
    }


    private void mostrarDialogoLogin() {
        final Dialog dialogo = new Dialog(getContext());
        dialogo.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialogo.setContentView(R.layout.dialogo_login);

        // --- SOLUCIÓN AL PROBLEMA VISUAL ---
        // Aplicamos el fondo que creamos y ajustamos el tamaño.
        if (dialogo.getWindow() != null) {
            dialogo.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            dialogo.getWindow().setBackgroundDrawableResource(R.drawable.dialogo_background); // ¡LA LÍNEA CLAVE!
        }


        // Referencias a los componentes dentro del diálogo
        MaterialButton botonLogin = dialogo.findViewById(R.id.btn_login);
        TextView createAccountTextInDialog = dialogo.findViewById(R.id.lbl_crear_cuenta);


        botonLogin.setOnClickListener(v -> {
            // Lógica para el inicio de sesión
            dialogo.dismiss();
            Toast.makeText(getContext(), "Iniciando sesión...", Toast.LENGTH_SHORT).show();
        });

        // Este es el texto DENTRO del diálogo, que sí redirige a la web.
        createAccountTextInDialog.setOnClickListener(v -> {
            dialogo.dismiss();
            abrirpaginaRegistroWeb();
        });

        dialogo.show();

    }


    private void configurarImageSlider() {
        // Reemplazamos la lista de drawables por una lista de URLs (String)
        List<String> sliderImageUrls = new ArrayList<>();
        // Estas son URLs de ejemplo. Aquí pondrías las que te lleguen del backend.
        sliderImageUrls.add("https://images.adsttc.com/media/images/5b0e/aee0/f197/ccc1/fc00/0106/newsletter/VISTA_3.jpg?1527688919");
        sliderImageUrls.add("https://transportesmg.com.pe/wp-content/uploads/2022/04/WhatsApp-Image-2022-03-29-at-10.00.58-AM-2.jpeg");
        sliderImageUrls.add("https://gestion.pe/resizer/f_dnALX7Yzwzeg-DrwRCrzSZPfY=/726x450/smart/filters:format(jpeg):quality(75)/arc-anglerfish-arc2-prod-elcomercio.s3.amazonaws.com/public/XOLM3VQR65FJZOX22XOB57V5VY.jpg");

        // El resto del código funciona exactamente igual
        adaptadorSlider = new imageAdapter(sliderImageUrls);
        binding.imageSlider.setAdapter(adaptadorSlider);

        configurarSliderDots(sliderImageUrls.size());

        binding.imageSlider.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                actualizarSliderDots(position);
                controladorSlider.removeCallbacks(sliderRunnable);
                controladorSlider.postDelayed(sliderRunnable, RETARDO_SLIDER);
            }
        });

        iniciarAutoSlider(sliderImageUrls.size());
    }


// para el adaptador del slider

    private void configurarSliderDots(int count) { // los dots son puntos que se usa para hacer referencia a una imagen
        binding.sliderDots.removeAllViews();
        ImageView[] dots = new ImageView[count];
        for (int i = 0; i < count; i++) {
            dots[i] = new ImageView(getContext());
            dots[i].setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.punto_inactivo_slider));
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(8, 0, 8, 0);
            binding.sliderDots.addView(dots[i], params);
        }
        // Marcar el primer punto como activo
        if (dots.length > 0) {
            dots[0].setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.punto_activo_slider));
        }
    }

    private void actualizarSliderDots(int currentPosition) {
        int cantidadDotsCreados = binding.sliderDots.getChildCount();

        for (int i = 0; i < cantidadDotsCreados; i++) {
            ImageView dot = (ImageView) binding.sliderDots.getChildAt(i);
            if (i == currentPosition) {
                dot.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.punto_activo_slider));
            } else {
                dot.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.punto_inactivo_slider));
            }
        }
    }

    private void iniciarAutoSlider(final int count) {
        sliderRunnable = () -> {
            int ItemActual = binding.imageSlider.getCurrentItem();
            int ItemSiguiente = (ItemActual + 1) % count;
            binding.imageSlider.setCurrentItem(ItemSiguiente, true);
        };
        controladorSlider.postDelayed(sliderRunnable, RETARDO_SLIDER);
    }

    @Override
    public void onPause() {
        super.onPause();
        // Detiene el slider cuando el fragmento no está visible para ahorrar recursos
        controladorSlider.removeCallbacks(sliderRunnable);
    }

    @Override
    public void onResume() {
        super.onResume();
        // Reanuda el slider cuando el fragmento vuelve a ser visible
        if (adaptadorSlider != null) {
            controladorSlider.postDelayed(sliderRunnable, RETARDO_SLIDER);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Limpia la referencia al binding para evitar fugas de memoria
        binding = null;
    }
    private void mostrarSheetUbicacion(boolean isOrigin) {

        List<Terminal> fullList = viewModel.getTerminales().getValue();
        if (fullList == null || fullList.isEmpty()) {
            Toast.makeText(getContext(), "Cargando ubicaciones. Intenta de nuevo en un momento.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Determinar qué terminal NO se debe mostrar
        Terminal otherTerminal = isOrigin ? selectedDestination : selectedOrigin;

        // 🔑 Filtrar la lista
        List<Terminal> filteredList = new ArrayList<>();
        for (Terminal terminal : fullList) {
            if (otherTerminal == null || terminal.getId_terminal() != otherTerminal.getId_terminal()) {
                filteredList.add(terminal);
            }
        }

        if (filteredList.isEmpty()) {
            Toast.makeText(getContext(), "No hay otras ubicaciones disponibles.", Toast.LENGTH_SHORT).show();
            return;
        }

        BottomSheetDialog bottomSheet = new BottomSheetDialog(getContext());
        View sheetView = LayoutInflater.from(getContext()).inflate(R.layout.bottomsheet_select_ubicacion, null);

        TextView title = sheetView.findViewById(R.id.lbl_bottomsheet_title);
        RecyclerView recyclerView = sheetView.findViewById(R.id.recycler_view_ubicacion);

        title.setText(isOrigin ? "Selecciona Origen" : "Selecciona Destino");

        ubicacionAdapter adapter = new ubicacionAdapter(filteredList, terminal -> { // Usamos filteredList
            if (isOrigin) {
                selectedOrigin = terminal;
                binding.originValue.setText(terminal.getNombre());
            } else {
                selectedDestination = terminal;
                binding.destinationValue.setText(terminal.getNombre());
            }
            bottomSheet.dismiss();
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        bottomSheet.setContentView(sheetView);
        bottomSheet.show();
    }

    private void mostraraPickerFechas(boolean isIda) {
        Calendar calendarioMostrar = isIda ? calendarIda : calendarRegreso;

        DatePickerDialog.OnDateSetListener dateSetListener = (view, year, month, dayOfMonth) -> {
            if (isIda) {
                calendarIda.set(year, month, dayOfMonth);
                // La flag 'isRegresoActivo' NO se modifica aquí. Solo se hace si el usuario selecciona el regreso.

                // Si la fecha de regreso es anterior a la de ida (o si era el día actual y el día actual se movió)
                if (calendarRegreso.before(calendarIda)) {
                    // Mover la fecha de regreso al día de ida si es anterior.
                    calendarRegreso.setTime(calendarIda.getTime());
                }
            } else {
                calendarRegreso.set(year, month, dayOfMonth);
                isRegresoActivo = true; // 🔑 El usuario ha seleccionado una fecha de regreso, activamos la flag.
            }
            actualizarFechaUI();
        };

        DatePickerDialog datePickerDialog = new DatePickerDialog(getContext(), dateSetListener,
                calendarioMostrar.get(Calendar.YEAR),
                calendarioMostrar.get(Calendar.MONTH),
                calendarioMostrar.get(Calendar.DAY_OF_MONTH));

        // La fecha mínima para 'Ida' es hoy. Para 'Regreso' es la fecha de 'Ida'.
        datePickerDialog.getDatePicker().setMinDate(isIda ? System.currentTimeMillis() : calendarIda.getTimeInMillis());
        datePickerDialog.show();
    }

    private void actualizarFechaUI() {

        SimpleDateFormat sdf = new SimpleDateFormat("EEE, d MMM", Locale.getDefault()); // sdf, acronimo de SimpleDateFormat (formato de fecha simple)

        // Actualizar UI de fecha de ida
        binding.idaDate.setText(sdf.format(calendarIda.getTime()));

        // Actualizar UI de fecha de regreso
        if (isRegresoActivo) {
            binding.regresoDate.setText(sdf.format(calendarRegreso.getTime()));
            binding.regresoDate.setTextColor(ContextCompat.getColor(getContext(), android.R.color.black)); // Aseguramos que el valor es negro
            binding.regresoText.setTextColor(ContextCompat.getColor(getContext(), android.R.color.black)); // Aseguramos que el label es negro
        } else {
            binding.regresoDate.setText("Opcional");
            binding.regresoDate.setTextColor(ContextCompat.getColor(getContext(), R.color.purple)); // Mantenemos color opcional
            binding.regresoText.setTextColor(ContextCompat.getColor(getContext(), android.R.color.black)); // Mantenemos el label visible
        }
    }

    private void realizarBusqueda(View view) { // El argumento 'view' es la clave
        if (selectedOrigin == null || selectedDestination == null) {
            Toast.makeText(getContext(), "Por favor, seleccione un origen y destino.", Toast.LENGTH_SHORT).show();
            return;
        }
        // Validación Adicional: Origen y destino no pueden ser iguales
        if (selectedOrigin.getId_terminal() == selectedDestination.getId_terminal()) {
            Toast.makeText(getContext(), "El origen y el destino no pueden ser el mismo.", Toast.LENGTH_SHORT).show();
            return;
        }
        // Crear un Bundle para pasar los argumentos de la búsqueda
        Bundle bundle = new Bundle();
        bundle.putInt("origenId", selectedOrigin.getId_terminal());
        bundle.putString("origenNombre", selectedOrigin.getNombre());
        bundle.putInt("destinoId", selectedDestination.getId_terminal());
        bundle.putString("destinoNombre", selectedDestination.getNombre());
        bundle.putLong("fechaIda", calendarIda.getTimeInMillis()); // Pasar fecha como Long

        if (isRegresoActivo) {
            bundle.putLong("fechaRegreso", calendarRegreso.getTimeInMillis());
        }


        // Usamos Navigation.findNavController(view) para obtener el controlador
        // a partir de la vista del botón, que está en el Fragmento.
        NavController navController = Navigation.findNavController(view);

        // Navegamos al siguiente fragmento, pasando el bundle con los datos.
        navController.navigate(R.id.action_inicio_to_searchResults, bundle);
    }

}