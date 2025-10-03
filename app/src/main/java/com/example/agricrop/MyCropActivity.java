package com.example.agricrop;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MyCropActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_crop);

        RecyclerView cropsRecyclerView = findViewById(R.id.cropsRecyclerView);
        cropsRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Crop> crops = getCropData();
        CropAdapter adapter = new CropAdapter(crops, position -> {
            // Handle item click - show more details
            Crop clickedCrop = crops.get(position);
            showCropDetails(clickedCrop);
        });
        cropsRecyclerView.setAdapter(adapter);
    }

    private void showCropDetails(Crop crop) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(crop.getName())
                .setMessage(crop.getDescription())
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .setNegativeButton("More Info", (dialog, which) -> {
                    // Open browser with more information
                    String searchUrl = "https://www.google.com/search?q=" + crop.getName() + " cultivation in India";
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(searchUrl));
                    startActivity(intent);
                })
                .setIcon(crop.getImageRes())
                .show();
    }

    private List<Crop> getCropData() {
        List<Crop> crops = new ArrayList<>();

        // Cereals
        crops.add(new Crop("Rice", "Kharif", "90-120 days",
                "Staple food crop requiring flooded fields\n\n" +
                        "• Ideal Soil: Clay loam, alluvial\n" +
                        "• Water: 1500-2000mm\n" +
                        "• Temperature: 20-35°C\n" +
                        "• Major States: West Bengal, Punjab, UP",
                R.drawable.ic_rice));

        crops.add(new Crop("Wheat", "Rabi", "110-130 days",
                "Primary winter cereal crop\n\n" +
                        "• Ideal Soil: Well-drained loamy\n" +
                        "• Water: 500-800mm\n" +
                        "• Temperature: 15-25°C\n" +
                        "• Major States: UP, Punjab, MP",
                R.drawable.ic_wheat));

        crops.add(new Crop("Maize", "Kharif", "90-100 days",
                "Versatile crop for food and industry\n\n" +
                        "• Ideal Soil: Well-drained sandy loam\n" +
                        "• Water: 500-800mm\n" +
                        "• Temperature: 18-32°C\n" +
                        "• Major States: Karnataka, MP, Bihar",
                R.drawable.ic_maize));

        crops.add(new Crop("Sorghum (Jowar)", "Kharif/Rabi", "90-120 days",
                "Drought-resistant cereal crop\n\n" +
                        "• Ideal Soil: Clay loam, black soil\n" +
                        "• Water: 400-600mm\n" +
                        "• Temperature: 25-32°C\n" +
                        "• Major States: Maharashtra, Karnataka",
                R.drawable.ic_jowar));

        // Pulses
        crops.add(new Crop("Pigeon Pea (Arhar)", "Kharif", "120-180 days",
                "Popular dal crop\n\n" +
                        "• Ideal Soil: Sandy loam to clay\n" +
                        "• Water: 600-1000mm\n" +
                        "• Temperature: 20-30°C\n" +
                        "• Major States: MP, UP, Maharashtra",
                R.drawable.ic_arhar));

        crops.add(new Crop("Green Gram (Moong)", "Kharif", "60-90 days",
                "Short duration pulse\n\n" +
                        "• Ideal Soil: Well-drained loamy\n" +
                        "• Water: 400-600mm\n" +
                        "• Temperature: 25-35°C\n" +
                        "• Major States: Rajasthan, Maharashtra",
                R.drawable.ic_moong));

        // Oilseeds
        crops.add(new Crop("Mustard", "Rabi", "90-120 days",
                "Primary oilseed in north India\n\n" +
                        "• Ideal Soil: Light loam to clay\n" +
                        "• Water: 400-600mm\n" +
                        "• Temperature: 10-25°C\n" +
                        "• Major States: Rajasthan, UP, Haryana",
                R.drawable.ic_mustard));

        crops.add(new Crop("Groundnut", "Kharif", "100-130 days",
                "Oilseed grown in sandy soils\n\n" +
                        "• Ideal Soil: Sandy loam, red soil\n" +
                        "• Water: 500-700mm\n" +
                        "• Temperature: 25-35°C\n" +
                        "• Major States: Gujarat, AP, TN",
                R.drawable.ic_groundnut));

        // Commercial crops
        crops.add(new Crop("Cotton", "Kharif", "150-180 days",
                "Fiber crop for textile industry\n\n" +
                        "• Ideal Soil: Black cotton soil\n" +
                        "• Water: 600-1200mm\n" +
                        "• Temperature: 21-30°C\n" +
                        "• Major States: Gujarat, Maharashtra",
                R.drawable.ic_cotton));

        crops.add(new Crop("Sugarcane", "Year-round", "12-18 months",
                "Primary source of sugar\n\n" +
                        "• Ideal Soil: Deep rich loamy\n" +
                        "• Water: 1500-2500mm\n" +
                        "• Temperature: 20-30°C\n" +
                        "• Major States: UP, Maharashtra, Karnataka",
                R.drawable.ic_sugarcane));

        // Vegetables
        crops.add(new Crop("Potato", "Rabi", "90-110 days",
                "Important tuber crop\n\n" +
                        "• Ideal Soil: Sandy loam, well-drained\n" +
                        "• Water: 500-700mm\n" +
                        "• Temperature: 15-25°C\n" +
                        "• Major States: UP, WB, Bihar",
                R.drawable.ic_potato));

        crops.add(new Crop("Tomato", "All seasons", "90-120 days",
                "Most popular vegetable\n\n" +
                        "• Ideal Soil: Well-drained loamy\n" +
                        "• Water: 600-800mm\n" +
                        "• Temperature: 20-27°C\n" +
                        "• Major States: AP, Karnataka, MP",
                R.drawable.ic_tomato));

        // Additional crops
        crops.add(new Crop("Turmeric", "Kharif", "7-9 months",
                "Important spice crop\n\n" +
                        "• Ideal Soil: Loamy or clay loam\n" +
                        "• Water: 1500-2000mm\n" +
                        "• Temperature: 20-30°C\n" +
                        "• Major States: TN, AP, Odisha",
                R.drawable.ic_turmeric));

        crops.add(new Crop("Chilli", "Kharif/Rabi", "120-150 days",
                "Important spice crop\n\n" +
                        "• Ideal Soil: Well-drained sandy loam\n" +
                        "• Water: 600-1200mm\n" +
                        "• Temperature: 20-30°C\n" +
                        "• Major States: AP, Karnataka, TN",
                R.drawable.ic_chilli));

        crops.add(new Crop("Coconut", "Year-round", "Perennial",
                "Multipurpose palm tree\n\n" +
                        "• Ideal Soil: Coastal sandy loam\n" +
                        "• Water: 1000-2000mm\n" +
                        "• Temperature: 20-32°C\n" +
                        "• Major States: Kerala, TN, Karnataka",
                R.drawable.ic_coconut));

        crops.add(new Crop("Tea", "Year-round", "Perennial",
                "Beverage crop\n\n" +
                        "• Ideal Soil: Well-drained acidic\n" +
                        "• Water: 1500-3000mm\n" +
                        "• Temperature: 15-25°C\n" +
                        "• Major States: Assam, WB, TN",
                R.drawable.ic_tea));

        crops.add(new Crop("Coffee", "Year-round", "Perennial",
                "Beverage crop\n\n" +
                        "• Ideal Soil: Volcanic, well-drained\n" +
                        "• Water: 1500-2500mm\n" +
                        "• Temperature: 15-28°C\n" +
                        "• Major States: Karnataka, Kerala",
                R.drawable.ic_coffee));

        return crops;
    }
    static class Crop {
        private final String name;
        private final String season;
        private final String duration;
        private final String description;
        private final int imageRes;

        public Crop(String name, String season, String duration, String description, int imageRes) {
            this.name = name;
            this.season = season;
            this.duration = duration;
            this.description = description;
            this.imageRes = imageRes;
        }

        public String getName() { return name; }
        public String getSeason() { return season; }
        public String getDuration() { return duration; }
        public String getDescription() { return description; }
        public int getImageRes() { return imageRes; }
    }

    static class CropAdapter extends RecyclerView.Adapter<CropAdapter.CropViewHolder> {
        private final List<Crop> crops;
        private final OnCropClickListener listener;

        interface OnCropClickListener {
            void onCropClick(int position);
        }

        public CropAdapter(List<Crop> crops, OnCropClickListener listener) {
            this.crops = crops;
            this.listener = listener;
        }

        @Override
        public CropViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.crop_card, parent, false);
            return new CropViewHolder(view);
        }

        @Override
        public void onBindViewHolder(CropViewHolder holder, int position) {
            Crop crop = crops.get(position);
            holder.cropImage.setImageResource(crop.getImageRes());
            holder.cropName.setText(crop.getName());
            holder.cropSeason.setText("Season: " + crop.getSeason());
            holder.cropDuration.setText(crop.getDuration());
            holder.cropDescription.setText(crop.getDescription());

            holder.itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onCropClick(position);
                }
            });

            holder.detailsButton.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onCropClick(position);
                }
            });
        }

        @Override
        public int getItemCount() {
            return crops.size();
        }

        static class CropViewHolder extends RecyclerView.ViewHolder {
            ImageView cropImage;
            TextView cropName, cropSeason, cropDuration, cropDescription;
            Button detailsButton;

            public CropViewHolder(View itemView) {
                super(itemView);
                cropImage = itemView.findViewById(R.id.cropImage);
                cropName = itemView.findViewById(R.id.cropName);
                cropSeason = itemView.findViewById(R.id.cropSeason);
                cropDuration = itemView.findViewById(R.id.cropDuration);
                cropDescription = itemView.findViewById(R.id.cropDescription);
                detailsButton = itemView.findViewById(R.id.detailsButton);
            }
        }
    }
}