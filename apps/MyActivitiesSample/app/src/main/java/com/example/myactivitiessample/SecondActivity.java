package com.example.myactivitiessample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        Intent i=getIntent();
        String g=i.getStringExtra("FullName");
        Toast t=Toast.makeText(this, g+", Thanks for using this App!", Toast.LENGTH_LONG);
        t.show();

    }

    public void BackToHarold(View v)
    {
        Intent intent=new Intent(SecondActivity.this, MainActivity.class);
        startActivity(intent);

    }
}