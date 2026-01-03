package com.example.gpa_calculator;

import android.os.Bundle;
import android.view.Gravity;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class cgpaResult extends AppCompatActivity {
    GridLayout tableLayout;
    TextView cgpaText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cgpa_result);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.cgpaResult), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tableLayout = findViewById(R.id.tableLayout);
        cgpaText = findViewById(R.id.cgpaText);

        // Getting  data from intent
        ArrayList<String> semesters = getIntent().getStringArrayListExtra("semesters");
        ArrayList<String> gpas = getIntent().getStringArrayListExtra("gpas");
        float cgpa = getIntent().getFloatExtra("cgpa", 0);

        // Showing CGPA
        cgpaText.setText("Your CGPA: " + String.format("%.2f", cgpa));

        // Adding rows dynamically
        if (semesters != null && gpas != null) {
//            for (int i = 0; i < semesters.size(); i++) {
//                LinearLayout row = new LinearLayout(this);
//                row.setOrientation(LinearLayout.HORIZONTAL);
//
//                TextView semesterText = new TextView(this);
//                semesterText.setText("Semester " + semesters.get(i));
//                semesterText.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1));
//
//                TextView gpaText = new TextView(this);
//                gpaText.setText(gpas.get(i));
//                gpaText.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1));
//
//                row.addView(semesterText);
//                row.addView(gpaText);
//
//                tableLayout.addView(row);
//            }
            for (int i = 0; i < semesters.size(); i++) {
                // Semester #
                TextView num = new TextView(this);
                num.setText(String.valueOf(i + 1));
                num.setGravity(Gravity.CENTER);
                GridLayout.LayoutParams paramsNum = new GridLayout.LayoutParams();
                paramsNum.rowSpec = GridLayout.spec(i + 1); // next row
                paramsNum.columnSpec = GridLayout.spec(0);
                paramsNum.setMargins(dp(8), dp(8),dp(8),dp(8));
                num.setLayoutParams(paramsNum);

                // Semester value
                TextView semText = new TextView(this);
                semText.setText(semesters.get(i));
                semText.setGravity(Gravity.CENTER);
                GridLayout.LayoutParams paramsSem = new GridLayout.LayoutParams();
                paramsSem.rowSpec = GridLayout.spec(i + 1);
                paramsSem.columnSpec = GridLayout.spec(1);
                paramsSem.setMargins(dp(8),dp(8),dp(8),dp(8));
                semText.setLayoutParams(paramsSem);

                // GPA value
                TextView gpaTextView = new TextView(this);
                gpaTextView.setText(gpas.get(i));
                gpaTextView.setGravity(Gravity.CENTER);
                GridLayout.LayoutParams paramsGpa = new GridLayout.LayoutParams();
                paramsGpa.rowSpec = GridLayout.spec(i + 1);
                paramsGpa.columnSpec = GridLayout.spec(2);
                paramsGpa.setMargins(dp(8), dp(8), dp(8), dp(8));
                gpaTextView.setLayoutParams(paramsGpa);

                tableLayout.addView(num);
                tableLayout.addView(semText);
                tableLayout.addView(gpaTextView);

                // Show Thank You popup
                Toast.makeText(this, "Thank you for visiting Arid GradePoint!", Toast.LENGTH_LONG).show();
            }

        }
    }
    private int dp( int value){
        return (int) (value * getResources().getDisplayMetrics().density);
    }
}
