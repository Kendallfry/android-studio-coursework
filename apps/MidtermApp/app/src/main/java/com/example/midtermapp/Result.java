package com.example.midtermapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Result extends AppCompatActivity {
    // variable for result TextView
    TextView result1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);

        // intent below receives the intent from 2nd page and the displays the result of
        // calculations done on the second page in the TextView on this page.
        Intent intent = getIntent();
        double answer = intent.getDoubleExtra("Answer_Display", 0);
        result1=findViewById(R.id.result);
        result1.setText("The Calculation Result is ==> " + String.format("%.2f", answer));
    }

    //the code below allows a button to be pressed that takes the user back to teh SecondActivity page
    public void BackToHome(View v)
    {
        Intent intent2=new Intent(Result.this, SecondActivity.class);
        startActivity(intent2);

    }
}
