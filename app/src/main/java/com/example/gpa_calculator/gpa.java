package com.example.gpa_calculator;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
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

public class gpa extends AppCompatActivity {
    LinearLayout subjectList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_gpa);

        subjectList = findViewById(R.id.subjectList);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.gpaLayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    @SuppressLint("UseCompatLoadingForDrawables")
    public void addNewRow(View view) {
        LinearLayout newRow = new LinearLayout(this);
        newRow.setOrientation(LinearLayout.HORIZONTAL);
        newRow.setPadding(dp(8),dp(8), dp(8), dp(8));
        newRow.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));

        EditText course = new EditText(this);
        LinearLayout.LayoutParams courseParams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1);
        course.setLayoutParams(courseParams);
        course.setId(R.id.course);
        course.setHint("Name");
        course.setInputType(InputType.TYPE_CLASS_TEXT);
        course.setTextSize(14);
        course.setPadding(dp(8),dp(8), dp(8), dp(8));
        course.setTextColor(getColor(R.color.transparentGreen));
        course.setBackground(getDrawable(R.drawable.border));

        EditText marksInput = new EditText(this);
        LinearLayout.LayoutParams marksParams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1);
        marksInput.setLayoutParams(marksParams);
        marksInput.setId(R.id.marksInput);
        marksInput.setHint("Marks");
        marksInput.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        marksInput.setTextSize(14);
        marksInput.setPadding(dp(8),dp(8), dp(8), dp(8));
        marksInput.setTextColor(getColor(R.color.transparentGreen));
        marksInput.setBackground(getDrawable(R.drawable.border));
        marksParams.setMarginStart(dp(10)); // small margin between EditTexts

        EditText hoursInput = new EditText(this);
        LinearLayout.LayoutParams creditParams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1);
        hoursInput.setLayoutParams(creditParams);
        hoursInput.setId(R.id.hoursInput);
        hoursInput.setHint("Credit Hours");
        hoursInput.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        hoursInput.setTextSize(14);
        hoursInput.setPadding(dp(8),dp(8), dp(8), dp(8));
        hoursInput.setTextColor(getColor(R.color.transparentGreen));
        hoursInput.setBackground(getDrawable(R.drawable.border));
        creditParams.setMarginStart(dp(10)); // small margin between EditTexts

        // Create Remove Button
         MaterialButton removeBtn = new MaterialButton(this);
        LinearLayout.LayoutParams btnParams = new LinearLayout.LayoutParams(dp(60),dp( 48));
        btnParams.setMarginStart(dp(10));
        removeBtn.setLayoutParams(btnParams);
        removeBtn.setText("x");
        removeBtn.setTextSize(16);
        removeBtn.setTextColor(getColor(R.color.aquaWhite));
        removeBtn.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.red)));
        removeBtn.setCornerRadius(dp(20));
        removeBtn.setElevation(dp(4));

        // Remove the row when button clicked
        removeBtn.setOnClickListener(v -> subjectList.removeView(newRow));

        newRow.addView(course);
        newRow.addView(marksInput);
        newRow.addView(hoursInput);
        newRow.addView(removeBtn);

        subjectList.addView(newRow);
    }
    private int getMaxMarks(int creditHours) {
        switch (creditHours) {
            case 1: return 20;
            case 2: return 40;
            case 3: return 60;
            case 4: return 80;
            case 5: return 100;
            default: return 0; // invalid credit hours
        }
    }
    public void calculateGpa(View v) {
        ArrayList<String> courses = new ArrayList<>();
        ArrayList<String> oMarks = new ArrayList<>();
        ArrayList<String> credit = new ArrayList<>();
        ArrayList<String> maxMarks = new ArrayList<>();
        double totalQP = 0;
        int totalHours = 0;
        // Initialize the main map
        java.util.Map<Integer, java.util.Map<Integer, Double>> tables = new java.util.HashMap<>();

        // 1 Credit Hour
        tables.put(1, createTable(new double[][]{
                {20,4},{19,4},{18,4},{17,4},{16,4},{15,3.67},{14,3.33},{13,3},{12,2.67},{11,2.33},{10,2},{9,1.5},{8,1}
        }));

        // 2 Credit Hours
        tables.put(2, createTable(new double[][]{
                {40,8},{39,8},{38,8},{37,8},{36,8},{35,8},{34,8},{33,8},{32,8},{31,7.67},{30,7.33},{29,7},{28,6.67},{27,6.33},{26,6},{25,5.67},{24,5.33},{23,5},{22,4.67},{21,4.33},{20,4},{19,3.5},{18,3},{17,2.5},{16,2}
        }));

        // 3 Credit Hours
        tables.put(3, createTable(new double[][]{
                {60,12},{59,12},{58,12},{57,12},{56,12},{55,12},{54,12},{53,12},{52,12},{51,12},{50,12},{49,12},{48,12},{47,11.67},{46,11.33},{45,11},{44,10.67},{43,10.33},{42,10},{41,9.67},{40,9.33},{39,9},{38,8.67},{37,8.33},{36,8},{35,7.67},{34,7.33},{33,7},{32,6.67},{31,6.33},{30,6},{29,5.5},{28,5},{27,4.5},{26,4},{25,3.5},{24,3}
        }));

        // 4 Credit Hours
        tables.put(4, createTable(new double[][]{
                {80,16},{79,16},{78,16},{77,16},{76,16},{75,16},{74,16},{73,16},{72,16},{71,16},{70,16},{69,16},{68,16},{67,16},{66,16},{65,16},{64,16},{63,15.67},{62,15.33},{61,15},{60,14.67},{59,14.33},{58,14},{57,13.67},{56,13.33},{55,13},{54,12.67},{53,12.33},{52,12},{51,11.67},{50,11.33},{49,11},{48,10.67},{47,10.33},{46,10},{45,9.67},{44,9.33},{43,9},{42,8.67},{41,8.33},{40,8},{39,7.5},{38,7},{37,6.5},{36,6},{35,5.5},{34,5},{33,4.5},{32,4}
        }));

        // 5 Credit Hours
        tables.put(5, createTable(new double[][]{
                {100,20},{99,20},{98,20},{97,20},{96,20},{95,20},{94,20},{93,20},{92,20},{91,20},{90,20},{89,20},{88,20},{87,20},{86,20},{85,20},{84,20},{83,20},{82,20},{81,20},{80,20},{79,19.67},{78,19.33},{77,19},{76,18.67},{75,18.33},{74,18},{73,17.67},{72,17.33},{71,17},{70,16.67},{69,16.33},{68,16},{67,15.67},{66,15.33},{65,15},{64,14.67},{63,14.33},{62,14},{61,13.67},{60,13.33},{59,13},{58,12.67},{57,12.33},{56,12},{55,11.67},{54,11.33},{53,11},{52,10.67},{51,10.33},{50,10},{49,9.5},{48,9},{47,8.5},{46,8},{45,7.5},{44,7},{43,6.5},{42,6},{41,5.5},{40,5}
        }));

        for (int i = 0; i < subjectList.getChildCount(); i++) {
            LinearLayout row = (LinearLayout) subjectList.getChildAt(i);
            EditText courseColumn = row.findViewById(R.id.course);
            EditText marksColumn = row.findViewById(R.id.marksInput);
            EditText hoursColumn = row.findViewById(R.id.hoursInput);

            if (courseColumn != null && marksColumn != null && hoursColumn != null) {
                String courseStr = courseColumn.getText().toString().trim();
                String marksStr = marksColumn.getText().toString().trim();
                String hoursStr = hoursColumn.getText().toString().trim();
                // Check for empty fields
              if (courseStr.isEmpty() || marksStr.isEmpty() || hoursStr.isEmpty())
              {
                Toast.makeText(this, "Please fill all fields for all courses!", Toast.LENGTH_SHORT).show();
                return; // stop here, do NOT move to next screen
              }
              else
              {
                  try {
                int hrs = Integer.parseInt(hoursStr);
                int marks = Integer.parseInt(marksStr);

                // Check marks against max
                int max = getMaxMarks(hrs);
                if (marks > max) {
                    Toast.makeText(this, "Marks for course " + courseStr + " cannot exceed " + max, Toast.LENGTH_SHORT).show();
                    return;
                }
                courses.add(courseStr);
                oMarks.add(marksStr);
                credit.add(hoursStr);
                maxMarks.add(String.valueOf(max));

                if (!tables.containsKey(hrs)) {
                    Toast.makeText(this, "Invalid credit hour for course " + courseStr, Toast.LENGTH_SHORT).show();
                    return;
                }
                Double qp = tables.get(hrs).get(marks);
                if (qp == null) {
                    Toast.makeText(this, "Invalid marks for course " + courseStr, Toast.LENGTH_SHORT).show();
                    return;
                }
                totalQP += qp;
                totalHours += hrs;
                  }
                  catch (Exception e)
                  {
                      Toast.makeText(this, "Invalid data", Toast.LENGTH_SHORT).show();
                      return;
                  }
              }
            }
        }
        // GPA Calculation
       double gpaValue = Math.floor((totalQP / totalHours) * 100) / 100.0;

       //result Activity
        Intent intent = new Intent(this, gpaResult.class);
        intent.putStringArrayListExtra("courses", courses);
        intent.putStringArrayListExtra("oMarks", oMarks);
        intent.putStringArrayListExtra("credit", credit);
        intent.putStringArrayListExtra("maxMarks", maxMarks);
        intent.putExtra("gpa", gpaValue);
        startActivity(intent);
        }
    // function to convert array data into a Map
    private java.util.Map<Integer, Double> createTable(double[][] data) {
        java.util.Map<Integer, Double> map = new java.util.HashMap<>();
        for (double[] pair : data) {
            int marks = ( int)pair[0];                   // pair[0] is the key (marks)
            double points = pair[1];                    //pair[1] is the value (points)
            map.put(marks,points);
        }
        return map;
    }
    public void removeBtn (View view){
            Toast.makeText(gpa.this, "Cannot delete default row!", Toast.LENGTH_SHORT).show();
        }
        // Convert dp to px
        private int dp ( int value){
            return (int) (value * getResources().getDisplayMetrics().density);
        }
    }
