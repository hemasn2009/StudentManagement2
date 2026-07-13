package com.example.studentmanagement;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class RoleSelectionActivity extends AppCompatActivity {

    Button btnStudent, btnAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_selection);

        btnStudent = findViewById(R.id.btnStudent);
        btnAdmin = findViewById(R.id.btnAdmin);

        btnStudent.setOnClickListener(v -> {
            startActivity(new Intent(
                    RoleSelectionActivity.this,
                    LoginActivity.class));
        });

        btnAdmin.setOnClickListener(v -> {
            startActivity(new Intent(
                    RoleSelectionActivity.this,
                    AdminLoginActivity.class));
        });
    }
}