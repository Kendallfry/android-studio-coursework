package com.example.seasonsapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView p;

    SeekBar sb;

    Button next;
    Spinner sp;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Intent i =new Intent(this, SeasonActivity.class);
        p=findViewById(R.id.progress);
        sb=findViewById(R.id.seekBar);
        next=findViewById(R.id.nextB);
        sp=findViewById(R.id.spinner);
        next.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                int s =sp.getSelectedItemPosition();
                int t =sb.getProgress();
                i.putExtra("sea", ""+ s);
                i.putExtra("temp",""+t);
                startActivity(i);

            }
        });
        sb.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int temperature, boolean fromUser) {
                int prog;
                prog = temperature;
                p.setText(""+prog);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }
}