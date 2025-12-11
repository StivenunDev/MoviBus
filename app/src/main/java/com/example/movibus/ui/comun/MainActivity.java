package com.example.movibus.ui.comun;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

import com.example.movibus.R;
import com.example.movibus.databinding.ActivityMainBinding;



public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Obtén el NavHostFragment y el NavController correctamente
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);



        if (navHostFragment == null) {
            Toast.makeText(this, "problemillas owo", Toast.LENGTH_SHORT).show();
        }
        NavController navController = navHostFragment.getNavController();


        // Configura la navegación con el BottomNavigationView
        NavigationUI.setupWithNavController(binding.navView, navController);
        navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
            if (destination.getId() == R.id.resultadoBusqueda) {
                // Ocultar la barra de navegación inferior (full screen)
                binding.navView.setVisibility(View.GONE);
            } else {
                // Mostrar la barra de navegación inferior en el resto de fragmentos
                binding.navView.setVisibility(View.VISIBLE);
            }
        });

    }



}
