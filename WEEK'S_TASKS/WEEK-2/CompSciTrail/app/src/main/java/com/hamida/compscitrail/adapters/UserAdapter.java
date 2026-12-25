
package com.hamida.compscitrail.adapters;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import com.hamida.compscitrail.R;
import com.hamida.compscitrail.models.UserModel;

import java.util.ArrayList;
import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private final List<UserModel> userList = new ArrayList<>();

    public void setUsers(List<UserModel> users) {
        userList.clear();
        userList.addAll(users);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_user, parent, false);

        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull UserViewHolder holder,
            int position) {

        UserModel user = userList.get(position);

        holder.txtUserName.setText(
                user.getName() == null ? "Unknown" : user.getName()
        );

        holder.txtUserEmail.setText(
                user.getEmail() == null ? "Unknown" : user.getEmail()
        );

        holder.txtUserRole.setText(capitalize(user.getRole()));

        String status = user.getStatus();

        holder.txtUserStatus.setText(capitalize(status));

        boolean isActive = "active".equalsIgnoreCase(status);

        holder.txtUserStatus.setTextColor(
                isActive
                        ? android.graphics.Color.rgb(22, 131, 74)
                        : android.graphics.Color.rgb(210, 55, 55)
        );

        holder.btnChangeStatus.setText(
                isActive ? "Disable Account" : "Activate Account"
        );

        holder.btnChangeStatus.setOnClickListener(v -> {

            String currentUid = FirebaseAuth.getInstance()
                    .getUid();

            // Prevent admin from disabling their own account
            if (user.getUid() != null &&
                    user.getUid().equals(currentUid)) {

                Toast.makeText(
                        v.getContext(),
                        "You cannot change your own account status.",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            String newStatus = isActive ? "disabled" : "active";

            String message = isActive
                    ? "Are you sure you want to disable this account?"
                    : "Are you sure you want to activate this account?";

            new AlertDialog.Builder(v.getContext())
                    .setTitle("Confirm Account Status")
                    .setMessage(message)
                    .setPositiveButton("Confirm", (dialog, which) -> {

                        if (user.getUid() == null ||
                                user.getUid().isEmpty()) {

                            Toast.makeText(
                                    v.getContext(),
                                    "User ID is missing.",
                                    Toast.LENGTH_SHORT
                            ).show();

                            return;
                        }

                        holder.btnChangeStatus.setEnabled(false);

                        FirebaseFirestore.getInstance()
                                .collection("users")
                                .document(user.getUid())
                                .update("status", newStatus)
                                .addOnSuccessListener(unused -> {

                                    user.setStatus(newStatus);

                                    notifyItemChanged(holder.getBindingAdapterPosition());

                                    Toast.makeText(
                                            v.getContext(),
                                            "Account status updated.",
                                            Toast.LENGTH_SHORT
                                    ).show();
                                })
                                .addOnFailureListener(error -> {

                                    holder.btnChangeStatus.setEnabled(true);

                                    Toast.makeText(
                                            v.getContext(),
                                            "Update failed: " + error.getMessage(),
                                            Toast.LENGTH_LONG
                                    ).show();
                                });
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    private String capitalize(String value) {

        if (value == null || value.isEmpty()) {
            return "Unknown";
        }

        return value.substring(0, 1).toUpperCase()
                + value.substring(1).toLowerCase();
    }

    public static class UserViewHolder extends RecyclerView.ViewHolder {

        TextView txtUserName;
        TextView txtUserEmail;
        TextView txtUserRole;
        TextView txtUserStatus;

        Button btnChangeStatus;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);

            txtUserName = itemView.findViewById(R.id.txtUserName);
            txtUserEmail = itemView.findViewById(R.id.txtUserEmail);
            txtUserRole = itemView.findViewById(R.id.txtUserRole);
            txtUserStatus = itemView.findViewById(R.id.txtUserStatus);

            btnChangeStatus = itemView.findViewById(R.id.btnChangeStatus);
        }
    }
}
