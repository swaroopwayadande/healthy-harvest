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

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class SchemesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schemes);

        RecyclerView schemesRecyclerView = findViewById(R.id.schemesRecyclerView);
        schemesRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Scheme> schemes = getGovernmentSchemes();
        SchemeAdapter adapter = new SchemeAdapter(schemes, link -> {
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(link));
            startActivity(browserIntent);
        });
        schemesRecyclerView.setAdapter(adapter);

        FloatingActionButton filterFab = findViewById(R.id.filterFab);
        filterFab.setOnClickListener(v -> showFilterDialog());
    }

    private List<Scheme> getGovernmentSchemes() {
        List<Scheme> schemes = new ArrayList<>();
        schemes.add(new Scheme(
                "PM Kisan Samman Nidhi",
                "₹6,000 per year in three equal installments to all landholding farmer families",
                "All landholding farmer families",
                "31 Dec 2023",
                "https://pmkisan.gov.in",
                R.drawable.ic_pm_kisan
        ));
        schemes.add(new Scheme(
                "Pradhan Mantri Fasal Bima Yojana",
                "Crop insurance scheme to protect against yield losses",
                "All farmers including sharecroppers and tenant farmers",
                "Ongoing",
                "https://pmfby.gov.in",
                R.drawable.ic_crop_insurance
        ));
        schemes.add(new Scheme(
                "Kisan Credit Card",
                "Affordable credit to farmers for agriculture needs",
                "Individual farmers, SHGs, JLGs",
                "Ongoing",
                "https://www.nabard.org",
                R.drawable.ic_credit_card
        ));
        schemes.add(new Scheme(
                "Soil Health Card",
                "Provides information on soil nutrient status",
                "All farmers",
                "Ongoing",
                "https://soilhealth.dac.gov.in",
                R.drawable.ic_soil_health
        ));
        schemes.add(new Scheme(
                "National Mission for Sustainable Agriculture",
                "Promotes sustainable agriculture practices",
                "Farmers, Farmer Groups, FPOs",
                "Ongoing",
                "https://nmsa.dac.gov.in",
                R.drawable.ic_sustainable_agri
        ));
        return schemes;
    }

    private void showFilterDialog() {
        Toast.makeText(this, "Filter options will be shown here", Toast.LENGTH_SHORT).show();
    }

    // Data Model
    private static class Scheme {
        private final String name;
        private final String description;
        private final String eligibility;
        private final String deadline;
        private final String link;
        private final int imageRes;

        public Scheme(String name, String description, String eligibility, String deadline, String link, int imageRes) {
            this.name = name;
            this.description = description;
            this.eligibility = eligibility;
            this.deadline = deadline;
            this.link = link;
            this.imageRes = imageRes;
        }

        public String getName() { return name; }
        public String getDescription() { return description; }
        public String getEligibility() { return eligibility; }
        public String getDeadline() { return deadline; }
        public String getLink() { return link; }
        public int getImageRes() { return imageRes; }
    }

    // Adapter
    private static class SchemeAdapter extends RecyclerView.Adapter<SchemeAdapter.SchemeViewHolder> {
        private final List<Scheme> schemes;
        private final OnApplyClickListener listener;

        public interface OnApplyClickListener {
            void onApplyClick(String link);
        }

        public SchemeAdapter(List<Scheme> schemes, OnApplyClickListener listener) {
            this.schemes = schemes;
            this.listener = listener;
        }

        @Override
        public SchemeViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.schemes_item_layout, parent, false);
            return new SchemeViewHolder(view);
        }

        @Override
        public void onBindViewHolder(SchemeViewHolder holder, int position) {
            Scheme scheme = schemes.get(position);
            holder.schemeImage.setImageResource(scheme.getImageRes());
            holder.schemeName.setText(scheme.getName());
            holder.schemeDescription.setText(scheme.getDescription());
            holder.schemeEligibility.setText("Eligibility: " + scheme.getEligibility());
            holder.schemeDeadline.setText("Deadline: " + scheme.getDeadline());

            holder.applyButton.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onApplyClick(scheme.getLink());
                }
            });
        }

        @Override
        public int getItemCount() {
            return schemes.size();
        }

        static class SchemeViewHolder extends RecyclerView.ViewHolder {
            ImageView schemeImage;
            TextView schemeName, schemeDescription, schemeEligibility, schemeDeadline;
            Button applyButton;

            public SchemeViewHolder(View itemView) {
                super(itemView);
                schemeImage = itemView.findViewById(R.id.schemeImage);
                schemeName = itemView.findViewById(R.id.schemeName);
                schemeDescription = itemView.findViewById(R.id.schemeDescription);
                schemeEligibility = itemView.findViewById(R.id.schemeEligibility);
                schemeDeadline = itemView.findViewById(R.id.schemeDeadline);
                applyButton = itemView.findViewById(R.id.applyButton);
            }
        }
    }
}