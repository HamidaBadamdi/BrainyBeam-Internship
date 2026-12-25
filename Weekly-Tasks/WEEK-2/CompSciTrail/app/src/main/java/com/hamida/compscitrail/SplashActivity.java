
package com.hamida.compscitrail;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class SplashActivity extends AppCompatActivity {

    FirebaseAuth auth;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        new Handler(Looper.getMainLooper()).postDelayed(
                this::checkSession, 2000
        );
    }

    private void checkSession() {

        if (auth.getCurrentUser() == null) {
            openLogin();
            return;
        }

        String uid = auth.getCurrentUser().getUid();

        db.collection("users")
                .document(uid)
                .get()
                .addOnSuccessListener(document -> {

                    if (isFinishing() || isDestroyed()) {
                        return;
                    }

                    if (!document.exists()) {
                        auth.signOut();
                        openLogin();
                        return;
                    }

                    String role = document.getString("role");
                    String status = document.getString("status");

                    if (!"active".equals(status)) {
                        auth.signOut();
                        openLoginWithMessage(
                                "Your account is disabled."
                        );
                        return;
                    }

                    openDashboard(role);
                })
                .addOnFailureListener(error -> {

                    if (isFinishing() || isDestroyed()) {
                        return;
                    }

                    auth.signOut();

                    openLoginWithMessage(
                            "Unable to verify your account. Please login again."
                    );
                });
    }

    private void openDashboard(String role) {

        Intent intent;

        if (role == null) {
            auth.signOut();
            openLoginWithMessage("User role is missing.");
            return;
        }

        switch (role.toLowerCase()) {

            case "admin":
                intent = new Intent(
                        this,
                        AdminDashboardActivity.class
                );
                break;

            case "teacher":
                intent = new Intent(
                        this,
                        TeacherDashboardActivity.class
                );
                break;

            case "pupil":
                intent = new Intent(
                        this,
                        PupilDashboardActivity.class
                );
                break;

            default:
                auth.signOut();
                openLoginWithMessage("Invalid user role.");
                return;
        }

        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK |
                        Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        startActivity(intent);
        finish();
    }

    private void openLogin() {

        Intent intent = new Intent(
                SplashActivity.this,
                LoginActivity.class
        );

        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK |
                        Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        startActivity(intent);
        finish();
    }

    private void openLoginWithMessage(String message) {

        Toast.makeText(
                this,
                message,
                Toast.LENGTH_LONG
        ).show();

        openLogin();
    }
}
