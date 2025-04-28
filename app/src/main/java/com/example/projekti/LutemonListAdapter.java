package com.example.projekti;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class LutemonListAdapter extends RecyclerView.Adapter<LutemonViewHolder> {
    private Context context;
    private ArrayList<Lutemon> lutemons;

    public LutemonListAdapter(Context context, ArrayList<Lutemon> lutemons) {
        this.context = context;
        this.lutemons = lutemons;
    }

    // Source: week 11 source code
    @NonNull
    @Override
    public LutemonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_lutemon_view_holder, parent, false);
        return new LutemonViewHolder(view);
    }
// holder
    @Override
    public void onBindViewHolder(@NonNull LutemonViewHolder holder, int position) {
        Lutemon lutemon = lutemons.get(position);
        holder.nameText.setText("Name: " + lutemon.getName());
        holder.attackText.setText("Attack: " + lutemon.getAttack());
        holder.defenceText.setText("Defence: " + lutemon.getDefence());
        holder.healthText.setText("HP: " + lutemon.getHealth());
        holder.experienceText.setText("EXP: " + lutemon.getExperience());

    }
// returns the size of the ArrayList
    @Override
    public int getItemCount() {
        return lutemons.size();
    }
}



