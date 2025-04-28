package com.example.projekti;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class BattleField extends AppCompatActivity {
    private LinearLayout lutemonList;
    private Button toBattleBtn;
    private Storage storage;
    private ArrayList<Lutemon> lutemons = new ArrayList<>();
    private ArrayList<CheckBox> checkBoxes = new ArrayList<>();
    private TextView battleLog;
    private ScrollView battleLogScrollView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_battle_field);

        storage = Storage.getInstance();
        lutemonList = findViewById(R.id.lutemonList);
        toBattleBtn = findViewById(R.id.toBattleBtn);

        lutemons = storage.getLutemons();
        battleLog = findViewById(R.id.battleLog);
        battleLogScrollView = findViewById(R.id.scrollView);


// this creates list og checkboxes for Lutemon
        for (Lutemon lutemon : lutemons) {
            CheckBox checkBox = new CheckBox(this);
            checkBox.setText(lutemon.getName() + "(" + lutemon.getColor() + ") HP: " + lutemon.getHealth() + "/" + lutemon.getMaxHealth());
            lutemonList.addView(checkBox);
            checkBoxes.add(checkBox);
        }
// onClickListener for toBattleBtn
        toBattleBtn.setOnClickListener(v -> startBattle());

    }

    private void startBattle() {
// ArrayList for selecting the 2 Lutemon that are fighting
        ArrayList<Lutemon> selected = new ArrayList<>();
// for-loop for going through the checkboxes
        for (int i = 0; i < checkBoxes.size(); i++) {
            if (checkBoxes.get(i).isChecked()) {
                Lutemon lutemon = lutemons.get(i);
                selected.add(lutemon);
            }
        }
// android notification in a case when there is less or more than 2 lutemon
        if (selected.size() != 2) {
            Toast.makeText(this, "Choose 2 Lutemon!", Toast.LENGTH_SHORT).show();
            return;
        }
// fight starts
        battle(selected.get(0), selected.get(1));
    }
// Source: https://stackoverflow.com/questions/8015313/how-to-programmatically-scroll-a-scrollview-to-bottom
// method for scrolling down a battlelog
    private void addToBattleLog(String text) {
        battleLog.append(text + "\n");
        battleLogScrollView.post(() -> battleLogScrollView.fullScroll(View.FOCUS_DOWN));
    }

    private void clearBattleLog() {
        battleLog.setText("");
    }

    public void battle(Lutemon lutemon1, Lutemon lutemon2) {
        clearBattleLog();

        addToBattleLog("Battle starts between " + lutemon1.getName() + " and " + lutemon2.getName());

        boolean battleOver = false;

        while (!battleOver) {
            attackTurn(lutemon1, lutemon2);
            if (!lutemon2.isAlive()) {
                addToBattleLog(lutemon2.getName() + " is defeated!");
                lutemon1.winnerMethod();
                lutemon2.loserMethod();
                battleOver = true;
                break;
            }

            attackTurn(lutemon2, lutemon1);
            if (!lutemon1.isAlive()) {
                addToBattleLog(lutemon1.getName() + " is defeated!");
                lutemon2.winnerMethod();
                lutemon1.loserMethod();
                battleOver = true;
            }
        }
// lutemon are recovered
        lutemon1.resetHealth();
        lutemon2.resetHealth();
        addToBattleLog("Both Lutemons have recovered!");
    }

    private void attackTurn(Lutemon attacker, Lutemon defender) {
        addToBattleLog(attacker.getName() + " attacks " + defender.getName());
        defender.defend(attacker.getAttack());
        addToBattleLog(defender.getName() + " HP: " + defender.getHealth() + "/" + defender.getMaxHealth());
    }

    public void switchToMainMenu(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }

}
