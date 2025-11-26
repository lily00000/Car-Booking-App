package com.example.groupproject;

import android.content.Intent;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import org.json.JSONException;
import org.json.JSONObject;

public class ProfilePage extends AppCompatActivity {
    TextView profileFullName, profileUsername, profileEmail, profilePassword, titleFullName, titleUsername;
    private static final int EDIT_PROFILE_REQUEST_CODE = 1;
    String updatedFullName, updatedUsername, updatedEmail, updatedPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_page);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            toolbar.getNavigationIcon().setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_ATOP);
        }
        toolbar.setNavigationOnClickListener(view -> {
            onBackPressed();
            Intent intent = new Intent();
            intent.putExtra("fullName", updatedFullName);
            intent.putExtra("username", updatedUsername);
            intent.putExtra("email", updatedEmail);
            intent.putExtra("password", updatedPassword);
            setResult(RESULT_OK, intent);
            finish();
        });


        // Profile
        profileFullName = findViewById(R.id.profileFullName);
        profileUsername = findViewById(R.id.profileUsername);
        profileEmail = findViewById(R.id.profileEmail);
        profilePassword = findViewById(R.id.profilePassword);
        titleFullName = findViewById(R.id.titleFullName);
        titleUsername = findViewById(R.id.titleUsername);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("userData")) {
            String userDataString = intent.getStringExtra("userData");

            if (userDataString != null && !userDataString.isEmpty()) {
                try {
                    JSONObject userData = new JSONObject(userDataString);
                    String fullName = userData.getString("fullname");
                    String username = userData.getString("username");
                    String email = userData.getString("email");
                    String password = userData.getString("password");

                    titleFullName.setText(fullName);
                    titleUsername.setText(username);
                    profileFullName.setText(fullName);
                    profileUsername.setText(username);
                    profileEmail.setText(email);
                    profilePassword.setText(password);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }


        // Edit Button
        Button editProfile = (Button) findViewById(R.id.editButton);
        editProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), EditProfilePage.class);
                intent.putExtra("fullName", profileFullName.getText().toString());
                intent.putExtra("username", profileUsername.getText().toString());
                intent.putExtra("email", profileEmail.getText().toString());
                intent.putExtra("password", profilePassword.getText().toString());
                startActivityForResult(intent, EDIT_PROFILE_REQUEST_CODE);
            }
        });


        // OK Button
        Button okButton = (Button) findViewById(R.id.okButton);
        okButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ProfilePage.this, HomePage.class);
                intent.putExtra("fullName", profileFullName.getText().toString());
                intent.putExtra("username", profileUsername.getText().toString());
                intent.putExtra("email", profileEmail.getText().toString());
                intent.putExtra("password", profilePassword.getText().toString());
                setResult(RESULT_OK, intent);
                finish();
            }
        });
    }


    // Update Profile
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == EDIT_PROFILE_REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            updatedFullName = data.getStringExtra("fullName");
            updatedUsername = data.getStringExtra("username");
            updatedEmail = data.getStringExtra("email");
            updatedPassword = data.getStringExtra("password");

            titleFullName.setText(updatedFullName);
            titleUsername.setText(updatedUsername);
            profileFullName.setText(updatedFullName);
            profileUsername.setText(updatedUsername);
            profileEmail.setText(updatedEmail);
            profilePassword.setText(updatedPassword);
        }
    }
}