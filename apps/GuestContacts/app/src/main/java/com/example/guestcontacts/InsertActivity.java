package com.example.guestcontacts;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.app.AlertDialog.Builder;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class InsertActivity extends AppCompatActivity {

    EditText editLname, editFname, editPhone, editEmail;

    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_insert);
        editLname = findViewById(R.id.lname);
        editFname = findViewById(R.id.fname);
        editPhone = findViewById(R.id.phone);
        editEmail = findViewById((R.id.email));

        db =openOrCreateDatabase("ContactDB", MODE_PRIVATE, null);
        db.execSQL("create table if not exists ContactTBL(cLname VARCHAR(25), cFname VARCHAR(25), cPhone VARCHAR(25), cEmail VARCHAR(25))");
    }

    public void showMessage(String title, String message){

        Builder builder = new Builder (this);
        builder.setCancelable(true);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.show();
    }

    public void ClearText()
    {
        editLname.setText("");
        editFname.setText("");
        editPhone.setText("");
        editEmail.setText("");
        editLname.requestFocus();
    }

    public void save (View v)
    {
        if(editLname.getText().toString().trim().length()==0 || editFname.getText().toString().trim().length()==0 || editPhone.getText().toString().trim().length()==0 ||
                editEmail.getText().toString().trim().length()==0)
        {
            showMessage("ERROR !!!!!", "Please Enter All Values");
            return;
        }

        db.execSQL("Insert into ContactTBL values('"+editLname.getText()+" ', ' "+ editFname.getText()+"' , '"+editPhone.getText()+" ', ' "+ editEmail.getText()+"');)");
        showMessage("Congradulations!!!", "You just added a record");
        ClearText();
        startActivity(new Intent(InsertActivity.this, MainActivity.class));
    }
}