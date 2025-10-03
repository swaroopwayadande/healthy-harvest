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

public class ricedisease extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ricedisease);

        // Apply system bar insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 🔗 Make ImageView clickable to open website
        ImageView drice1 = findViewById(R.id.drice1);
        drice1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = "https://katyayanikrishidirect.com/collections/control-blast-in-paddy-with-top-bio-fungicides?srsltid=AfmBOor5NXJ-2w6bdpOGmzFV7SFSMZwOlmYbYS-gH1LlyZLv_uOUrriZ";  // Replace with your actual URL
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });

        ImageView drice2 = findViewById(R.id.drice2);
        drice2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = "https://www.bighaat.com/collections/chemical-management-of-in-sheath-blight-paddy?srsltid=AfmBOorSnWsfTmURiKbEFG6koLO_85dJ6GDq-ZyKhJ_IoscA7G8xOOpv";  // Replace with your actual URL
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });

        ImageView drice3 = findViewById(R.id.drice3);
        drice3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = "https://www.bighaat.com/collections/chemical-management-of-rice-tungro-virus?srsltid=AfmBOop2Dvtwb7VghdHorpBjz3knliPtZIiB9wxNkLwvTyVAGKfsInpN";  // Replace with your actual URL
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });
    }
}
