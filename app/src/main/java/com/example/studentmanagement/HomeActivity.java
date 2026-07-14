package com.example.studentmanagement;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.widget.LinearLayout;
import android.content.Intent;
import android.widget.Button;



public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        String pin = getIntent().getStringExtra("pin");

        LinearLayout cardMyCorner = findViewById(R.id.cardMyCorner);

        cardMyCorner.setOnClickListener(v -> {

            Intent intent = new Intent(HomeActivity.this, MyCornerActivity.class);
            intent.putExtra("pin", pin);
            startActivity(intent);
        });
        LinearLayout cardLearningZone = findViewById(R.id.cardLearningZone);

        cardLearningZone.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, LearningZoneActivity.class);
            startActivity(intent);
        });
        LinearLayout cardGrowthRecord = findViewById(R.id.cardGrowthRecord);

        cardGrowthRecord.setOnClickListener(v -> {

            Intent intent = new Intent(HomeActivity.this, GrowthRecordActivity.class);
            startActivity(intent);

        });
        LinearLayout cardAcademicRecord = findViewById(R.id.cardAcademicRecord);

        cardAcademicRecord.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, AcademicRecordActivity.class);
            startActivity(intent);
        });
        LinearLayout cardBrainBooster = findViewById(R.id.cardBrainBooster);

        cardBrainBooster.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, BrainBoosterActivity.class);
            startActivity(intent);
        });
        LinearLayout cardActivityModule = findViewById(R.id.cardActivityModule);

        cardActivityModule.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, ActivityModuleActivity.class);
            startActivity(intent);
        });
        LinearLayout cardLearnVault = findViewById(R.id.cardLearnVault);

        cardLearnVault.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, LearnVaultActivity.class);
            startActivity(intent);
        });
        Button btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(v -> {

            Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();

        });
    }
}