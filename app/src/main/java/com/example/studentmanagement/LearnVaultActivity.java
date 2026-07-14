package com.example.studentmanagement;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class LearnVaultActivity extends AppCompatActivity {

    CardView cardPreviousPapers, cardLabManual, cardStudyMaterial,
            cardNotes, cardSyllabus, cardDownloads;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_learn_vault);

        cardPreviousPapers = findViewById(R.id.cardPreviousPapers);
        cardLabManual = findViewById(R.id.cardLabManual);
        cardStudyMaterial = findViewById(R.id.cardStudyMaterial);
        cardNotes = findViewById(R.id.cardNotes);
        cardSyllabus = findViewById(R.id.cardSyllabus);
        cardDownloads = findViewById(R.id.cardDownloads);

        cardPreviousPapers.setOnClickListener(v ->
                Toast.makeText(this, "Previous Papers Coming Soon", Toast.LENGTH_SHORT).show());

        cardLabManual.setOnClickListener(v ->
                Toast.makeText(this, "Lab Manuals Coming Soon", Toast.LENGTH_SHORT).show());

        cardStudyMaterial.setOnClickListener(v ->
                Toast.makeText(this, "Study Materials Coming Soon", Toast.LENGTH_SHORT).show());

        cardNotes.setOnClickListener(v ->
                Toast.makeText(this, "Class Notes Coming Soon", Toast.LENGTH_SHORT).show());

        cardSyllabus.setOnClickListener(v ->
                Toast.makeText(this, "Syllabus Coming Soon", Toast.LENGTH_SHORT).show());

        cardDownloads.setOnClickListener(v ->
                Toast.makeText(this, "Downloads Coming Soon", Toast.LENGTH_SHORT).show());
    }
}