package com.example.carparkingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ParkingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_parking);
    }

    // This method must match android:onClick in XML
    public void selectParking(View view) {
        String slot = "";

        int id = view.getId();
        if (id == R.id.car1) slot = "P1";
        else if (id == R.id.car2) slot = "P2";
        else if (id == R.id.car3) slot = "P3";
        else if (id == R.id.car4) slot = "P4";

        if (slot.isEmpty()) {
            Toast.makeText(this, "Slot not selected", Toast.LENGTH_SHORT).show();
            return;
        }

        // Open TimerActivity with selected slot
        Intent intent = new Intent(ParkingActivity.this, TimerActivity.class);
        intent.putExtra("slotName", slot);
        startActivity(intent);
    }
}