package com.example.studentmanagement;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BrainBoosterActivity extends AppCompatActivity {

    TextView tvDailyQuiz, tvQuickTest, tvProgramming,
            tvSubjectQuiz, tvHighestScore, tvAchievements;

    Button btnStartQuiz;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_brain_booster);

        tvDailyQuiz = findViewById(R.id.tvDailyQuiz);
        tvQuickTest = findViewById(R.id.tvQuickTest);
        tvProgramming = findViewById(R.id.tvProgramming);
        tvSubjectQuiz = findViewById(R.id.tvSubjectQuiz);
        tvHighestScore = findViewById(R.id.tvHighestScore);
        tvAchievements = findViewById(R.id.tvAchievements);

        btnStartQuiz = findViewById(R.id.btnStartQuiz);

        tvDailyQuiz.setText("10 Questions");
        tvQuickTest.setText("5 Minutes");
        tvProgramming.setText("Java");
        tvSubjectQuiz.setText("CSE");
        tvHighestScore.setText("98%");
        tvAchievements.setText("15 Badges");

        btnStartQuiz.setOnClickListener(v ->
                Toast.makeText(
                        BrainBoosterActivity.this,
                        "Quiz Module Coming Soon...",
                        Toast.LENGTH_SHORT
                ).show());
    }
}