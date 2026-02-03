package com.example.assignment;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Second extends AppCompatActivity {

    TextView nameTextView, genderTextView, hobbiesTextView, countryTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        nameTextView = findViewById(R.id.nameTextView);
        genderTextView = findViewById(R.id.genderTextView);
        hobbiesTextView = findViewById(R.id.hobbiesTextView);
        countryTextView = findViewById(R.id.countryTextView);

        Intent intent = getIntent();
        String name = intent.getStringExtra("EXTRA_NAME");
        String gender = intent.getStringExtra("EXTRA_GENDER");
        String hobbies = intent.getStringExtra("EXTRA_HOBBIES");
        String country = intent.getStringExtra("EXTRA_COUNTRY");

        nameTextView.setText(getString(R.string.display_name, name));
        genderTextView.setText(getString(R.string.display_gender, gender));
        countryTextView.setText(getString(R.string.display_country, country));


        if (hobbies == null || hobbies.isEmpty()) {
            hobbiesTextView.setText(getString(R.string.display_hobbies_none));
        } else {
            hobbiesTextView.setText(getString(R.string.display_hobbies, hobbies));
        }
    }
}