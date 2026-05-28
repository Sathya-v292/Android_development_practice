package com.example.firstapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity  {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        //button create method- 1(type ) optinal
        Button enrollbtn = findViewById(R.id.button2);
       Button homebutton=findViewById(R.id.homebtn);
        //button create method -2 type main used for all buuton mostly used  type
        Button regbtn=findViewById(R.id.button);
        regbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(MainActivity.this, register.class);
                startActivity(i);
            }
        });

        enrollbtn.setOnClickListener(new View.OnClickListener() {
            String Name;
            @Override public void onClick(View view) {
                Toast.makeText(MainActivity.this, "fill all the details correctly", Toast.LENGTH_LONG).show();
                TextView ftxt=findViewById(R.id.firstname);
                EditText frstxt=findViewById(R.id.fname);
                if(frstxt.getText().toString().isEmpty()){
                    Toast.makeText(MainActivity.this, "please enter something", Toast.LENGTH_SHORT).show();
                }
                ftxt.setText("First nmae:"+frstxt.getText().toString());
                TextView ltxt=findViewById(R.id.lastname);
                EditText lasttxt=findViewById(R.id.lname);
                ltxt.setText("Last name:"+lasttxt.getText().toString());
                TextView emil=findViewById(R.id.textemail);
                EditText emailedit=findViewById(R.id.email);
                emil.setText("Email:"+emailedit.getText().toString());

            }
        });
    }
     //type 1 button create method
    @Nullable
    public  void home (View view){
        Toast.makeText(this, "this is a way to home", Toast.LENGTH_LONG).show();
        Intent i=new Intent(this, simplehome.class);
        startActivity(i);
    }

}