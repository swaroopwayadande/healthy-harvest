package com.example.agricrop;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class maizedisease extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_maizedisease);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 🔗 Make ImageView clickable to open website
        ImageView dmaize1 = findViewById(R.id.dmaize1);
        dmaize1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = "https://www.bighaat.com/collections/diseases-downymildew-chemical?srsltid=AfmBOorLgmgJkRsCerP1jXI0H0KlRtbcrHKR6bLCg1ChlcuuSVjxjAsz";  // Replace with your actual URL
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });

        ImageView dmaize2 = findViewById(R.id.dmaize2);
        dmaize2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = "https://www.bighaat.com/products/indofil-avtar-fungicide?srsltid=AfmBOooDpCOgQTWOaEST0Szl9Jh0y1i0fBeHvl4AGr4W6waoAYv07cdt ";  // Replace with your actual URL
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });

        ImageView dmaize3 = findViewById(R.id.dmaize3);
        dmaize3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = "https://www.bighaat.com/collections/chemical-management-of-charcolrot?srsltid=AfmBOootJ6qDYmlqMzW_QbuIxBcFNY2Bm9yQNsVOdCMCgZ7QM41MOwBp ";  // Replace with your actual URL
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });
    }
}