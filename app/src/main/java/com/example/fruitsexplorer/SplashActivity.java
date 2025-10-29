package com.example.fruitsexplorer;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    // Duración del splash en milisegundos
    private static final int SPLASH_DURATION = 2500; // 2.5 segundos

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Oculta la barra de acción si existe
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Iniciar el temporizador
        new Handler(Looper.getMainLooper()).postDelayed(() -> {

            // Cuando termine el tiempo, inicia la siguiente actividad
            // (Cambia LoginActivity.class por la actividad que deba seguir)
            Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
            startActivity(intent);

            // Cierra esta actividad para que el usuario no pueda volver
            finish();

        }, SPLASH_DURATION);
    }
}