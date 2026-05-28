package com.example.firstapp;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class recylce extends AppCompatActivity {
      public RecyclerView recyclerView;
     private PostAdaptor adaptor;
      private ArrayList<Posts> arrayList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recylce);
         recyclerView=findViewById(R.id.recyclemethod);
         recyclerView.setLayoutManager(new LinearLayoutManager(this));
         arrayList=new ArrayList<Posts>();
         arrayList.add(new Posts(R.drawable.bvar,"food"));
        arrayList.add(new Posts(R.drawable.chickenbriyani,"food"));
        arrayList.add(new Posts(R.drawable.fullmeal,"food"));
        arrayList.add(new Posts(R.drawable.muttonbriyani,"food"));
        arrayList.add(new Posts(R.drawable.vegbriyani,"food"));
        arrayList.add(new Posts(R.drawable.vegpizza,"food"));
        arrayList.add(new Posts(R.drawable.bvar,"food"));
        adaptor=new PostAdaptor(arrayList);
        recyclerView.setAdapter(adaptor);

    }
}