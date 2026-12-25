
package com.hamida.compscitrail;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class PasswordResetActivity extends AppCompatActivity {

    EditText edtResetEmail;
    Button btnResetPassword;
    TextView txtBackToLogin;

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_password_reset);

        edtResetEmail = findViewById(R.id.edtResetEmail);
        btnResetPassword = findViewById(R.id.btnResetPassword);
        txtBackToLogin = findViewById(R.id.txtBackToLogin);

        auth = FirebaseAuth.getInstance();

        btnResetPassword.setOnClickListener(v -> resetPassword());

        txtBackToLogin.setOnClickListener(v -> finish());
    }

    private void resetPassword() {

        String email = edtResetEmail.getText().toString().trim();

        // Email validation
        if (email.isEmpty() ||
                !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

            edtResetEmail.setError("Enter a valid email address");
            edtResetEmail.requestFocus();
            return;
        }

        btnResetPassword.setEnabled(false);
        btnResetPassword.setText("Sending...");

        // Firebase password reset
        auth.sendPasswordResetEmail(email)
                .addOnCompleteListener(task -> {

                    btnResetPassword.setEnabled(true);
                    btnResetPassword.setText("Reset Password");

                    if (task.isSuccessful()) {

                        Toast.makeText(
                                PasswordResetActivity.this,
                                "If an account exists, a reset email will be sent.",
                                Toast.LENGTH_LONG
                        ).show();

                        finish();

                    } else {

                        Toast.makeText(
                                PasswordResetActivity.this,
                                "Unable to send reset email. Please try again.",
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }
}
