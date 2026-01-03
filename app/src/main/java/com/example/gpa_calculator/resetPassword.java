package com.example.gpa_calculator;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.checkbox.MaterialCheckBox;

public class resetPassword extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reset_password);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.resetPassword), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText newPassword = findViewById(R.id.newPassword);
        EditText confirmPassword = findViewById(R.id.confirmPassword);
        Button submitButton = findViewById(R.id.submitBtn);
        MaterialCheckBox showPassword = findViewById(R.id.showPassword);
        userAdapter uAdapter = new userAdapter(this);
        String userEmail;

        // Get the email from Intent (passed from ForgetPassword activity)
        userEmail = getIntent().getStringExtra("email");
        if(userEmail == null || userEmail.isEmpty()){
            Toast.makeText(this, "Error: No email provided!", Toast.LENGTH_SHORT).show();
            finish();
        }

        submitButton.setOnClickListener(v -> {
            String newP = newPassword.getText().toString().trim();
            String confirmP = confirmPassword.getText().toString().trim();

            if (newP.isEmpty() || confirmP.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            }
            else if (newP.length() < 8) {
                Toast.makeText(resetPassword.this, "Password should be at least 8 characters long", Toast.LENGTH_SHORT).show();
            }
            else if (newP.length() > 12) {
                Toast.makeText(resetPassword.this, "Password should not exceed 12 characters", Toast.LENGTH_SHORT).show();
            }
            else if (!newP.equals(confirmP)) {
                Toast.makeText(resetPassword.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            }
            else {
                uAdapter.updatePassword(userEmail,newP);
                Toast.makeText(this, "Password successfully reset!", Toast.LENGTH_SHORT).show();

                // Redirect back to login
                Intent intent = new Intent(this,login.class);
                startActivity(intent);
                finish();
            }
        });

        showPassword.setOnCheckedChangeListener((button, isChecked) -> {
            if (isChecked) {
                newPassword.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                confirmPassword.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            } else {
                newPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                confirmPassword.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            }
            // Keep cursor at the end
            newPassword.setSelection(newPassword.getText().length());
            confirmPassword.setSelection(confirmPassword.getText().length());
        });
    }
}