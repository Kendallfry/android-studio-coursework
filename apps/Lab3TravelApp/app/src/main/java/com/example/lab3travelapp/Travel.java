package com.example.lab3travelapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Travel extends AppCompatActivity {

    private double distance1;
    private double milesPerGallon1;
    private double gasPrice1;
    private double totalCost;

    TextView totalTrip;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        Intent intent = getIntent();
        double totalCost = intent.getDoubleExtra("Cost_Label", 0);
        totalTrip=findViewById(R.id.totalCost);
        totalTrip.setText("Your Travel Expense is ==> $" + String.format("%.2f", totalCost));
        }


    public void calculateTotalCost()
    {
        if (milesPerGallon1 > 0) {
            this.totalCost = (distance1 / milesPerGallon1) * gasPrice1;
        }
    }

    public double getTotalCost()
    {
        return this.totalCost;
    }

    public void BackToHome(View v)
    {
        Intent intent2=new Intent(Travel.this, MainActivity.class);
        startActivity(intent2);

    }
}
