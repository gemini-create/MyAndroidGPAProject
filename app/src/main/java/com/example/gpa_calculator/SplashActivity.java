package com.example.gpa_calculator;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
@SuppressLint("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.splash), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        SharedPreferences sp =getSharedPreferences("userData",MODE_PRIVATE);
        boolean isLoggedIn = sp.getBoolean("isLoggedIn",false);

        //USER ALREADY LOGGED IN
        if (isLoggedIn) {
            Intent home = new Intent(SplashActivity.this, MainActivity.class);
            startActivity(home);
            finish();
        }
        //USER NOT LOGGED IN
        else {
            Intent home = new Intent(SplashActivity.this, login.class);

            ImageView logo = findViewById(R.id.logo);
            TextView tv = findViewById(R.id.appname);
            Animation anim = AnimationUtils.loadAnimation(this, R.anim.scale);
            logo.startAnimation(anim);
            tv.startAnimation(anim);

            new Handler().postDelayed(() -> {
                startActivity(home);
                finish();
            }, 2000);
        }



    }
}