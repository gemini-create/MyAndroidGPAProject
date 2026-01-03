package com.example.gpa_calculator;

import android.os.Bundle;
import android.view.Gravity;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class gpaResult extends AppCompatActivity {
    GridLayout tableLayout;
    TextView gpaText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_gpa_result);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.gpaResult), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tableLayout = findViewById(R.id.tableLayout);
        gpaText = findViewById(R.id.gpaText);

        // Getting  data from intent
        ArrayList<String> courses = getIntent().getStringArrayListExtra("courses");
        ArrayList<String> oMarks = getIntent().getStringArrayListExtra("oMarks");
        ArrayList<String> mMarks = getIntent().getStringArrayListExtra("maxMarks");
        ArrayList<String> credit = getIntent().getStringArrayListExtra("credit");
        double gpa = getIntent().getDoubleExtra("gpa", 0);

        // Showing CGPA
        gpaText.setText("Your GPA: " + String.format("%.2f", gpa));
        // Adding rows dynamically
        if (courses != null && oMarks != null && credit != null) {
            for (int i = 0; i < courses.size(); i++) {
                // course #
                TextView num = new TextView(this);
                num.setText(String.valueOf(i + 1));
                num.setGravity(Gravity.CENTER);
                GridLayout.LayoutParams paramsNum = new GridLayout.LayoutParams();
                paramsNum.rowSpec = GridLayout.spec(i + 1); // next row
                paramsNum.columnSpec = GridLayout.spec(0);
                paramsNum.setMargins(dp(4), dp(4),dp(4),dp(4));
                num.setLayoutParams(paramsNum);

                // course name
                TextView cText = new TextView(this);
                cText.setText(courses.get(i));
                cText.setGravity(Gravity.CENTER);
                GridLayout.LayoutParams paramsC = new GridLayout.LayoutParams();
                paramsC.rowSpec = GridLayout.spec(i + 1);
                paramsC.columnSpec = GridLayout.spec(1);
                paramsC.setMargins(dp(4), dp(4),dp(4),dp(4));
                cText.setLayoutParams(paramsC);

                // obt marks
                TextView obtainedMarks = new TextView(this);
                obtainedMarks.setText(oMarks.get(i));
                obtainedMarks.setGravity(Gravity.CENTER);
                GridLayout.LayoutParams paramsObtain = new GridLayout.LayoutParams();
                paramsObtain.rowSpec = GridLayout.spec(i + 1);
                paramsObtain.columnSpec = GridLayout.spec(2);
                paramsObtain.setMargins(dp(4), dp(4),dp(4),dp(4));
                obtainedMarks.setLayoutParams(paramsObtain);

                // max marks
                TextView maxMarks = new TextView(this);
                maxMarks.setText(mMarks.get(i));
                maxMarks.setGravity(Gravity.CENTER);
                GridLayout.LayoutParams paramsMax = new GridLayout.LayoutParams();
                paramsMax.rowSpec = GridLayout.spec(i + 1);
                paramsMax.columnSpec = GridLayout.spec(3);
                paramsMax.setMargins(dp(4), dp(4),dp(4),dp(4));
                maxMarks.setLayoutParams(paramsMax);

                // credit
                TextView creditH = new TextView(this);
                creditH.setText(credit.get(i));
                creditH.setGravity(Gravity.CENTER);
                GridLayout.LayoutParams paramsCredit = new GridLayout.LayoutParams();
                paramsCredit.rowSpec = GridLayout.spec(i + 1);
                paramsCredit.columnSpec = GridLayout.spec(4);
                paramsCredit.setMargins(dp(4), dp(4),dp(4),dp(4));
                creditH.setLayoutParams(paramsCredit);

                tableLayout.addView(num);
                tableLayout.addView(cText);
                tableLayout.addView(obtainedMarks);
                tableLayout.addView(maxMarks);
                tableLayout.addView(creditH);
            }
            // Show Thank You popup
            Toast.makeText(this, "Thank you for visiting Arid GradePoint!", Toast.LENGTH_LONG).show();
        }
    }
    private int dp( int value){
        return (int) (value * getResources().getDisplayMetrics().density);
    }

}
