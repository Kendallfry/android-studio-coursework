package com.example.seasonsapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SeasonActivity extends AppCompatActivity {
    ImageView picS;

    TextView mess;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_season);
        picS=findViewById(R.id.season);
        mess=findViewById(R.id.message);

        Intent i=getIntent();
        int picNo=Integer.parseInt(i.getStringExtra("sea"));
        int temperature=Integer.parseInt(i.getStringExtra("temp"));
        switch(picNo){

            case 0:
                picS.setImageResource(R.drawable.summer);
                break;

            case 1:
                picS.setImageResource(R.drawable.spring);
                break;

            case 2:
                picS.setImageResource(R.drawable.fall);
                break;

            case 3:
                picS.setImageResource(R.drawable.winter);
                break;

        }
        mess.setText("My Ideal Temperature is "+ temperature);


    }
}
