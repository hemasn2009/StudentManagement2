package com.example.studentmanagement;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MyCornerActivity extends AppCompatActivity {

    TextView tvName, tvStudentPin, tvBranch, tvYear, tvMobile, tvEmail, tvBlood, tvAddress;
    Button btnChangePassword, btnBackHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_corner);

        // TextViews
        tvName = findViewById(R.id.tvName);
        tvStudentPin = findViewById(R.id.tvStudentPin);
        tvBranch = findViewById(R.id.tvBranch);
        tvYear = findViewById(R.id.tvYear);
        tvMobile = findViewById(R.id.tvMobile);
        tvEmail = findViewById(R.id.tvEmail);
        tvBlood = findViewById(R.id.tvBlood);
        tvAddress = findViewById(R.id.tvAddress);

        // Buttons
        btnChangePassword = findViewById(R.id.btnChangePassword);
        btnBackHome = findViewById(R.id.btnBackHome);

        // Sample Data
        tvName.setText("Hema");
        tvStudentPin.setText("24022-CM-053");
        tvBranch.setText("Computer Engineering");
        tvYear.setText("III Year");
        tvMobile.setText("9490975102");
        tvEmail.setText("hemasn2009@gmail.com");
        tvBlood.setText("O+");
        tvAddress.setText("Kadapa");

        // Change Password
        btnChangePassword.setOnClickListener(v -> {
            Intent intent = new Intent(MyCornerActivity.this, ChangePasswordActivity.class);
            startActivity(intent);
        });

        // Back to Home
        btnBackHome.setOnClickListener(v -> finish());
    }
}