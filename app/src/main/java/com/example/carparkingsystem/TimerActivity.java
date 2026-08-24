package com.example.carparkingsystem;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TimerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timer);

        TextView slotText = findViewById(R.id.slotText);
        String slot = getIntent().getStringExtra("slotName");
        if (slotText != null && slot != null) {
            slotText.setText("Selected Slot: " + slot);
        }
    }
}