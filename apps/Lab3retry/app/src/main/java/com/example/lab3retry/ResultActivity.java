package com.example.lab3retry;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView totalTrip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);
        Intent intent = getIntent();
        double totalCost = intent.getDoubleExtra("Cost_Label", 0);
        totalTrip=findViewById(R.id.totalCost);
        totalTrip.setText("Your Travel Expense is ==> $" + String.format("%.2f", totalCost));
    }

    public void BackToHome(View v)
    {
        Intent intent2=new Intent(ResultActivity.this, MainActivity.class);
        startActivity(intent2);

    }
}
