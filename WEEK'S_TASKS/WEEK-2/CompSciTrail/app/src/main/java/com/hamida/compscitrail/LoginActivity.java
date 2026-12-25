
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
import com.google.firebase.firestore.FirebaseFirestore;

public class LoginActivity extends AppCompatActivity {

    EditText edtEmail, edtPassword;
    Button btnLogin;
    TextView txtForgotPassword, txtRegister;

    FirebaseAuth auth;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);

        btnLogin = findViewById(R.id.btnLogin);
        txtForgotPassword = findViewById(R.id.txtForgotPassword);
        txtRegister = findViewById(R.id.txtRegister);

        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        btnLogin.setOnClickListener(v -> login());

        txtRegister.setOnClickListener(v -> {
            startActivity(new Intent(
                    LoginActivity.this,
                    RegistrationActivity.class
            ));
        });

        txtForgotPassword.setOnClickListener(v -> {
            startActivity(new Intent(
                    LoginActivity.this,
                    PasswordResetActivity.class
            ));
        });
    }

    private void login() {

        String email = edtEmail.getText().toString().trim();
        String password = edtPassword.getText().toString();

        if (email.isEmpty() ||
                !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

            edtEmail.setError("Enter a valid email address");
            edtEmail.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            edtPassword.setError("Enter your password");
            edtPassword.requestFocus();
            return;
        }

        btnLogin.setEnabled(false);
        btnLogin.setText("Signing In...");

        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {

                    if (!task.isSuccessful()) {
                        showLoginError(
                                task.getException() != null
                                        ? task.getException().getMessage()
                                        : "Login failed"
                        );
                        return;
                    }

                    if (auth.getCurrentUser() == null) {
                        showLoginError("Unable to retrieve user account.");
                        return;
                    }

                    String uid = auth.getCurrentUser().getUid();

                    checkUserProfile(uid);
                });
    }

    private void checkUserProfile(String uid) {

        db.collection("users")
                .document(uid)
                .get()
                .addOnSuccessListener(document -> {

                    if (!document.exists()) {
                        auth.signOut();
                        showLoginError(
                                "User profile not found. Contact administrator."
                        );
                        return;
                    }

                    String status = document.getString("status");
                    String role = document.getString("role");

                    if (!"active".equals(status)) {
                        auth.signOut();
                        showLoginError(
                                "Your account is disabled. Contact administrator."
                        );
                        return;
                    }

                    if (role == null) {
                        auth.signOut();
                        showLoginError("User role is missing.");
                        return;
                    }

                    openDashboard(role);
                })
                .addOnFailureListener(error -> {

                    auth.signOut();

                    showLoginError(
                            "Unable to verify account. Check your internet connection."
                    );
                });
    }

    private void openDashboard(String role) {

        Intent intent;

        switch (role.toLowerCase()) {

            case "admin":
                intent = new Intent(
                        LoginActivity.this,
                        AdminDashboardActivity.class
                );
                break;

            case "teacher":
                intent = new Intent(
                        LoginActivity.this,
                        TeacherDashboardActivity.class
                );
                break;

            case "pupil":
                intent = new Intent(
                        LoginActivity.this,
                        PupilDashboardActivity.class
                );
                break;

            default:
                auth.signOut();
                showLoginError("Invalid user role.");
                return;
        }

        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK |
                        Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        startActivity(intent);
        finish();
    }

    private void showLoginError(String message) {

        btnLogin.setEnabled(true);
        btnLogin.setText("Login");

        Toast.makeText(
                LoginActivity.this,
                message,
                Toast.LENGTH_LONG
        ).show();
    }
}
