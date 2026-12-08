package com.example.persistingdata;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MySecondActivity extends AppCompatActivity {

    TextView un;

    TextView pa;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_my_second);
        un=findViewById(R.id.un);
        pa=findViewById(R.id.pa);

        SharedPreferences pref =
                PreferenceManager.getDefaultSharedPreferences(this);
        String username = pref.getString("username", "n/a");
        String password = pref.getString("password", "n/a");
        un.setText("Username : "+username);
        pa.setText("Password : "+password);

    }
}