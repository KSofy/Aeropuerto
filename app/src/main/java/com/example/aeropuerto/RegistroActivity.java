package com.example.aeropuerto;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RegistroActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        EditText etNombre = findViewById(R.id.etNombre);
        EditText etNacionalidad = findViewById(R.id.etNacionalidad);
        TextView tvError = findViewById(R.id.tvError);
        Button btnContinuar = findViewById(R.id.btnContinuar);

        btnContinuar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            String nacionalidad = etNacionalidad.getText().toString().trim();
            if (nombre.isEmpty() || nacionalidad.isEmpty()) {
                tvError.setText("Todos los campos son obligatorios.");
                tvError.setVisibility(TextView.VISIBLE);
            } else {
                tvError.setVisibility(TextView.GONE);
                Intent intent = new Intent(RegistroActivity.this, CapturaBiometricaActivity.class);
                intent.putExtra("nombre", nombre);
                intent.putExtra("nacionalidad", nacionalidad);
                startActivity(intent);
            }
        });
    }
}
