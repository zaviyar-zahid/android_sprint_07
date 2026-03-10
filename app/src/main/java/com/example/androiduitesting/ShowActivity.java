package com.example.androiduitesting;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class ShowActivity extends AppCompatActivity {

    private static final String EXTRA_CITY_NAME = "CITY_NAME";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show);

        TextView cityNameView = findViewById(R.id.textView_cityName);
        Button backButton = findViewById(R.id.button_back);

        // Retrieve the city name passed from MainActivity
        String cityName = getIntent().getStringExtra(EXTRA_CITY_NAME);
        if (cityName != null) {
            cityNameView.setText(cityName);
        }

        // Finish this activity and return to the previous one in the stack
        backButton.setOnClickListener(v -> finish());
    }
}