package com.example.gpa_calculator;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.checkbox.MaterialCheckBox;

public class login extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.login), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // SharedPreferences — Check if already logged in
        SharedPreferences sp = getSharedPreferences("userData",MODE_PRIVATE);
        boolean isLoggedIn = sp.getBoolean("isLoggedIn",false);

        if(isLoggedIn){
            Intent i = new Intent(this, MainActivity.class);
            startActivity(i);
            finish();
        }

        Button loginButton;
        TextView signupLink,forgetPassword;
        EditText username, password;
        MaterialCheckBox showPassword;
        userAdapter uAdapter = new userAdapter(this);

        loginButton = findViewById(R.id.loginBtn);
        signupLink = findViewById(R.id.signupLink);
        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        forgetPassword= findViewById(R.id.forgetPassword);
        showPassword = findViewById(R.id.showPassword);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String typedUser = username.getText().toString().trim();
                String typedPass = password.getText().toString().trim();

                // Empty Field Check
                if (typedUser.isEmpty() || typedPass.isEmpty()) {
                    Toast.makeText(login.this, "Please enter username & password!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Check in database
                if (uAdapter.validateUser(typedUser, typedPass)) {

                    // Save login session
                    SharedPreferences.Editor editor = sp.edit();
                    editor.putBoolean("isLoggedIn", true);
                    editor.apply();

                    Toast.makeText(login.this, "Login Successful!", Toast.LENGTH_SHORT).show();

                    // Open Home Screen
                    startActivity(new Intent(login.this, MainActivity.class));
                    finish();

                } else {
                    Toast.makeText(login.this, "Invalid Username or Password!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        //TogglePasswords
        showPassword.setOnCheckedChangeListener((button, isChecked) -> {
            if (isChecked) {
                password.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            } else {
                password.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            }
            // Keep cursor at the end
            password.setSelection(password.getText().length());
        });

        // Go to Forgot Password Screen
        forgetPassword.setOnClickListener(v -> {
            Intent intent = new Intent(login.this, forgetPassword.class);
            startActivity(intent);
        });

        // When Sign Up link clicked
        signupLink.setOnClickListener(v -> {
            Intent intent = new Intent(login.this, signup.class);
            startActivity(intent);
        });
    }
}