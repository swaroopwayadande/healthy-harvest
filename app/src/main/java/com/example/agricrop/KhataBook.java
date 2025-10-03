package com.example.agricrop;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class KhataBook extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_khata_book);

        // Initialize views
        Button backButton = findViewById(R.id.backButton);
        ListView transactionsListView = findViewById(R.id.transactionsListView);
        Button addButton = findViewById(R.id.addButton);

        // Sample data
        String[] transactions = {
                "Rajesh - Credit ₹2,500 - 15 Jun",
                "Mohan - Debit ₹1,200 - 14 Jun",
                "Suresh - Credit ₹3,000 - 12 Jun"
        };

        // Set up list adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                transactions
        );
        transactionsListView.setAdapter(adapter);

        // Button click listeners
        backButton.setOnClickListener(v -> finish());
        addButton.setOnClickListener(v -> {
            // Handle add transaction
        });
    }
}