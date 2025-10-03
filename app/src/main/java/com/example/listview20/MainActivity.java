package com.example.listview20;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemClickListener {
    ListView listita;
    ArrayList <String> retornadito = new ArrayList<>();
    Basurita mesesitos;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        mesesitos = new Basurita();
        retornadito = mesesitos.regreso();
        listita = findViewById(R.id.lista);
        listita.setOnItemClickListener(this);
        ArrayAdapter <String> adaptadito = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item , retornadito);
        listita.setAdapter(adaptadito);
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Intent intent = new Intent(this, MainActivity2.class);
        long paso = parent.getItemIdAtPosition(position);
        intent.putExtra("cual", parent.getItemIdAtPosition(position));
        startActivity(intent);
    }
}