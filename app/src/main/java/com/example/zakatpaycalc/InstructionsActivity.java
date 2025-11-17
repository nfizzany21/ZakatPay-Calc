package com.example.zakatpaycalc;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

public class InstructionsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_instructions);

        // SETUP TOP APP BAR (same design as main activity)
        MaterialToolbar toolbar = findViewById(R.id.topAppBarInstructions);
        setSupportActionBar(toolbar);

        // SET TITLE OF SCREEN
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("App Instructions");
        }

        // BACK BUTTON
        toolbar.setNavigationOnClickListener(v -> finish());
    }
}
