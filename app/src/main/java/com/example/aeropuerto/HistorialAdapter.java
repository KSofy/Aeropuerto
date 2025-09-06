package com.example.aeropuerto;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HistorialAdapter extends RecyclerView.Adapter<HistorialAdapter.ViewHolder> {
    private List<RegistroBiometrico> registros;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(RegistroBiometrico registro);
    }

    public HistorialAdapter(List<RegistroBiometrico> registros, OnItemClickListener listener) {
        this.registros = registros;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_2, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RegistroBiometrico registro = registros.get(position);
        holder.tvNombre.setText(registro.nombre + " (" + registro.nacionalidad + ")");
        holder.tvDetalle.setText("Tiempo: " + registro.tiempo + " s | Resultado: " + registro.resultado);
        holder.itemView.setOnClickListener(v -> listener.onItemClick(registro));
    }

    @Override
    public int getItemCount() {
        return registros.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvDetalle;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(android.R.id.text1);
            tvDetalle = itemView.findViewById(android.R.id.text2);
        }
    }
}

