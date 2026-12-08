package com.example.sqliteapp;

import android.app.AlertDialog;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText ln, fn, city, email;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ln =findViewById(R.id.lastname);
        fn =findViewById(R.id.firstname);
        city =findViewById(R.id.city);
        email =findViewById(R.id.email);
        db = openOrCreateDatabase("EmplyoyeeDB" , MODE_PRIVATE, null);
        String stmt="create table if not exists EmployeeTBL (EmpLname varchar(25), EmpFname varchar(25), EmpCity varchar (25), EmpEmail varchar(50));";
        db.execSQL(stmt);

    }

    public void  Save (View v)
    {
        String insertSQL= "insert into EmployeeTBL values('" + ln.getText() + "','" + fn.getText() + "','" +city.getText() + "','" + email.getText() + "');";
        db.execSQL(insertSQL);
        showMessage("Congradulations!" , "You Just Added a new Employee!");
        ClearText();
    }

    public void  Clear (View v)
    {
        ClearText();
    }

    public void showMessage(String title, String message)
    {
        AlertDialog.Builder mess = new AlertDialog.Builder(this);
        mess.setCancelable(true);
        mess.setTitle(title);
        mess.setMessage(message);
        mess.show();
    }

    public void ClearText()
    {
        ln.setText("");
        fn.setText("");
        city.setText("");
        email.setText("");
        ln.requestFocus();
    }
}