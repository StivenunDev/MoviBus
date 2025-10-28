package com.example.movibus.ui.inicio;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.movibus.R;

import java.util.List;

public class imageAdapter extends RecyclerView.Adapter<imageAdapter.SliderViewHolder>{
    private final List<String> imageUrlList;



    public imageAdapter(List<String> imageUrlList) {
        this.imageUrlList = imageUrlList;
    }

    @NonNull
    @Override
    public SliderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_slider, parent, false);
        return new SliderViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull SliderViewHolder holder, int posicion) {
        String imageUrl = imageUrlList.get(posicion);


        // Aquí es donde usamos Glide para cargar la imagen desde la URL
        Glide.with(holder.itemView.getContext()) // Obtenemos el contexto
                .load(imageUrl) // La URL de la imagen
                .placeholder(R.drawable.ic_slider_placeholder) // (Opcional) Una imagen a mostrar mientras carga
                .error(R.drawable.ic_slider_error) // (Opcional) Una imagen si ocurre un error
                .into(holder.imageView); // El ImageView donde se mostrará
    }

    @Override
    public int getItemCount() {
        return imageUrlList.size();
    }

    public static class SliderViewHolder extends RecyclerView.ViewHolder {

        ImageView imageView;

        public SliderViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.slider_image);
        }


    }


}
