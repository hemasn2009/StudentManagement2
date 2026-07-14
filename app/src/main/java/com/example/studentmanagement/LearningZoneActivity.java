package com.example.studentmanagement;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LearningZoneActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_learning_zone);

        Button btnVideoClasses = findViewById(R.id.btnVideoClasses);
        Button btnStudyNotes = findViewById(R.id.btnStudyNotes);
        Button btnProgramming = findViewById(R.id.btnProgramming);
        Button btnInterview = findViewById(R.id.btnInterview);
        Button btnAssignments = findViewById(R.id.btnAssignments);
        Button btnAIChat = findViewById(R.id.btnAIChat);
        Button btnCareer = findViewById(R.id.btnCareer);
        Button btnBack = findViewById(R.id.btnBack);

        btnVideoClasses.setOnClickListener(v ->
                Toast.makeText(this, "Video Classes", Toast.LENGTH_SHORT).show());

        btnStudyNotes.setOnClickListener(v ->
                Toast.makeText(this, "Study Notes", Toast.LENGTH_SHORT).show());

        btnProgramming.setOnClickListener(v ->
                Toast.makeText(this, "Programming", Toast.LENGTH_SHORT).show());

        btnInterview.setOnClickListener(v ->
                Toast.makeText(this, "Interview Questions", Toast.LENGTH_SHORT).show());

        btnAssignments.setOnClickListener(v ->
                Toast.makeText(this, "Assignments", Toast.LENGTH_SHORT).show());

        btnAIChat.setOnClickListener(v ->
                Toast.makeText(this, "AI Chat Assistant", Toast.LENGTH_SHORT).show());

        btnCareer.setOnClickListener(v ->
                Toast.makeText(this, "Career Guidance", Toast.LENGTH_SHORT).show());

        btnBack.setOnClickListener(v -> finish());
    }
}