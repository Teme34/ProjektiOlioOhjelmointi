package com.example.projekti;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;

import androidx.appcompat.app.AppCompatActivity;


public class Home extends AppCompatActivity {
    private EditText editTextName;
    private RadioButton rbWhite, rbGreen, rbPink, rbOrange, rbBlack;
    private Button homeAddButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        editTextName = findViewById(R.id.editTextName);
        rbWhite = findViewById(R.id.rbWhite);
        rbGreen = findViewById(R.id.rbGreen);
        rbPink = findViewById(R.id.rbPink);
        rbOrange = findViewById(R.id.rbOrange);
        rbBlack = findViewById(R.id.rbBlack);
        homeAddButton = findViewById(R.id.homeAddButton);
// onClickListener for creating a Lutemon
        homeAddButton.setOnClickListener(view -> createLutemon());
    }

    private void createLutemon() {
        String name = editTextName.getText().toString();
        Lutemon lutemon = null;
// if-else if statement for checking radiobuttons
        if (rbWhite.isChecked()) {
            lutemon = new White(name);
        } else if (rbGreen.isChecked()) {
            lutemon = new Green(name);
        } else if (rbPink.isChecked()) {
            lutemon = new Pink(name);
        } else if (rbOrange.isChecked()) {
            lutemon = new Orange(name);
        } else if (rbBlack.isChecked()) {
            lutemon = new Black(name);
        }

        if (lutemon != null)
            Storage.getInstance().addLutemon(lutemon);
        finish();
    }
}