package com.example.gpa_calculator;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class cgpa extends AppCompatActivity {
    LinearLayout semesterList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cgpa);

        semesterList = findViewById(R.id.semesterList);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.cgpaLayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void removeBtn(View view) {
        Toast.makeText(cgpa.this, "Cannot delete default row!", Toast.LENGTH_SHORT).show();
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    public void addNewRow(View view) {
        LinearLayout newRow = new LinearLayout(this);
        newRow.setOrientation(LinearLayout.HORIZONTAL);
        newRow.setPadding(dp(8), dp(8), dp(8), dp(8));
        newRow.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));
//          // SEMESTER EditText
        EditText semesterInput = new EditText(this);
        LinearLayout.LayoutParams semParams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1);
        semesterInput.setLayoutParams(semParams);
        semesterInput.setId(R.id.semesterInput);
        semesterInput.setHint("1");
        semesterInput.setInputType(InputType.TYPE_CLASS_NUMBER);
        semesterInput.setBackground(getDrawable(R.drawable.border));
        semesterInput.setTextColor(getColor(R.color.transparentGreen));
        semesterInput.setTextSize(14);
        semesterInput.setPadding(dp(8), dp(8), dp(8), dp(8));
        semesterInput.setTypeface(null, android.graphics.Typeface.BOLD);
//
        //GPA EditText
        EditText gpaInput = new EditText(this);
        gpaInput.setId(R.id.gpaInput);
        gpaInput.setHint("4.00");
        LinearLayout.LayoutParams gpaParams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1);
        gpaParams.setMarginStart(dp(10));
        gpaInput.setLayoutParams(gpaParams);
        gpaInput.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        gpaInput.setBackground(getDrawable(R.drawable.border));
        gpaInput.setTextColor(getColor(R.color.transparentGreen));
        gpaInput.setTextSize(14);
        gpaInput.setPadding(dp(8), dp(8), dp(8), dp(8));
        gpaInput.setTypeface(null, android.graphics.Typeface.BOLD);

        // Create Remove Button
        MaterialButton removeBtn = new MaterialButton(this);
        LinearLayout.LayoutParams btnParams = new LinearLayout.LayoutParams(dp(60), dp(48));
        btnParams.setMarginStart(dp(10));
        removeBtn.setLayoutParams(btnParams);
        removeBtn.setText("x");
        removeBtn.setTextSize(16);
        removeBtn.setTextColor(getColor(R.color.aquaWhite));
        removeBtn.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.red)));
        removeBtn.setCornerRadius(dp(20)); // optional: to adjust roundness
        removeBtn.setElevation(dp(4));

        // Remove the row when button clicked
        removeBtn.setOnClickListener(v -> semesterList.removeView(newRow));

        // Add all views to newRow
        newRow.addView(semesterInput);
        newRow.addView(gpaInput);
        newRow.addView(removeBtn);

        // Add newRow to main layout (semesterList)
        semesterList.addView(newRow);
    }
    // Convert dp to px
    private int dp( int value){
        return (int) (value * getResources().getDisplayMetrics().density);
    }
    public void calculateCgpa(View view) {
        ArrayList<String> semesters = new ArrayList<>();
        ArrayList<String> gpas = new ArrayList<>();
        int totalSemesters = 0;
        float totalGpa = 0;

        for (int i = 0; i < semesterList.getChildCount(); i++) {
            LinearLayout row = (LinearLayout) semesterList.getChildAt(i);
            EditText semesterInput = row.findViewById(R.id.semesterInput);
            EditText gpaInput = row.findViewById(R.id.gpaInput);

            if (semesterInput != null && gpaInput != null) {
                String semStr = semesterInput.getText().toString().trim();
                String gpaStr = gpaInput.getText().toString().trim();

                if (!semStr.isEmpty() && !gpaStr.isEmpty()) {
                    try {
                        float gpa = Float.parseFloat(gpaStr);
                        if (gpa < 0 || gpa > 4) {
                            Toast.makeText(this, "GPA must be between 0.0 and 4.0", Toast.LENGTH_SHORT).show();
                            return;
                        }
                        totalGpa += gpa;
                        totalSemesters++;
                        semesters.add(semStr);
                        gpas.add(gpaStr);
                    }
                    catch (Exception e) {
                        Toast.makeText(this, "Invalid GPA input!", Toast.LENGTH_SHORT).show();
                        return;
                    }
                }
            }
        }
        if (totalSemesters == 0) {
            Toast.makeText(this, "Enter at least one GPA!", Toast.LENGTH_SHORT).show();
            return;
        }
        float cgpaValue = totalGpa / totalSemesters;
        //result Activity
        Intent intent = new Intent(this, cgpaResult.class);
        intent.putStringArrayListExtra("semesters", semesters);
        intent.putStringArrayListExtra("gpas", gpas);
        intent.putExtra("cgpa", cgpaValue);
        startActivity(intent);
    }

}