package com.example.midtermapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;


public class SecondActivity extends AppCompatActivity {
// variables are defined below to be pulled from the SecondActivity.xml file
    Spinner spinner;

    ImageButton imageB;

    EditText num1;

    EditText num2;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculations);

        // variables are defined below to be pulled from the SecondActivity.xml file
        spinner = findViewById(R.id.spinner);
        imageB = findViewById(R.id.imageButton);
        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);

        // The code below enables the spinner object to basically be attached to the ImageButton and
        // will change the buttons image based on its selection.
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                switch (position) {
                    case 0:
                        imageB.setImageResource(R.drawable.multiplication);
                        break;

                    case 1:
                        imageB.setImageResource(R.drawable.division);
                        break;

                    case 2:
                        imageB.setImageResource(R.drawable.substraction);
                        break;

                    case 3:
                        imageB.setImageResource(R.drawable.plus);
                        break;


                }
            }

           // second Selected Listener method needed to fulfill Java interface requirements
           @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }

        });


    }
    // Calculate method that takes the EditText entries from the activity_Calculation.xml and allows them to be calculated
    // in accordance with what from or arithmetic is chosen in the spinner options
    public void Calculate(View v) {
        // takes numbers from Edit text and converts into doubles
        double n1 = Double.parseDouble(num1.getText().toString());
        double n2 = Double.parseDouble(num2.getText().toString());

        // creates a new instance of the calc class initializing the result variable to 0, which will change in accordance
        // to mathematical selections from the spinner options
        Calc myCalc = new Calc(n1, n2);
        double result = 0;

        int position = spinner.getSelectedItemPosition();
        if (position == 0) {
            result = myCalc.Multiplication();
        } else if (position == 1) {
            result = myCalc.Division();
        } else if (position == 2) {
            result = myCalc.Subtraction();
        } else if (position == 3) {
            result = myCalc.Addition();
        }

        // Intent created to go from 2nd screen to 3rd screen, while also passing the result of the
        // calculations in a dedicated field on the 3rd screen
        Intent intent = new Intent(SecondActivity.this, Result.class);
        intent.putExtra("Answer_Display", result);
        startActivity(intent);
    }
    // This is the class that performs the math in each spinner selection.
    public class Calc {
        double a;
        double b;

        Calc(double x, double y) {
            a = x;
            b = y;
        }

        double Addition() {
            return a + b;
        }

        double Subtraction() {
            return a - b;
        }

        double Multiplication() {
            return a * b;
        }

        double Division() {
            return a / b;
        }


    }
}
