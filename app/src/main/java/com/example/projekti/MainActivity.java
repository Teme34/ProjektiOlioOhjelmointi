package com.example.projekti;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;


public class MainActivity extends AppCompatActivity {
    private Button addLutemonButton;
    private RecyclerView recyclerView;
    private LutemonListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    }

    public void switchToHomeActivity(View view) {
        Intent intent = new Intent(this, Home.class);
        startActivity(intent);
    }

    public void switchToBattleField(View view) {
        Intent intent = new Intent(this, BattleField.class);
        startActivity(intent);
    }

    public void switchToViewHolder(View view) {
        Intent intent = new Intent(this, LutemonListActivity.class);
        startActivity(intent);
    }

    public void switchToTrainingArea(View view) {
        Intent intent = new Intent(this, TrainingArea.class);
        startActivity(intent);
    }

}