package com.example.agricrop;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class WeatherActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);

        // Set up toolbar navigation
//        findViewById(R.id.toolbar).setNavigationOnClickListener(v -> onBackPressed());

        // Initialize views
        TextView locationText = findViewById(R.id.locationText);
        TextView dateText = findViewById(R.id.dateText);
        ImageView weatherIcon = findViewById(R.id.weatherIcon);
        TextView temperatureText = findViewById(R.id.temperatureText);
        TextView weatherDescription = findViewById(R.id.weatherDescription);
        TextView humidityText = findViewById(R.id.humidityText);
        TextView windText = findViewById(R.id.windText);
        TextView precipitationText = findViewById(R.id.precipitationText);
        RecyclerView forecastRecyclerView = findViewById(R.id.forecastRecyclerView);
        Button refreshButton = findViewById(R.id.refreshButton);

        // Set sample data (replace with real API data)
        locationText.setText("Farm Location, IN");
        dateText.setText("Today, " + java.text.DateFormat.getDateInstance().format(new java.util.Date()));
        temperatureText.setText("28°C");
        weatherDescription.setText("Sunny");
        humidityText.setText("65%");
        windText.setText("12 km/h");
        precipitationText.setText("10%");

        // Set up forecast RecyclerView
        List<ForecastItem> forecastItems = new ArrayList<>();
        forecastItems.add(new ForecastItem("Mon", R.drawable.ic_sunny, "28°C", "22°C"));
//        forecastItems.add(new ForecastItem("Tue", R.drawable.ic_partly_cloudy, "26°C", "21°C"));
        forecastItems.add(new ForecastItem("Wed", R.drawable.ic_rain, "24°C", "20°C"));
//        forecastItems.add(new ForecastItem("Thu", R.drawable.ic_cloudy, "25°C", "19°C"));
        forecastItems.add(new ForecastItem("Fri", R.drawable.ic_sunny, "27°C", "21°C"));

        ForecastAdapter adapter = new ForecastAdapter(forecastItems);
        forecastRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        forecastRecyclerView.setAdapter(adapter);

        // Refresh button click listener
        refreshButton.setOnClickListener(v -> {
            Toast.makeText(this, "Refreshing weather data...", Toast.LENGTH_SHORT).show();
            // Here you would typically refresh data from API
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    // Forecast item class
    public static class ForecastItem {
        String day;
        int icon;
        String highTemp;
        String lowTemp;

        public ForecastItem(String day, int icon, String highTemp, String lowTemp) {
            this.day = day;
            this.icon = icon;
            this.highTemp = highTemp;
            this.lowTemp = lowTemp;
        }
    }

    // Forecast adapter
    public class ForecastAdapter extends RecyclerView.Adapter<ForecastAdapter.ViewHolder> {
        private List<ForecastItem> items;

        public ForecastAdapter(List<ForecastItem> items) {
            this.items = items;
        }

        @Override
        public ViewHolder onCreateViewHolder(android.view.ViewGroup parent, int viewType) {
            View view = getLayoutInflater().inflate(R.layout.item_forecast, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            ForecastItem item = items.get(position);
            holder.dayText.setText(item.day);
            holder.weatherIcon.setImageResource(item.icon);
            holder.highTempText.setText(item.highTemp);
            holder.lowTempText.setText(item.lowTemp);
        }

        @Override
        public int getItemCount() {
            return items.size();
        }

        public class ViewHolder extends RecyclerView.ViewHolder {
            TextView dayText;
            ImageView weatherIcon;
            TextView highTempText;
            TextView lowTempText;

            public ViewHolder(View itemView) {
                super(itemView);
                dayText = itemView.findViewById(R.id.dayText);
                weatherIcon = itemView.findViewById(R.id.weatherIcon);
                highTempText = itemView.findViewById(R.id.highTempText);
                lowTempText = itemView.findViewById(R.id.lowTempText);
            }
        }
    }
}