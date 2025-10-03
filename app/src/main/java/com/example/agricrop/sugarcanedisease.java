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

public class sugarcanedisease extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sugarcanedisease);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ImageView dsugarcane1 = findViewById(R.id.dsugarcane1);
        dsugarcane1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = "https://www.bighaat.com/products/amistar-top-fungicide?srsltid=AfmBOop8r18WYNe7V_feUOjvrTcOg4KBA2o0qxc-bFIngvj-Z67K0XXR ";  // Replace with your actual URL
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });

        ImageView dsugarcane2 = findViewById(R.id.dsugarcane2);
        dsugarcane2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = "https://www.bighaat.com/products/dr-soil-new-sugarcane-special-plant-food?srsltid=AfmBOorbpQPLhdMuvNZMObLReB8wYYSXqW7xGrih3IVnCMFWd2K3_-Nv ";  // Replace with your actual URL
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });

        ImageView dsugarcane3 = findViewById(R.id.dsugarcane3);
        dsugarcane3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = "https://www.bighaat.com/collections/biological-managemnet-of-ratoon-stunting?srsltid=AfmBOoqKyTUhK1_Nq1IDlFQ4_J9vSIeGRzhgxdvuFfxOCLB9NXLAFIsw ";  // Replace with your actual URL
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });
    }
}