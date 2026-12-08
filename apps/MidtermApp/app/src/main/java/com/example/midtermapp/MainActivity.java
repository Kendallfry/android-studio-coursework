package com.example.midtermapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Timer;
import java.util.TimerTask;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        //the code below creates the splash activity, that sends the display to the second activity after an 8 second duration.

        TimerTask tt=new TimerTask(){
            @Override
            public void run() {
                Intent i= new Intent(MainActivity.this, SecondActivity.class);
                startActivity(i);
            }
        };

        Timer opening=new Timer();
        opening.schedule(tt, 8000);
    }
}