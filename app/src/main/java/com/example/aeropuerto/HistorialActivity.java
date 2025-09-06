package com.example.aeropuerto;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class HistorialActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historial);

        RecyclerView rvHistorial = findViewById(R.id.rvHistorial);
        TextView tvFeedbackHistorial = findViewById(R.id.tvFeedbackHistorial);
        Button btnVolverMenu = findViewById(R.id.btnVolverMenu);

        RegistroDBHelper dbHelper = new RegistroDBHelper(this);
        ArrayList<RegistroBiometrico> registros = dbHelper.obtenerTodosRegistros();

        if (registros.isEmpty()) {
            tvFeedbackHistorial.setText("No hay registros biométricos guardados.");
            tvFeedbackHistorial.setVisibility(TextView.VISIBLE);
        } else {
            tvFeedbackHistorial.setVisibility(TextView.GONE);
        }

        rvHistorial.setLayoutManager(new LinearLayoutManager(this));
        HistorialAdapter adapter = new HistorialAdapter(registros, registro -> {
            // Mostrar detalles en un diálogo simple
            android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
            builder.setTitle("Detalle del Registro");
            builder.setMessage(
                "Nombre: " + registro.nombre +
                "\nNacionalidad: " + registro.nacionalidad +
                "\nHuella: " + registro.huella +
                "\nIris: " + registro.iris +
                "\nTiempo: " + registro.tiempo + " s" +
                "\nFecha: " + registro.fecha +
                "\nResultado: " + registro.resultado
            );
            builder.setPositiveButton("Cerrar", null);
            builder.show();
        });
        rvHistorial.setAdapter(adapter);

        btnVolverMenu.setOnClickListener(v -> {
            Intent intent = new Intent(HistorialActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}
