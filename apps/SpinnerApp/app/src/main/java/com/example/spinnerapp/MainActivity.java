package com.example.spinnerapp;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Spinner sp;

    TextView TextC;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        sp=findViewById(R.id.spinnerColor);
        TextC=findViewById(R.id.textColor);

        sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                int index=sp.getSelectedItemPosition();
                switch(index)
                {
                    case 0:
                        TextC.setText("Yellow");
                        TextC.setBackgroundColor(Color.parseColor("#FFFC00"));
                        break;

                    case 1:
                        TextC.setText("Blue");
                        TextC.setBackgroundColor(Color.parseColor("#0000FF"));
                        break;

                    case 2:
                        TextC.setText("Green");
                        TextC.setBackgroundColor(Color.parseColor("#51FF00"));
                        break;

                    case 3:
                        TextC.setText("Orange");
                        TextC.setBackgroundColor(Color.parseColor("#FFAA00"));

                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    public void ClickMe(View w)
    {
        int index=sp.getSelectedItemPosition();
        switch(index)
        {
            case 0:
                TextC.setText("Yellow");
                TextC.setBackgroundColor(Color.parseColor("#FFFC00"));
                break;

            case 1:
                TextC.setText("Blue");
                TextC.setBackgroundColor(Color.parseColor("#0000FF"));
                break;

            case 2:
                TextC.setText("Green");
                TextC.setBackgroundColor(Color.parseColor("#51FF00"));
                break;

            case 3:
                TextC.setText("Orange");
                TextC.setBackgroundColor(Color.parseColor("#FFAA00"));

        }

    }
}