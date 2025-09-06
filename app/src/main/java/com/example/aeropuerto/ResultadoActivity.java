package com.example.aeropuerto;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultadoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultado);

        TextView tvTiempoResultado = findViewById(R.id.tvTiempoResultado);
        TextView tvResultado = findViewById(R.id.tvResultado);
        TextView tvDetalles = findViewById(R.id.tvDetalles);
        TextView tvFeedback = findViewById(R.id.tvFeedback);
        Button btnGuardar = findViewById(R.id.btnGuardar);
        Button btnVolver = findViewById(R.id.btnVolver);

        Intent intent = getIntent();
        String nombre = intent.getStringExtra("nombre");
        String nacionalidad = intent.getStringExtra("nacionalidad");
        String huella = intent.getStringExtra("huella_data");
        String iris = intent.getStringExtra("iris_data");
        double tiempo = intent.getDoubleExtra("tiempo_proceso", 0);
        String resultado = intent.getStringExtra("resultado");
        String fecha = intent.getStringExtra("fecha_registro");

        tvTiempoResultado.setText("Tiempo: " + tiempo + " s");
        tvResultado.setText("Resultado: " + resultado);
        tvDetalles.setText("Nombre: " + nombre + "\nNacionalidad: " + nacionalidad + "\nHuella: " + huella + "\nIris: " + iris);

        btnGuardar.setOnClickListener(v -> {
            RegistroDBHelper dbHelper = new RegistroDBHelper(ResultadoActivity.this);
            long id = dbHelper.insertarRegistro(nombre, nacionalidad, huella, iris, tiempo, fecha, resultado);
            if (id > 0) {
                tvFeedback.setText("Registro guardado exitosamente.");
                tvFeedback.setVisibility(TextView.VISIBLE);
                btnGuardar.setEnabled(false);
            } else {
                tvFeedback.setText("Error al guardar el registro.");
                tvFeedback.setVisibility(TextView.VISIBLE);
            }
        });

        btnVolver.setOnClickListener(v -> {
            Intent i = new Intent(ResultadoActivity.this, MainActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
            finish();
        });
    }
}
