package com.example.assignment;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText nameEditText;
    RadioGroup genderRadioGroup;
    CheckBox readingCheckBox, gamingCheckBox;
    Spinner countrySpinner;
    Button submitButton;
    ImageView profileImageView;

    @SuppressLint({"ClickableViewAccessibility", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // All views are correctly initialized
        nameEditText = findViewById(R.id.nameEditText);
        genderRadioGroup = findViewById(R.id.genderRadioGroup);
        readingCheckBox = findViewById(R.id.readingCheckBox);
        gamingCheckBox = findViewById(R.id.gamingCheckBox);
        countrySpinner = findViewById(R.id.countrySpinner);
        submitButton = findViewById(R.id.submitButton);
        profileImageView = findViewById(R.id.profileImageView);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.countries_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        countrySpinner.setAdapter(adapter);

        profileImageView.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == MotionEvent.ACTION_DOWN) {
                    Toast.makeText(MainActivity.this, getString(R.string.image_touched_toast), Toast.LENGTH_SHORT).show();
                    return true;
                }
                return false;
            }
        });

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameEditText.getText().toString();
                int selectedGenderId = genderRadioGroup.getCheckedRadioButtonId();
                String gender;
                if (selectedGenderId != -1) {
                    RadioButton selectedRadioButton = findViewById(selectedGenderId);
                    gender = selectedRadioButton.getText().toString();
                } else {
                    gender = getString(R.string.not_specified);
                }

                StringBuilder hobbies = new StringBuilder();
                String comma = getString(R.string.comma_separator);

                if (readingCheckBox.isChecked()) {
                    hobbies.append(getString(R.string.reading));
                }

                if (gamingCheckBox.isChecked()) {
                    if (hobbies.length() > 0) {
                        hobbies.append(comma);
                    }
                    hobbies.append(getString(R.string.gaming));
                }
                String hobbiesStr = hobbies.toString();

                String country = countrySpinner.getSelectedItem().toString();

                if (name.isEmpty()) {
                    Toast.makeText(MainActivity.this, getString(R.string.name_required_toast), Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent intent = new Intent(MainActivity.this, Second.class);
                intent.putExtra("EXTRA_NAME", name);
                intent.putExtra("EXTRA_GENDER", gender);
                intent.putExtra("EXTRA_HOBBIES", hobbiesStr);
                intent.putExtra("EXTRA_COUNTRY", country);
                startActivity(intent);
            }
        });
    }
}