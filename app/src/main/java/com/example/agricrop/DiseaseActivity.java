package com.example.agricrop;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DiseaseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_disease);

        // Handle system bar insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize ImageViews
        ImageView drice = findViewById(R.id.drice);
        ImageView dwheat = findViewById(R.id.dwheat);
        ImageView dmaize = findViewById(R.id.dmaize);
        ImageView dsugarcane = findViewById(R.id.dsugarcane);
        ImageView dgroundnut = findViewById(R.id.dgroundnut);
        ImageView dbajara = findViewById(R.id.dbajara);
        ImageView dtomato = findViewById(R.id.dtomato);
        ImageView dcotton = findViewById(R.id.dcotton);

        // Set click listeners
        drice.setOnClickListener(view -> startActivity(new Intent(DiseaseActivity.this, ricedisease.class)));
        dwheat.setOnClickListener(view -> startActivity(new Intent(DiseaseActivity.this, wheatdisease.class)));
        dmaize.setOnClickListener(view -> startActivity(new Intent(DiseaseActivity.this, maizedisease.class)));
        dsugarcane.setOnClickListener(view -> startActivity(new Intent(DiseaseActivity.this, sugarcanedisease.class)));
        dgroundnut.setOnClickListener(view -> startActivity(new Intent(DiseaseActivity.this, groundnutdisease.class)));
        dbajara.setOnClickListener(view -> startActivity(new Intent(DiseaseActivity.this, bajaradisease.class)));
        dtomato.setOnClickListener(view -> startActivity(new Intent(DiseaseActivity.this, tomatodisease.class)));
        dcotton.setOnClickListener(view -> startActivity(new Intent(DiseaseActivity.this, cottondisease.class)));
    }
}
