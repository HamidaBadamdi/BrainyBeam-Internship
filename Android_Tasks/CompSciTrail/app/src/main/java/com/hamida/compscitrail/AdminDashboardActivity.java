
package com.hamida.compscitrail;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class AdminDashboardActivity extends AppCompatActivity {

    Button btnViewUsers, btnSearchUsers;
    Button btnManageAccounts, btnAdminLogout;

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        auth = FirebaseAuth.getInstance();

        btnViewUsers = findViewById(R.id.btnViewUsers);
        btnSearchUsers = findViewById(R.id.btnSearchUsers);
        btnManageAccounts = findViewById(R.id.btnManageAccounts);
        btnAdminLogout = findViewById(R.id.btnAdminLogout);

        btnViewUsers.setOnClickListener(v -> {
            Intent intent = new Intent(
                    AdminDashboardActivity.this,
                    UserListActivity.class
            );

            startActivity(intent);
        });

        btnSearchUsers.setOnClickListener(v -> {
            Intent intent = new Intent(
                    AdminDashboardActivity.this,
                    UserListActivity.class
            );

            startActivity(intent);
        });

        btnManageAccounts.setOnClickListener(v -> {
            Toast.makeText(
                    this,
                    "Account Management - Coming Soon",
                    Toast.LENGTH_SHORT
            ).show();
        });

        btnAdminLogout.setOnClickListener(v -> showLogoutDialog());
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

                    // Navigate to Login and clear dashboard history
                    Intent intent = new Intent(
                            AdminDashboardActivity.this,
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
