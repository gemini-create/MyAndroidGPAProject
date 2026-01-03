package com.example.gpa_calculator;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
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

public class signup extends AppCompatActivity {
    EditText username,email, password, confirmPassword;
    Button signupButton;
    TextView loginLink;
    userAdapter uAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.signup), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        username = findViewById(R.id.username);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        confirmPassword = findViewById(R.id.confirmpassword);
        signupButton = findViewById(R.id.signupBtn);
        loginLink = findViewById(R.id.loginLink);
        MaterialCheckBox showPassword =findViewById(R.id.showPassword);

        uAdapter = new userAdapter(this);

        // After signup success
        signupButton.setOnClickListener(v -> {
            String user = username.getText().toString().trim();
            String pass = password.getText().toString().trim();
            String mail = email.getText().toString().trim();
            String confirmPass = confirmPassword.getText().toString().trim();

            // Validation
            if (user.isEmpty() || mail.isEmpty() || pass.isEmpty() || confirmPass.isEmpty()) {
                Toast.makeText(signup.this, "Please fill all fields!", Toast.LENGTH_SHORT).show();
                return;
            }
            if (user.isEmpty()) {
                Toast.makeText(signup.this, "You must provide a Username!", Toast.LENGTH_SHORT).show();
                return;
            }
            else {
                if (user.length() < 5) {
                    Toast.makeText(signup.this, "Username should be at least 5 characters long", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (user.length() > 10) {
                    Toast.makeText(signup.this, "Username should not exceed 10 characters", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!user.matches("^[a-zA-Z0-9_.]+$")) {
                    Toast.makeText(signup.this, "Username can only contain letters, digits [0-9], underscore (_) or period (.)",
                            Toast.LENGTH_LONG).show();
                    return;
                }

                //Email Match
                if (!mail.matches("^[a-zA-Z0-9._%+-]+@gmail\\.com$")) {
                    Toast.makeText(signup.this, "Invalid Gmail address", Toast.LENGTH_LONG).show();
                    return;
                }

                // ======= Password Validation =======
                if (pass.isEmpty()) {
                    Toast.makeText(signup.this, "You must provide a password!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (pass.length() < 8) {
                    Toast.makeText(signup.this, "Password should be at least 8 characters long", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (pass.length() > 12) {
                    Toast.makeText(signup.this, "Password should not exceed 12 characters", Toast.LENGTH_SHORT).show();
                    return;
                }

                // ======= Confirm Password =======
                if (!pass.equals(confirmPass)) {
                    Toast.makeText(signup.this, "Passwords do not match!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if(uAdapter.userAlreadyExists(user)) {
                    Toast.makeText(signup.this, "Username already exists!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Save user to database
                uAdapter.addUser(user, pass, mail);
                Toast.makeText(signup.this, "Signup Successful!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(signup.this, MainActivity.class);
                startActivity(intent);
                finish();
            };
        });

        // Already have an account? Login
        loginLink.setOnClickListener(v -> {
            Intent intent = new Intent(signup.this, login.class);
            startActivity(intent);
        });

        showPassword.setOnCheckedChangeListener((button, isChecked) -> {
            if (isChecked) {
                password.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                confirmPassword.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            } else {
                password.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                confirmPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            }

            // Keep cursor at the end
            password.setSelection(password.getText().length());
            confirmPassword.setSelection(confirmPassword.getText().length());
        });
    }
}