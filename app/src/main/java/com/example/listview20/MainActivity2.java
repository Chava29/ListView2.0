package com.example.listview20;

import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    ImageView fotitos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        fotitos = findViewById(R.id.imagen);
        Bundle extas = getIntent().getExtras();
        long paso = extas.getLong("cual");
        fotitos.setImageResource(0);

        if (paso == 0) {
            fotitos.setImageResource(R.drawable.tito);
        } else if (paso == 1) {
            fotitos.setImageResource(R.drawable.images);
        }
    }
}