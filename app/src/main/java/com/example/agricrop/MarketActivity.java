package com.example.agricrop;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MarketActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_market);

        // Set up toolbar
//        findViewById(R.id.toolbar).setNavigationOnClickListener(v -> finish());

        // Initialize RecyclerView
        RecyclerView cropRecyclerView = findViewById(R.id.cropRecyclerView);
        cropRecyclerView.setAdapter(new CropAdapter(getCropData()));

        // Refresh button
        findViewById(R.id.refreshButton).setOnClickListener(v -> refreshData());
    }

    private List<Crop> getCropData() {
        List<Crop> crops = new ArrayList<>();
        crops.add(new Crop("Rice", 2150, 50, R.drawable.ic_rice, "Punjab, Haryana"));
        crops.add(new Crop("Wheat", 2025, -30, R.drawable.ic_wheat, "UP, MP"));
        crops.add(new Crop("Maize", 1850, 75, R.drawable.ic_maize, "Karnataka, AP"));
        crops.add(new Crop("Soybean", 3750, 120, R.drawable.ic_soybean, "Maharashtra"));
        crops.add(new Crop("Cotton", 6050, -80, R.drawable.ic_cotton, "Gujarat"));
        crops.add(new Crop("Sugarcane", 315, 5, R.drawable.ic_sugarcane, "UP, Maharashtra"));
        crops.add(new Crop("Potato", 1200, 45, R.drawable.ic_potato, "WB, UP"));
        crops.add(new Crop("Tomato", 1800, -200, R.drawable.ic_tomato, "AP, Karnataka"));
        crops.add(new Crop("Onion", 2500, 300, R.drawable.ic_onion, "Maharashtra"));
        crops.add(new Crop("Chilli", 8500, -450, R.drawable.ic_chilli, "AP, Telangana"));
        crops.add(new Crop("Turmeric", 6500, 180, R.drawable.ic_turmeric, "TN, AP"));
        crops.add(new Crop("Coriander", 5500, -320, R.drawable.ic_coriander, "Rajasthan"));
        crops.add(new Crop("Bajra", 1950, 60, R.drawable.ic_bajra, "Rajasthan, Haryana"));
        crops.add(new Crop("Jowar", 2250, 40, R.drawable.ic_jowar, "Maharashtra, Karnataka"));
        crops.add(new Crop("Groundnut", 5200, 150, R.drawable.ic_groundnut, "Gujarat"));
        crops.add(new Crop("Mustard", 4800, -90, R.drawable.ic_mustard, "Rajasthan"));
        crops.add(new Crop("Sunflower", 5100, 110, R.drawable.ic_sunflower, "Karnataka"));
        crops.add(new Crop("Arhar Dal", 8500, 250, R.drawable.ic_arhar, "MP, UP"));
        crops.add(new Crop("Moong Dal", 7250, -180, R.drawable.ic_moong, "Rajasthan"));
        crops.add(new Crop("Urad Dal", 7800, 140, R.drawable.ic_urad, "MP"));
        return crops;
    }

    private void refreshData() {
        // Implement refresh logic
        Toast.makeText(this, "Refreshing market data...", Toast.LENGTH_SHORT).show();
    }

    // Crop model class
    public static class Crop {
        String name;
        int price;
        int change;
        int imageRes;
        String location;

        public Crop(String name, int price, int change, int imageRes, String location) {
            this.name = name;
            this.price = price;
            this.change = change;
            this.imageRes = imageRes;
            this.location = location;
        }
    }

    // Crop adapter
    public class CropAdapter extends RecyclerView.Adapter<CropAdapter.ViewHolder> {
        private List<Crop> crops;

        public CropAdapter(List<Crop> crops) {
            this.crops = crops;
        }

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_crop, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            Crop crop = crops.get(position);
            holder.cropImage.setImageResource(crop.imageRes);
            holder.cropName.setText(crop.name);
            holder.cropPrice.setText("₹" + crop.price + "/quintal");

            if (crop.change >= 0) {
                holder.cropChange.setText("↑ ₹" + Math.abs(crop.change) +
                        " (" + String.format("%.1f", (crop.change*100.0/crop.price)) + "%)");
                holder.cropChange.setTextColor(ContextCompat.getColor(MarketActivity.this, R.color.colorAccent));
            } else {
                holder.cropChange.setText("↓ ₹" + Math.abs(crop.change) +
                        " (" + String.format("%.1f", (crop.change*100.0/crop.price)) + "%)");
                holder.cropChange.setTextColor(ContextCompat.getColor(MarketActivity.this, R.color.purple_200));
            }

            holder.cropLocation.setText(crop.location);
        }

        @Override
        public int getItemCount() {
            return crops.size();
        }

        public class ViewHolder extends RecyclerView.ViewHolder {
            ImageView cropImage;
            TextView cropName, cropPrice, cropChange, cropLocation;

            public ViewHolder(View itemView) {
                super(itemView);
                cropImage = itemView.findViewById(R.id.cropImage);
                cropName = itemView.findViewById(R.id.cropName);
                cropPrice = itemView.findViewById(R.id.cropPrice);
                cropChange = itemView.findViewById(R.id.cropChange);
                cropLocation = itemView.findViewById(R.id.cropLocation);
            }
        }
    }
}