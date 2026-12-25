
package com.hamida.compscitrail;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class ProfileActivity extends AppCompatActivity {

    EditText edtProfileName, edtProfileEmail;
    Button btnUpdateProfile;

    FirebaseAuth auth;
    FirebaseFirestore db;

    String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        edtProfileName = findViewById(R.id.edtProfileName);
        edtProfileEmail = findViewById(R.id.edtProfileEmail);
        btnUpdateProfile = findViewById(R.id.btnUpdateProfile);

        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        if (auth.getCurrentUser() == null) {
            Toast.makeText(this,
                    "Please login first",
                    Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        userId = auth.getCurrentUser().getUid();

        // Email is displayed but cannot be edited here.
        edtProfileEmail.setEnabled(false);

        loadProfile();

        btnUpdateProfile.setOnClickListener(v -> updateProfile());
    }

    private void loadProfile() {

        db.collection("users")
                .document(userId)
                .get()
                .addOnSuccessListener(document -> {

                    if (document.exists()) {

                        String name = document.getString("name");
                        String email = document.getString("email");

                        edtProfileName.setText(name);
                        edtProfileEmail.setText(email);

                    } else {
                        Toast.makeText(this,
                                "Profile not found",
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(error ->
                        Toast.makeText(this,
                                "Unable to load profile",
                                Toast.LENGTH_SHORT).show()
                );
    }

    private void updateProfile() {

        String name = edtProfileName.getText().toString().trim();

        if (name.isEmpty()) {
            edtProfileName.setError("Enter your full name");
            edtProfileName.requestFocus();
            return;
        }

        btnUpdateProfile.setEnabled(false);
        btnUpdateProfile.setText("Updating...");

        db.collection("users")
                .document(userId)
                .update("name", name)
                .addOnSuccessListener(unused -> {

                    btnUpdateProfile.setEnabled(true);
                    btnUpdateProfile.setText("Update Profile");

                    Toast.makeText(this,
                            "Profile updated successfully!",
                            Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(error -> {

                    btnUpdateProfile.setEnabled(true);
                    btnUpdateProfile.setText("Update Profile");

                    Toast.makeText(this,
                            "Unable to update profile: "
                                    + error.getMessage(),
                            Toast.LENGTH_LONG).show();
                });
    }
}
