
package com.hamida.compscitrail;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.hamida.compscitrail.adapters.UserAdapter;
import com.hamida.compscitrail.models.UserModel;

import java.util.ArrayList;
import java.util.List;

public class UserListActivity extends AppCompatActivity {

    EditText edtSearchUser;
    TextView txtUserCount, txtEmptyUsers;
    ProgressBar progressUsers;
    RecyclerView recyclerUsers;

    FirebaseFirestore db;

    UserAdapter userAdapter;

    List<UserModel> allUsers = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_list);

        edtSearchUser = findViewById(R.id.edtSearchUser);
        txtUserCount = findViewById(R.id.txtUserCount);
        txtEmptyUsers = findViewById(R.id.txtEmptyUsers);
        progressUsers = findViewById(R.id.progressUsers);
        recyclerUsers = findViewById(R.id.recyclerUsers);

        db = FirebaseFirestore.getInstance();

        userAdapter = new UserAdapter();

        recyclerUsers.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerUsers.setAdapter(userAdapter);

        loadUsers();

        edtSearchUser.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {

                filterUsers(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void loadUsers() {

        progressUsers.setVisibility(View.VISIBLE);
        txtEmptyUsers.setVisibility(View.GONE);
        recyclerUsers.setVisibility(View.GONE);

        db.collection("users")
                .get()
                .addOnSuccessListener(querySnapshot -> {

                    allUsers.clear();

                    for (var document : querySnapshot.getDocuments()) {

                        UserModel user =
                                document.toObject(UserModel.class);

                        if (user != null) {
                            user.setUid(document.getId());
                            allUsers.add(user);
                        }
                    }

                    progressUsers.setVisibility(View.GONE);

                    filterUsers(edtSearchUser.getText().toString());
                })
                .addOnFailureListener(error -> {

                    progressUsers.setVisibility(View.GONE);

                    Toast.makeText(
                            UserListActivity.this,
                            "Unable to load users: " + error.getMessage(),
                            Toast.LENGTH_LONG
                    ).show();

                    txtEmptyUsers.setText("Unable to load users.");
                    txtEmptyUsers.setVisibility(View.VISIBLE);
                });
    }

    private void filterUsers(String searchText) {

        List<UserModel> filteredUsers = new ArrayList<>();

        String search = searchText.toLowerCase().trim();

        for (UserModel user : allUsers) {

            String name = user.getName() == null
                    ? "" : user.getName().toLowerCase();

            String email = user.getEmail() == null
                    ? "" : user.getEmail().toLowerCase();

            if (name.contains(search) || email.contains(search)) {
                filteredUsers.add(user);
            }
        }

        userAdapter.setUsers(filteredUsers);

        txtUserCount.setText(
                "Registered Users (" + filteredUsers.size() + ")"
        );

        if (filteredUsers.isEmpty()) {
            recyclerUsers.setVisibility(View.GONE);
            txtEmptyUsers.setText("No users found.");
            txtEmptyUsers.setVisibility(View.VISIBLE);
        } else {
            recyclerUsers.setVisibility(View.VISIBLE);
            txtEmptyUsers.setVisibility(View.GONE);
        }
    }
}
