package com.example.sqlitecp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editTextName, editTextEmail, editTextPassword, editTextDate;
    private Button buttonSignUp, buttonAlready;
    private DatabaseHandler db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Sign-Up XML

        db = new DatabaseHandler(this);

        editTextName = findViewById(R.id.editTextText);
        editTextEmail = findViewById(R.id.editTextTextEmailAddress2);
        editTextPassword = findViewById(R.id.editTextTextPassword);
        editTextDate = findViewById(R.id.editTextDate);
        buttonSignUp = findViewById(R.id.button);
        buttonAlready = findViewById(R.id.button2);

        // Sign-Up
        buttonSignUp.setOnClickListener(v -> {
            String name = editTextName.getText().toString().trim();
            String email = editTextEmail.getText().toString().trim();
            String password = editTextPassword.getText().toString().trim();
            String date = editTextDate.getText().toString().trim();

            if(name.isEmpty() || email.isEmpty() || password.isEmpty() || date.isEmpty()){
                Toast.makeText(MainActivity.this, "Fill all fields", Toast.LENGTH_SHORT).show();
            } else if(db.checkEmailExists(email)){
                Toast.makeText(MainActivity.this, "Email already exists", Toast.LENGTH_SHORT).show();
            } else {
                boolean inserted = db.insertUser(name, email, password, date);
                if(inserted){
                    Toast.makeText(MainActivity.this, "Account created!", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(MainActivity.this, MainActivity2.class));
                    finish();
                } else {
                    Toast.makeText(MainActivity.this, "Error creating account", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Already have account → go to Sign-In
        buttonAlready.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, MainActivity2.class));
            finish();
        });
    }
}
