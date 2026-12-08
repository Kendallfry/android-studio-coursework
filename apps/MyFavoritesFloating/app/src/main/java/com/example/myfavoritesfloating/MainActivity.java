package com.example.myfavoritesfloating;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    boolean flag=true;
    FloatingActionButton PeopleFb;

    FloatingActionButton AddFb;

    FloatingActionButton CloseFb;

    FloatingActionButton DeleteFb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        PeopleFb = findViewById(R.id.fb1);
        DeleteFb = findViewById(R.id.Deletefb);
        CloseFb = findViewById(R.id.Closefb);
        AddFb = findViewById(R.id.Addfb);
        AddFb.setVisibility(View.GONE);
        CloseFb.setVisibility(View.GONE);
        DeleteFb.setVisibility(View.GONE);
        PeopleFb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Intent i = new Intent (MainActivity.this, MySecondActivity.class);
               // startActivity(i);

                if(flag){
                    AddFb.setVisibility(View.VISIBLE);
                    CloseFb.setVisibility(View.VISIBLE);
                    DeleteFb.setVisibility(View.VISIBLE);
                    //PeopleFb.setVisibility(View.GONE);
                    //PeopleFb.setBackgroundColor();
                    //PeopleFb.setImageResource();
                    PeopleFb.setClickable(false);
                }
            }
        });

        CloseFb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                AddFb.setVisibility(View.GONE);
                CloseFb.setVisibility(View.GONE);
                DeleteFb.setVisibility(View.GONE);
                PeopleFb.setClickable(true);

            }
        });

        DeleteFb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                AddFb.setVisibility(View.GONE);
                CloseFb.setVisibility(View.GONE);
                DeleteFb.setVisibility(View.GONE);
                PeopleFb.setClickable(true);

            }
        });

        AddFb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                AddFb.setVisibility(View.GONE);
                CloseFb.setVisibility(View.GONE);
                DeleteFb.setVisibility(View.GONE);
                PeopleFb.setClickable(true);

            }
        });


    }
}