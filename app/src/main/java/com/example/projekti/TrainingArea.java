package com.example.projekti;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TrainingArea extends AppCompatActivity {

    private LinearLayout lutemonList;
    private Button trainButton;
    private Storage storage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_training_area);

        storage = Storage.getInstance();
        lutemonList = findViewById(R.id.lutemonList);
        trainButton = findViewById(R.id.trainButton);

        listLutemons();

        trainButton.setOnClickListener(v -> startTraining());

    }
// this lists Lutemons from storage to a list that has checkboxes for each Lutemon
    private void listLutemons() {
        for (Lutemon x : storage.getLutemons()) {
            CheckBox checkBox = new CheckBox(this);
            checkBox.setText(x.getName() + " (" + x.getColor() + ")");
            checkBox.setTag(x.getId());
            lutemonList.addView(checkBox);
        }
    }
// Source: https://docs.oracle.com/cd/B40099_02/books/OIRef/OIRefInterfaceRef186.html
//  With the help of getChildCount method we get the number of attached child property for for-loop
    private void startTraining() {
        for (int i = 0; i < lutemonList.getChildCount(); i++) {
// we use indices for going through the checkboxes
            CheckBox cb = (CheckBox) lutemonList.getChildAt(i);
            if (cb.isChecked()) {
                int id = (int) cb.getTag();
                Lutemon x = storage.getLutemon(id);
                if (x != null) {
                    x.train();
                }
            }
        }
        Toast.makeText(this, "Lutemon are trained and ready.", Toast.LENGTH_SHORT).show();
    }

    public void switchToBattle(View view) {
        Intent intent = new Intent(this, BattleField.class);
        startActivity(intent);
    }

    public void switchToList(View view) {
        Intent intent = new Intent(this, LutemonListActivity.class);
        startActivity(intent);
    }

    public void switchToMainMenu(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}
