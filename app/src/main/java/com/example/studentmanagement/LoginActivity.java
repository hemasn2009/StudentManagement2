package com.example.studentmanagement;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etPin;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etPin = findViewById(R.id.etPin);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {

            String pin = etPin.getText().toString().trim();

            if (pin.isEmpty()) {
                etPin.setError("Enter PIN");
                return;
            }

            Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
            intent.putExtra("pin", pin);
            startActivity(intent);
            finish(); // Optional: prevents returning to LoginActivity
        });
    }
}