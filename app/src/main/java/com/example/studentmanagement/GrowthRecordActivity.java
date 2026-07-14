package com.example.studentmanagement;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class GrowthRecordActivity extends AppCompatActivity {

    TextView tvAcademicGrowth,
            tvSkill,
            tvProgramming,
            tvLearning,
            tvAchievements,
            tvRating;

    Button btnViewReport;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_growth_record);

        tvAcademicGrowth = findViewById(R.id.tvAcademicGrowth);
        tvSkill = findViewById(R.id.tvSkill);
        tvProgramming = findViewById(R.id.tvProgramming);
        tvLearning = findViewById(R.id.tvLearning);
        tvAchievements = findViewById(R.id.tvAchievements);
        tvRating = findViewById(R.id.tvRating);

        btnViewReport = findViewById(R.id.btnViewReport);

        // Sample Data
        tvAcademicGrowth.setText("92%");
        tvSkill.setText("88%");
        tvProgramming.setText("Advanced");
        tvLearning.setText("Excellent");
        tvAchievements.setText("12");
        tvRating.setText("4.8 / 5");

        btnViewReport.setOnClickListener(v ->
                Toast.makeText(
                        GrowthRecordActivity.this,
                        "Detailed Report Coming Soon...",
                        Toast.LENGTH_SHORT
                ).show()
        );
    }
}