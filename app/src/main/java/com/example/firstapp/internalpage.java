package com.example.firstapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

public class internalpage extends AppCompatActivity {
    private RelativeLayout parent;
    private FloatingActionButton fab;
    private Button sncakbar_btn;
     private Button sathu,Insidebtn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_internalpage);
        parent = findViewById(R.id.main);
        fab = findViewById(R.id.floatfab);
        sathu=findViewById(R.id.sathubtn);
        Insidebtn=findViewById(R.id.insidebtn);
        sncakbar_btn = findViewById(R.id.snackbar_action);
         CardView cardView=findViewById(R.id.cardView);
        cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(internalpage.this, "cardview clicked", Toast.LENGTH_SHORT).show();
            }
        });
        sncakbar_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                showSnackbar();
            }
        });

        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(internalpage.this, "fab clicked", Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void showSnackbar() {
       Snackbar.make(parent,"this is a snackbar",Snackbar.LENGTH_SHORT)
               .setAction("entry", new View.OnClickListener() {
                   @Override
                   public void onClick(View view) {
                       Toast.makeText(internalpage.this, "entry clicked", Toast.LENGTH_SHORT).show();
                   }
               })
               .setActionTextColor(Color.RED)
               .setTextColor(Color.YELLOW)
               .show();
    }
    public void cycle(View view){
        Intent i=new Intent(this, recylce.class);
        startActivity(i);
    }
    public void interview(View view){
        Intent i=new Intent(this,frageme.class);
        startActivity(i);
    }
}