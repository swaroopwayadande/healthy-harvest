package com.example.agricrop;

import static androidx.core.content.ContextCompat.startActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HomePage extends AppCompatActivity {

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home_page);



        // Initialize all card views
        CardView climateCard = findViewById(R.id.climateCard);
        CardView cropCard = findViewById(R.id.cropCard);

        CardView diseaseCard = findViewById(R.id.diseaseCard);
        CardView schemesCard = findViewById(R.id.schemesCard);

        CardView contactCard = findViewById(R.id.contactCard);
        CardView marketCard = findViewById(R.id.marketCard);


        // Set click listeners for each card
        climateCard.setOnClickListener(v -> {
            startActivity(new Intent(HomePage.this, WeatherActivity.class));
        });

        cropCard.setOnClickListener(v -> {
            startActivity(new Intent(HomePage.this, RiceCrop.class));
        });



        diseaseCard.setOnClickListener(v -> {
            startActivity(new Intent(HomePage.this, DiseaseActivity.class));
        });

        schemesCard.setOnClickListener(v -> {
            startActivity(new Intent(HomePage.this, SchemesActivity.class));
        });



        contactCard.setOnClickListener(v -> {
            startActivity(new Intent(HomePage.this, ContactActivity.class));
        });



        marketCard.setOnClickListener(v -> {
            startActivity(new Intent(HomePage.this, MarketActivity.class));
        });
    }
}