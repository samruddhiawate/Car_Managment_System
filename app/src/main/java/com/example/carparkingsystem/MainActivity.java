package com.example.carparkingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView car1, car2, car3;
    TextView zoneTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        car1 = findViewById(R.id.car1);
        car2 = findViewById(R.id.car2);
        car3 = findViewById(R.id.car3);
        zoneTitle = findViewById(R.id.zoneTitle);

        // Get selected zone from previous activity
        String zone = getIntent().getStringExtra("zone");

        if (zone != null) {
            zoneTitle.setText(zone);
            Toast.makeText(this, "Selected: " + zone, Toast.LENGTH_SHORT).show();
        }

        // Click listeners for car images
        car1.setOnClickListener(v -> openParking("Car 1"));
        car2.setOnClickListener(v -> openParking("Car 2"));
        car3.setOnClickListener(v -> openParking("Car 3"));
    }

    // Method to open ParkingActivity
    private void openParking(String carName) {
        Intent intent = new Intent(MainActivity.this, TimerActivity.class);
        intent.putExtra("slotName", carName);
        startActivity(intent);
    }
}