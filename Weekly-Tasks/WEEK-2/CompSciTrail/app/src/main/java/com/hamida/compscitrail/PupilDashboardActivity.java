
package com.hamida.compscitrail;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class PupilDashboardActivity extends AppCompatActivity {

    Button btnMyCourses, btnMyProgress;
    Button btnPupilProfile, btnPupilLogout;

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pupil_dashboard);

        auth = FirebaseAuth.getInstance();

        btnMyCourses = findViewById(R.id.btnMyCourses);
        btnMyProgress = findViewById(R.id.btnMyProgress);
        btnPupilProfile = findViewById(R.id.btnPupilProfile);
        btnPupilLogout = findViewById(R.id.btnPupilLogout);

        btnMyCourses.setOnClickListener(v -> {
            Toast.makeText(
                    this,
                    "My Courses - Coming Soon",
                    Toast.LENGTH_SHORT
            ).show();
        });

        btnMyProgress.setOnClickListener(v -> {
            Toast.makeText(
                    this,
                    "My Progress - Coming Soon",
                    Toast.LENGTH_SHORT
            ).show();
        });

        btnPupilProfile.setOnClickListener(v -> {
            startActivity(new Intent(
                    PupilDashboardActivity.this,
                    ProfileActivity.class
            ));
        });

        btnPupilLogout.setOnClickListener(v -> showLogoutDialog());
    }

    private void showLogoutDialog() {

        new android.app.AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Logout", (dialog, which) -> {

                    // Firebase sign-out
                    auth.signOut();

                    Toast.makeText(
                            this,
                            "Logged out successfully!",
                            Toast.LENGTH_SHORT
                    ).show();

                    // Clear dashboard history
                    Intent intent = new Intent(
                            PupilDashboardActivity.this,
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
