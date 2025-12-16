package com.example.sqlitecp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    private EditText editTextEmail, editTextPassword;
    private Button buttonSignIn, buttonFP, buttonDel;
    private DatabaseHandler db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2); // Sign-In XML

        db = new DatabaseHandler(this);

        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonSignIn = findViewById(R.id.buttonSignIn);
        buttonFP = findViewById(R.id.buttonFP);
        buttonDel = findViewById(R.id.buttondel);

        // Sign-In
        buttonSignIn.setOnClickListener(v -> {
            String email = editTextEmail.getText().toString().trim();
            String password = editTextPassword.getText().toString().trim();

            if(email.isEmpty() || password.isEmpty()){
                Toast.makeText(MainActivity2.this, "Enter Email & Password", Toast.LENGTH_SHORT).show();
            } else if(db.checkUser(email, password)){
                Toast.makeText(MainActivity2.this, "Signed in successfully", Toast.LENGTH_SHORT).show();
                // TODO: Navigate to main/home activity
            } else {
                Toast.makeText(MainActivity2.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
            }
        });

        // Forgot Password
        buttonFP.setOnClickListener(v -> startActivity(new Intent(MainActivity2.this, MainActivity3.class)));

        // Delete Account
        buttonDel.setOnClickListener(v -> {
            String email = editTextEmail.getText().toString().trim();
            if(email.isEmpty()){
                Toast.makeText(MainActivity2.this, "Enter email to delete", Toast.LENGTH_SHORT).show();
            } else if(db.deleteUser(email)){
                Toast.makeText(MainActivity2.this, "Account deleted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity2.this, "Email not found", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
