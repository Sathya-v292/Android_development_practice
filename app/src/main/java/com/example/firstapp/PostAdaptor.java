package com.example.firstapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.firstapp.Posts;
import com.example.firstapp.R;

import java.util.ArrayList;

public class PostAdaptor extends RecyclerView.Adapter<PostAdaptor.viewholder> {
    private ArrayList<Posts> arrayList;
    PostAdaptor(ArrayList<Posts> arrayList){

        this.arrayList=arrayList;
    }

    @NonNull
    @Override
    public PostAdaptor.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.template,parent,false);
        return new PostAdaptor.viewholder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull PostAdaptor.viewholder holder, int position) {
        Posts posts=arrayList.get(position);
        holder.post.setImageResource(posts.getImgid());
        holder.postbio.setText(posts.getName());
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {
        public ImageView post;
        public TextView postbio;
        public viewholder(@NonNull View itemView) {
            super(itemView);
            post=itemView.findViewById(R.id.img);
            postbio=itemView.findViewById(R.id.posttxt);
        }
    }
}

