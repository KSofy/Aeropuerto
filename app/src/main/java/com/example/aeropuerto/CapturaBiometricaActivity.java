package com.example.aeropuerto;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class CapturaBiometricaActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_captura_biometrica);

        Button btnCapturarHuella = findViewById(R.id.btnCapturarHuella);
        Button btnCapturarIris = findViewById(R.id.btnCapturarIris);
        Button btnProcesar = findViewById(R.id.btnProcesar);
        TextView tvHuellaStatus = findViewById(R.id.tvHuellaStatus);
        TextView tvIrisStatus = findViewById(R.id.tvIrisStatus);
        TextView tvTiempo = findViewById(R.id.tvTiempo);

        btnProcesar.setEnabled(false);

        String nombre = getIntent().getStringExtra("nombre");
        String nacionalidad = getIntent().getStringExtra("nacionalidad");

        final String[] huellaData = {null};
        final String[] irisData = {null};

        btnCapturarHuella.setOnClickListener(v -> {
            huellaData[0] = generarDummy("HUELLA");
            tvHuellaStatus.setText("Huella capturada");
            if (huellaData[0] != null && irisData[0] != null) {
                btnProcesar.setEnabled(true);
            }
        });

        btnCapturarIris.setOnClickListener(v -> {
            irisData[0] = generarDummy("IRIS");
            tvIrisStatus.setText("Iris capturado");
            if (huellaData[0] != null && irisData[0] != null) {
                btnProcesar.setEnabled(true);
            }
        });

        btnProcesar.setOnClickListener(v -> {
            long inicio = System.currentTimeMillis();
            // Simulación de procesamiento
            try { Thread.sleep(500 + new Random().nextInt(500)); } catch (Exception ignored) {}
            long fin = System.currentTimeMillis();
            double tiempoProceso = (fin - inicio) / 1000.0;
            tvTiempo.setText("Tiempo de procesamiento: " + tiempoProceso + " s");
            // Simular resultado
            String resultado = new Random().nextBoolean() ? "Éxito" : "Fallo";
            Intent intent = new Intent(CapturaBiometricaActivity.this, ResultadoActivity.class);
            intent.putExtra("nombre", nombre);
            intent.putExtra("nacionalidad", nacionalidad);
            intent.putExtra("huella_data", huellaData[0]);
            intent.putExtra("iris_data", irisData[0]);
            intent.putExtra("tiempo_proceso", tiempoProceso);
            intent.putExtra("resultado", resultado);
            intent.putExtra("fecha_registro", String.valueOf(System.currentTimeMillis()));
            startActivity(intent);
        });
    }

    private String generarDummy(String tipo) {
        // Genera una cadena aleatoria para simular datos biométricos
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder(tipo + "-");
        Random rnd = new Random();
        for (int i = 0; i < 12; i++) sb.append(chars.charAt(rnd.nextInt(chars.length())));
        return sb.toString();
    }
}
