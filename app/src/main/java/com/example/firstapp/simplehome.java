package com.example.firstapp;

import android.content.ClipData;
import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.zip.Inflater;

public class simplehome extends AppCompatActivity {


     @Override
    protected void onCreate(Bundle savedInstanceState) {
         super.onCreate(savedInstanceState);
         EdgeToEdge.enable(this);
         setContentView(R.layout.activity_simplehome);
         TextView txthello = findViewById(R.id.textView1);
         TextView txtwel = findViewById(R.id.textView2);
         Button ins=findViewById(R.id.insidebtn);
        RelativeLayout mergeinclude=findViewById(R.id.trade);
        TextView devtext=mergeinclude.findViewById(R.id.textdevolop);
        devtext.setText("updated version");
        ImageView back=mergeinclude.findViewById(R.id.imageback);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(simplehome.this, "image clicked", Toast.LENGTH_SHORT).show();

            }
        });
     }
     public void  welcome(View v){
         Intent i=new Intent(this, internalpage.class);
         startActivity(i);
     }

     @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater=getMenuInflater();
        inflater.inflate(R.menu.main_menu,menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId()== R.id.settingitm) {
            Toast.makeText(this, "setting icon selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (item .getItemId()==R.id.alarmitm){
            Toast.makeText(this, "alarm selected", Toast.LENGTH_SHORT).show();
            return true;
        } else {
            return super.onOptionsItemSelected(item);
        }
    }
}