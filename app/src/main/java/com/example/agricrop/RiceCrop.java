package com.example.agricrop;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RiceCrop extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.ricecrop);

        // Apply padding for system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // ✅ Initialize your ImageView and set listener outside the insets listener
        ImageView rice = findViewById(R.id.rice);
        ImageView wheat = findViewById(R.id.wheat);
        ImageView maize = findViewById(R.id.maize);
        ImageView sugarcane = findViewById(R.id.sugarcane);
        ImageView groundnut = findViewById(R.id.groundnut);
        ImageView bajara = findViewById(R.id.bajara);
        ImageView tomato = findViewById(R.id.tomato);
        ImageView cotton = findViewById(R.id.cotton);

        rice.setOnClickListener(view -> {
            startActivity(new Intent(RiceCrop.this, ricein.class));
        });

        wheat.setOnClickListener(view -> {
            startActivity(new Intent(RiceCrop.this, wheatin.class));
        });

        maize.setOnClickListener(view -> {
            startActivity(new Intent(RiceCrop.this, maizein.class));
        });

        sugarcane.setOnClickListener(view -> {
            startActivity(new Intent(RiceCrop.this, sugarcanein.class));
        });

        groundnut.setOnClickListener(view -> {
            startActivity(new Intent(RiceCrop.this, groundnutin.class));
        });

        bajara.setOnClickListener(view -> {
            startActivity(new Intent(RiceCrop.this, bajarain.class));
        });

        tomato.setOnClickListener(view -> {
            startActivity(new Intent(RiceCrop.this, tomatoin.class));
        });

        cotton.setOnClickListener(view -> {
            startActivity(new Intent(RiceCrop.this, cottonin.class));
        });
    }
}
