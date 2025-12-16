package com.example.sqlitecp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity3 extends AppCompatActivity {

    private EditText editTextEmail;
    private Button buttonReset, buttonDelete;
    private DatabaseHandler db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3); // Forgot Password XML

        db = new DatabaseHandler(this);

        editTextEmail = findViewById(R.id.editTextText);
        buttonReset = findViewById(R.id.buttonReset);
        buttonDelete = findViewById(R.id.buttondel);

        // Reset password (placeholder)
        buttonReset.setOnClickListener(v -> {
            String email = editTextEmail.getText().toString().trim();
            if(email.isEmpty()){
                Toast.makeText(MainActivity3.this, "Enter email", Toast.LENGTH_SHORT).show();
            } else if(db.checkEmailExists(email)){
                Toast.makeText(MainActivity3.this, "Reset link sent to " + email, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity3.this, "Email not found", Toast.LENGTH_SHORT).show();
            }
        });

        // Delete account
        buttonDelete.setOnClickListener(v -> {
            String email = editTextEmail.getText().toString().trim();
            if(email.isEmpty()){
                Toast.makeText(MainActivity3.this, "Enter email", Toast.LENGTH_SHORT).show();
            } else if(db.deleteUser(email)){
                Toast.makeText(MainActivity3.this, "Account deleted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity3.this, "Email not found", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
