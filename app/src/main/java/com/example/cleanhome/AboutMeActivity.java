package com.example.cleanhome;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AboutMeActivity extends AppCompatActivity {

    TextView textViewUsername;
    EditText editTextEmail, editTextContact, editTextWorkExperience;
    Button buttonUpdate, buttonDelete;
    MainDB dbh;
    String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_me);

        dbh = new MainDB(this);
        username = getIntent().getStringExtra("user");

        if (username == null || username.isEmpty()) {
            // Redirect to LoginActivity if username is not found
            Toast.makeText(this, "User not found. Please log in again.", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
            finish();
            return; // Exit the method to prevent further execution
        }

        // Initialize views
        textViewUsername = findViewById(R.id.textViewUsername);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextContact = findViewById(R.id.editTextContact);
        editTextWorkExperience = findViewById(R.id.editTextWorkExperience);
        buttonUpdate = findViewById(R.id.buttonUpdate);
        buttonDelete = findViewById(R.id.buttonDelete);

        // Load user details
        loadUserDetails();

        // Set up the update button
        buttonUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateUserDetails();
            }
        });

        // Set up the delete button
        buttonDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteUserAccount();
            }
        });
    }

    private void loadUserDetails() {
        try {
            Cursor cursor = dbh.viewUserDetails(username);
            if (cursor.moveToFirst()) {
                String email = cursor.getString(0);
                String contactNumber = cursor.getString(1);
                String workExperience = cursor.getString(2);

                textViewUsername.setText(username);
                editTextEmail.setText(email);
                editTextContact.setText(contactNumber);

                // Show work experience field only for Cleaner
                if (dbh.viewUserType(username).getString(4).equals("Cleaner")) {
                    editTextWorkExperience.setVisibility(View.VISIBLE);
                    editTextWorkExperience.setText(workExperience);
                }
            } else {
                Toast.makeText(this, "User details not found.", Toast.LENGTH_SHORT).show();
            }
            cursor.close();
        } catch (Exception e) {
            Toast.makeText(this, "Error loading user details.", Toast.LENGTH_SHORT).show();
            Log.e("AboutMeActivity", "Error loading user details: " + e.getMessage());
        }
    }

    private void updateUserDetails() {
        String email = editTextEmail.getText().toString().trim();
        String contactNumber = editTextContact.getText().toString().trim();
        String workExperience = editTextWorkExperience.getText().toString().trim();

        if (email.isEmpty() || contactNumber.isEmpty()) {
            Toast.makeText(this, "Email and Contact Number cannot be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean isUpdated = dbh.updateUserDetails(username, email, contactNumber, workExperience);
        if (isUpdated) {
            Toast.makeText(this, "Details updated successfully", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Failed to update details", Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteUserAccount() {
        boolean isDeleted = dbh.deleteUser(username);
        if (isDeleted) {
            Toast.makeText(this, "Account deleted successfully", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Failed to delete account", Toast.LENGTH_SHORT).show();
        }
    }
}