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

public class wheatdisease extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_wheatdisease);

        // Apply system bar insets (padding for system bars)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Find the ImageView and set click listener
        ImageView dwheat1 = findViewById(R.id.dwheat1);
        dwheat1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = "https://www.bighaat.com/collections/chemical-management-of-yellow-rust?srsltid=AfmBOop9dSgzXsI0vGGYMXFQz5kLO-3voujrrYv8fge-OfLZaopUaFVl";  // Replace with your actual URL
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });

        ImageView dwheat2 = findViewById(R.id.dwheat2);
        dwheat2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = "https://www.bighaat.com/collections/chemical-management-of-wheat-smut?srsltid=AfmBOorm_of_H5jYYcbZHsu3065z0WDJLkyR0VvtPvWWh8p9wi8eJJ2X";  // Replace with your actual URL
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });

        ImageView dwheat3 = findViewById(R.id.dwheat3);
        dwheat3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = "https://www.bighaat.com/collections/chemical-management-of-karnal-bunt?srsltid=AfmBOopaMMQnO1tQgcb7Mh_E7Xu5bUEEIfpLf10aadD8GNzzxRdWgfEI";  // Replace with your actual URL
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });
    }
}
