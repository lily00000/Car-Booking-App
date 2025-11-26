package com.example.groupproject;

import android.content.Intent;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class EditProfilePage extends AppCompatActivity {
    EditText editFullName, editUsername, editEmail, editPassword, editConfirmPassword;
    String fullNameUser, usernameUser, emailUser, passwordUser, confirmPasswordUser;
    private String updateURL = "http://10.0.2.2/IBM4203_GroupAssignment/HondaBookingApp/update.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile_page);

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
            intent.putExtra("fullName", fullNameUser);
            intent.putExtra("username", usernameUser);
            intent.putExtra("email", emailUser);
            intent.putExtra("password", passwordUser);
            setResult(RESULT_OK, intent);
            finish();
        });


        // Edit (Update) Profile
        editFullName = findViewById(R.id.editFullName);
        editUsername = findViewById(R.id.editUsername);
        editEmail = findViewById(R.id.editEmail);
        editPassword = findViewById(R.id.editPassword);
        editConfirmPassword = findViewById(R.id.editConfirmPassword);

        editUsername.setEnabled(false);  // Not allowed to change username

        Intent intent = getIntent();
        if (intent != null) {
            fullNameUser = intent.getStringExtra("fullName");
            usernameUser = intent.getStringExtra("username");
            emailUser = intent.getStringExtra("email");
            passwordUser = intent.getStringExtra("password");
            confirmPasswordUser = intent.getStringExtra("confirmPassword");

            editFullName.setText(fullNameUser);
            editUsername.setText(usernameUser);
            editEmail.setText(emailUser);
            editPassword.setText(passwordUser);
            editConfirmPassword.setText(confirmPasswordUser);
        }



        // Save Button (Update Profile)
        Button saveButton = (Button) findViewById(R.id.saveButton);
        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String newFullName = editFullName.getText().toString();
                String newUsername = editUsername.getText().toString();
                String newEmail = editEmail.getText().toString();
                String newPassword = editPassword.getText().toString();
                String newConfirmPassword = editConfirmPassword.getText().toString();

                if (newConfirmPassword.equals("")) {
                    editConfirmPassword.setError("Please re-enter your confirm password.");
                    editConfirmPassword.requestFocus();
                    return;
                } else if (!newPassword.equals(newConfirmPassword)) {
                    editConfirmPassword.setError("Passwords do not match.");
                    editConfirmPassword.requestFocus();
                    return;
                }

                if (newFullName.equals(fullNameUser) && newEmail.equals(emailUser) && newPassword.equals(passwordUser)) {
                    Toast.makeText(EditProfilePage.this, "No Changes Found", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent();
                    intent.putExtra("fullName", fullNameUser);
                    intent.putExtra("username", usernameUser);
                    intent.putExtra("email", emailUser);
                    intent.putExtra("password", passwordUser);
                    setResult(RESULT_OK, intent);
                    finish();
                    return;
                }

                StringRequest stringRequest = new StringRequest(Request.Method.POST, updateURL, new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        if (response.equals("Update Successful")) {
                            Toast.makeText(EditProfilePage.this, "Update Successful!", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent();
                            intent.putExtra("fullName", newFullName);
                            intent.putExtra("username", newUsername);
                            intent.putExtra("email", newEmail);
                            intent.putExtra("password", newPassword);
                            setResult(RESULT_OK, intent);
                            finish();
                        } else {
                            Toast.makeText(EditProfilePage.this, "Update Failed", Toast.LENGTH_SHORT).show();
                        }
                    }
                }, new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(EditProfilePage.this, "Error: " + error.toString(), Toast.LENGTH_SHORT).show();
                    }
                }) {
                    @Override
                    protected Map<String, String> getParams() throws AuthFailureError {
                        Map<String, String> data = new HashMap<>();
                        data.put("fullname", newFullName);
                        data.put("username", newUsername);
                        data.put("email", newEmail);
                        data.put("password", newPassword);
                        return data;
                    }
                };

                RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
                requestQueue.add(stringRequest);
            }
        });


        // Cancel Button
        Button cancelButton = (Button) findViewById(R.id.cancelButton);
        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(EditProfilePage.this, "Cancel Successful", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent();
                intent.putExtra("fullName", fullNameUser);
                intent.putExtra("username", usernameUser);
                intent.putExtra("email", emailUser);
                intent.putExtra("password", passwordUser);
                setResult(RESULT_OK, intent);
                finish();
            }
        });


        // Hide and Unhide Password
        ImageButton password_toggle1 = (ImageButton) findViewById(R.id.password_toggle1);
        password_toggle1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (editPassword.getTransformationMethod() instanceof PasswordTransformationMethod) {
                    editPassword.setTransformationMethod(null);
                    password_toggle1.setImageResource(R.drawable.baseline_visibility_24);
                } else {
                    editPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    password_toggle1.setImageResource(R.drawable.baseline_visibility_off_24);
                }
            }
        });

        ImageButton password_toggle2 = (ImageButton) findViewById(R.id.password_toggle2);
        password_toggle2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (editConfirmPassword.getTransformationMethod() instanceof PasswordTransformationMethod) {
                    editConfirmPassword.setTransformationMethod(null);
                    password_toggle2.setImageResource(R.drawable.baseline_visibility_24);
                } else {
                    editConfirmPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    password_toggle2.setImageResource(R.drawable.baseline_visibility_off_24);
                }
            }
        });
    }
}