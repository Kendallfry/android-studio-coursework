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

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Toast t=Toast.makeText(this,"Welcome to my Application",Toast.LENGTH_LONG);
        t.show();

    }

    public void GotoWright(View v)
    {
        Intent intent=new Intent(MainActivity.this, SecondActivity.class);
        intent.putExtra("FullName", "Kendall Fry");
        startActivity(intent);
    }
}