
package com.hamida.compscitrail.services;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FieldValue;

import java.util.HashMap;
import java.util.Map;

public class FirebaseAuthService {

    private final FirebaseAuth auth;
    private final FirebaseFirestore db;

    public FirebaseAuthService() {
        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();
    }

    public void registerTeacher(
            String name,
            String email,
            String password,
            RegistrationCallback callback) {

        auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {

                    if (!task.isSuccessful()) {
                        callback.onFailure(
                                task.getException().getMessage()
                        );
                        return;
                    }

                    String uid = auth.getCurrentUser().getUid();

                    Map<String, Object> user = new HashMap<>();
                    user.put("name", name);
                    user.put("email", email);
                    user.put("role", "teacher");
                    user.put("status", "active");
                    user.put("createdAt", FieldValue.serverTimestamp());

                    db.collection("users")
                            .document(uid)
                            .set(user)
                            .addOnSuccessListener(unused ->
                                    callback.onSuccess()
                            )
                            .addOnFailureListener(error -> {
                                auth.getCurrentUser().delete();
                                callback.onFailure(
                                        "Profile creation failed: "
                                                + error.getMessage()
                                );
                            });
                });
    }

    public interface RegistrationCallback {
        void onSuccess();
        void onFailure(String error);
    }
}
