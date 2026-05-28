package com.example.firstapp;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class register extends AppCompatActivity {
   private CheckBox checkBxbeast,checkbxgoat,checkbxmatrix;
   private RadioGroup maritalstatus;
   private   ProgressBar progressBar;
private ListView citieslist;
private Spinner students;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        checkBxbeast=findViewById(R.id.checkboxbeast);
        checkbxgoat=findViewById(R.id.checkboxgoat);
        checkbxmatrix=findViewById(R.id.checkboxmatrix);
        maritalstatus=findViewById(R.id.marritalstatus);
        progressBar=findViewById(R.id.progressbar);
        citieslist=findViewById(R.id.citiesview);
        students=findViewById(R.id.studentspinner);
      /*  ArrayList<String> studentspin=new ArrayList<>();
        studentspin.add("alice");
        studentspin.add("bob");
        studentspin.add("smith");
        studentspin.add("lekha");
        ArrayAdapter<String> studentadpter=new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,studentspin);
       students.setAdapter(studentadpter);*/
       students.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
           @Override
           public void onItemSelected( AdapterView<?> adapterView, View view, int i, long l) {
               // this below mrethod for accessing value form arraylist and array adapter
             //  Toast.makeText(register.this, studentspin.get(i).toString()+"selected", Toast.LENGTH_SHORT).show();
               // this below method for accessing value from string resurce xml file
               Toast.makeText(register.this, students.getSelectedItem().toString()+" selected", Toast.LENGTH_SHORT).show();
           }

           @Override
           public void onNothingSelected(AdapterView<?> adapterView) {

           }
       });
        ArrayList<String> cities=new ArrayList<>();
        cities.add("eroupe");
        cities.add("zwiterland");
        cities.add("jerman");
        cities.add(" japan");
        cities.add("singapore");
        ArrayAdapter<String> citiesadapter=new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,cities);
        citieslist.setAdapter(citiesadapter);
        citieslist.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Toast.makeText(register.this, cities.get(i)+" selected", Toast.LENGTH_SHORT).show();
            }
        });
        Thread thread=new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i <10 ; i++) {
                   progressBar.incrementProgressBy(10);
                    SystemClock.sleep(500);
                }
            }
        });
        thread.start();
        maritalstatus.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if(i==R.id.radiobtnmarried){
                    Toast.makeText(register.this, "married", Toast.LENGTH_SHORT).show();
                } else if (i==R.id.radiobtnsingle) {
                    Toast.makeText(register.this, "single", Toast.LENGTH_SHORT).show();
                  progressBar.setVisibility(View.VISIBLE);
                }else {
                    Toast.makeText(register.this, "relationship", Toast.LENGTH_SHORT).show();
                    progressBar.setVisibility(View.GONE);
                }
            }
        });

        checkBxbeast.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton Buttonview, boolean ischecked) {
                if(ischecked){
                    Toast.makeText(register.this, "you watched beast movie", Toast.LENGTH_SHORT).show();
                }else {
                    Toast.makeText(register.this, "you need to watch beast movie", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}