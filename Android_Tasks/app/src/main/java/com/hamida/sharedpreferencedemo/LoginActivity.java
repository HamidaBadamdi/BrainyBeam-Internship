
package com.hamida.sharedpreferencedemo;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import android.graphics.Color;

public class LoginActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin;
    TextView tvSignup;

    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvSignup = findViewById(R.id.tvSignup);

        sharedPreferences = getSharedPreferences(
                Constants.PREF_NAME,
                MODE_PRIVATE
        );

        btnLogin.setOnClickListener(v -> login());

        tvSignup.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, SignupActivity.class);
            startActivity(intent);
        });
    }

    private void login() {

        String enteredEmail = etEmail.getText().toString().trim();
        String enteredPassword = etPassword.getText().toString();

        if (enteredEmail.isEmpty() || enteredPassword.isEmpty()) {
            Toast.makeText(this,
                    "Please enter email and password",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // READ saved user details
        String savedEmail = sharedPreferences.getString(
                Constants.KEY_EMAIL, "");

        String savedPassword = sharedPreferences.getString(
                Constants.KEY_PASSWORD, "");

        // Check login credentials
        if (enteredEmail.equals(savedEmail)
                && enteredPassword.equals(savedPassword)) {

            Intent intent = new Intent(LoginActivity.this,
                    DashboardActivity.class);

            startActivity(intent);
            finish();

        } else {
            Toast.makeText(this,
                    "Invalid email or password",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
