package com.example.lab3retry;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText milesPerGallon;

    EditText gasPrice;

    Spinner spd;

    Travel trip;

    TextView distance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        spd=findViewById(R.id.spinnerDestination);
        distance=findViewById(R.id.city);
        milesPerGallon=findViewById(R.id.mpgNum);
        gasPrice=findViewById(R.id.gasNum);

        spd.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                int index=spd.getSelectedItemPosition();
                switch (index)
                {
                    case 0:
                        distance.setText("700.8");
                        break;

                    case 1:
                        distance.setText("1380.6");
                        break;
                    case 2:
                        distance.setText("790.2");
                        break;
                    case 3:
                        distance.setText("2014.8");
                        break;
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    public void Calculate (View v)

    {


        double dist=Double.parseDouble(distance.getText().toString());
        double mpg=Double.parseDouble(milesPerGallon.getText().toString());
        double price=Double.parseDouble(gasPrice.getText().toString());


if (price >7.50)
        {
            Toast.makeText(this, " $7.50 is highest price for Gas in the US today." +
                    "Please enter a valid number", Toast.LENGTH_SHORT).show();
            return;
        }

        trip = new Travel();
        trip.CalcExp(dist,mpg,price);
        double calculatedCost = trip.getExp();

        Intent intent=new Intent(MainActivity.this, ResultActivity.class);
        intent.putExtra("Cost_Label", calculatedCost);
        startActivity(intent);
    }
}