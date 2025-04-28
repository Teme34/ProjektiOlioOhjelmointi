package com.example.projekti;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


public class LutemonViewHolder extends RecyclerView.ViewHolder {
    TextView nameText, attackText, defenceText, healthText, experienceText;
// view for recyclerView
    public LutemonViewHolder(@NonNull View itemView) {
        super(itemView);
        nameText = itemView.findViewById(R.id.nameText);
        attackText = itemView.findViewById(R.id.attackText);
        defenceText = itemView.findViewById(R.id.defenceText);
        healthText = itemView.findViewById(R.id.healthText);
        experienceText = itemView.findViewById(R.id.experienceText);


    }


}