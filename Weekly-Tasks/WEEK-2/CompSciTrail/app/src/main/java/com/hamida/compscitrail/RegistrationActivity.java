
package com.hamida.compscitrail;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.hamida.compscitrail.services.FirebaseAuthService;

public class RegistrationActivity extends AppCompatActivity {

    EditText edtName, edtEmail, edtPassword, edtConfirmPassword;
    Button btnRegister;
    TextView txtLogin;

    FirebaseAuthService authService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword);

        btnRegister = findViewById(R.id.btnRegister);
        txtLogin = findViewById(R.id.txtLogin);

        authService = new FirebaseAuthService();

        btnRegister.setOnClickListener(v -> registerTeacher());

        txtLogin.setOnClickListener(v -> finish());
    }

    private void registerTeacher() {

        String name = edtName.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();
        String password = edtPassword.getText().toString();
        String confirmPassword =
                edtConfirmPassword.getText().toString();

        // Name validation
        if (name.isEmpty()) {
            edtName.setError("Enter your full name");
            edtName.requestFocus();
            return;
        }

        // Email validation
        if (email.isEmpty() ||
                !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            edtEmail.setError("Enter a valid email address");
            edtEmail.requestFocus();
            return;
        }

        // Password validation
        if (password.length() < 6) {
            edtPassword.setError(
                    "Password must contain at least 6 characters");
            edtPassword.requestFocus();
            return;
        }

        // Confirm password validation
        if (!password.equals(confirmPassword)) {
            edtConfirmPassword.setError("Passwords do not match");
            edtConfirmPassword.requestFocus();
            return;
        }

        // Start Firebase registration
        btnRegister.setEnabled(false);
        btnRegister.setText("Creating Account...");

        authService.registerTeacher(
                name,
                email,
                password,
                new FirebaseAuthService.RegistrationCallback() {

                    @Override
                    public void onSuccess() {

                        // Registration automatically signs in the user.
                        // Sign out so they can log in normally.
                        FirebaseAuth.getInstance().signOut();

                        Toast.makeText(
                                RegistrationActivity.this,
                                "Teacher account created successfully!",
                                Toast.LENGTH_LONG
                        ).show();

                        Intent intent = new Intent(
                                RegistrationActivity.this,
                                LoginActivity.class
                        );

                        startActivity(intent);
                        finish();
                    }

                    @Override
                    public void onFailure(String error) {

                        btnRegister.setEnabled(true);
                        btnRegister.setText("Register");

                        Toast.makeText(
                                RegistrationActivity.this,
                                error,
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );
    }
}
