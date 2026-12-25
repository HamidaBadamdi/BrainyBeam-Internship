
package com.hamida.compscitrail;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class TeacherDashboardActivity extends AppCompatActivity {

    Button btnMyProfile, btnMyPupils;
    Button btnLearningContent, btnLogout;

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_dashboard);

        auth = FirebaseAuth.getInstance();

        btnMyProfile = findViewById(R.id.btnMyProfile);
        btnMyPupils = findViewById(R.id.btnMyPupils);
        btnLearningContent = findViewById(R.id.btnLearningContent);
        btnLogout = findViewById(R.id.btnLogout);

        btnMyProfile.setOnClickListener(v -> {
            startActivity(new Intent(
                    TeacherDashboardActivity.this,
                    ProfileActivity.class
            ));
        });

        btnMyPupils.setOnClickListener(v -> {
            Toast.makeText(
                    this,
                    "My Pupils - Coming Soon",
                    Toast.LENGTH_SHORT
            ).show();
        });

        btnLearningContent.setOnClickListener(v -> {
            Toast.makeText(
                    this,
                    "Learning Content - Coming Soon",
                    Toast.LENGTH_SHORT
            ).show();
        });

        btnLogout.setOnClickListener(v -> showLogoutDialog());
    }

    private void showLogoutDialog() {

        new android.app.AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Logout", (dialog, which) -> {

                    // Sign out from Firebase
                    auth.signOut();

                    Toast.makeText(
                            this,
                            "Logged out successfully!",
                            Toast.LENGTH_SHORT
                    ).show();

                    // Navigate to Login and clear dashboard history
                    Intent intent = new Intent(
                            TeacherDashboardActivity.this,
                            LoginActivity.class
                    );

                    intent.setFlags(
                            Intent.FLAG_ACTIVITY_NEW_TASK |
                                    Intent.FLAG_ACTIVITY_CLEAR_TASK
                    );

                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
