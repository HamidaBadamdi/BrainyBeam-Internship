
package com.hamida.sharedpreferencedemo;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import android.graphics.Color;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView tvWelcome;
    Button btnLogout, btnDelete;

    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvWelcome = findViewById(R.id.tvWelcome);
        btnLogout = findViewById(R.id.btnLogout);
        btnDelete = findViewById(R.id.btnDelete);

        sharedPreferences = getSharedPreferences(
                Constants.PREF_NAME,
                MODE_PRIVATE
        );


        String name = sharedPreferences.getString(
                Constants.KEY_NAME, "User");

        tvWelcome.setText("Welcome, " + name + "!");


        btnLogout.setOnClickListener(v -> showLogoutConfirmation());

        btnDelete.setOnClickListener(v -> showDeleteConfirmation());
    }


    private void showLogoutConfirmation() {

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Logout?")
                .setMessage("Are you sure you want to logout?")
                .setNegativeButton("Cancel", (d, which) -> d.dismiss())
                .setPositiveButton("Yes, Logout", (d, which) -> {
                    logout();
                })
                .create();

        dialog.setOnShowListener(v -> {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                    .setTextColor(Color.parseColor("#3154B4"));

            dialog.getButton(AlertDialog.BUTTON_NEGATIVE)
                    .setTextColor(Color.GRAY);
        });

        dialog.show();
    }

    private void showDeleteConfirmation() {

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Delete Account?")
                .setMessage("Are you sure you want to delete your account? This action cannot be undone.")
                .setNegativeButton("Cancel", (d, which) -> d.dismiss())
                .setPositiveButton("Yes, Delete", (d, which) -> {
                    deleteAccount();
                })
                .create();

        dialog.setOnShowListener(v -> {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                    .setTextColor(Color.RED);

            dialog.getButton(AlertDialog.BUTTON_NEGATIVE)
                    .setTextColor(Color.GRAY);
        });

        dialog.show();
    }


    private void logout() {

        sharedPreferences.edit().clear().apply();

        Toast.makeText(this,
                "Logged out successfully",
                Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(
                DashboardActivity.this,
                LoginActivity.class
        );

        startActivity(intent);
        finish();
    }
    private void deleteAccount() {

        sharedPreferences.edit().clear().apply();

        Toast.makeText(this,
                "Account deleted successfully",
                Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(
                DashboardActivity.this,
                SignupActivity.class
        );

        startActivity(intent);
        finish();
    }
}
