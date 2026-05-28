package com.example.firstapp;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class frageme extends AppCompatActivity {

  Fragment fragment;
  BottomNavigationView bottomNavigationView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_frageme);
        bottomNavigationView=findViewById(R.id.bottomnavi);
        Fragment defaultfragement=new messageFragment();
        if(defaultfragement!=null){
            getSupportFragmentManager().beginTransaction().replace(R.id.framelayOut,defaultfragement).commit();
        }

        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {

            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {


            int id=item.getItemId();
               if(id==R.id.mesageitm) {
                   fragment=new messageFragment();
               }
                if(id==R.id.settingitm) {
                    fragment=new settingFragment();
                }
                if(id==R.id.alarmitm) {
                    fragment=new alaramFragment();
                }
                if (fragment!=null){
                    getSupportFragmentManager().beginTransaction().replace(R.id.framelayOut,fragment).commit();
                    return true;
                }
                return false;
            }
        });
    }

}
