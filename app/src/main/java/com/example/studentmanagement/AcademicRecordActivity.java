package com.example.studentmanagement;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AcademicRecordActivity extends AppCompatActivity {

    TextView tvYear, tvSemester, tvCgpa,
            tvSgpa, tvAttendance, tvBacklogs;

    Button btnDownload;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_academic_record);

        tvYear = findViewById(R.id.tvYear);
        tvSemester = findViewById(R.id.tvSemester);
        tvCgpa = findViewById(R.id.tvCgpa);
        tvSgpa = findViewById(R.id.tvSgpa);
        tvAttendance = findViewById(R.id.tvAttendance);
        tvBacklogs = findViewById(R.id.tvBacklogs);

        btnDownload = findViewById(R.id.btnDownload);

        // Sample Data
        tvYear.setText("II Year");
        tvSemester.setText("IV");
        tvCgpa.setText("9.10");
        tvSgpa.setText("9.25");
        tvAttendance.setText("95%");
        tvBacklogs.setText("0");

        btnDownload.setOnClickListener(v -> {
            // Firebase/PDF integration later
        });
    }
}