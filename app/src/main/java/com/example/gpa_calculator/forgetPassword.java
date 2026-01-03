package com.example.gpa_calculator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class forgetPassword extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_forget_password);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.forgetPassword), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText typedEmail = findViewById(R.id.email);
        Button resetButton = findViewById(R.id.resetBtn);
        userAdapter uAdapter = new userAdapter(this);

        resetButton.setOnClickListener(v -> {
            String email = typedEmail.getText().toString().trim();

            if (email.isEmpty()) {
                Toast.makeText(this, "Please enter your email", Toast.LENGTH_SHORT).show();
                return;
            }
            if(uAdapter.emailExists(email)){
                Intent intent = new Intent(this, resetPassword.class);
                intent.putExtra("email", email);
                startActivity(intent);
            }
            else {
                Toast.makeText(this, "Email not found!", Toast.LENGTH_SHORT).show();
                return;
            }
        });

    }
}