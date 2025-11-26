package com.example.groupproject;

import android.content.Intent;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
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

public class RegisterPage extends AppCompatActivity {
    EditText signup_fullName, signup_username, signup_email, signup_password, signup_confirmPassword;
    private String fullname, username, email, password, confirmPassword;
    private String URL = "http://10.0.2.2/IBM4203_GroupAssignment/HondaBookingApp/register.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_page);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            toolbar.getNavigationIcon().setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_ATOP);
        }
        toolbar.setNavigationOnClickListener(view -> {
            onBackPressed();
            Intent intent = new Intent(RegisterPage.this, LoginPage.class);
            startActivity(intent);
        });


        // Register
        signup_fullName = findViewById(R.id.signup_fullName);
        signup_username = findViewById(R.id.signup_username);
        signup_email = findViewById(R.id.signup_email);
        signup_password = findViewById(R.id.signup_password);
        signup_confirmPassword = findViewById(R.id.signup_confirmPassword);
        fullname = username = email = password = confirmPassword = "";

        Button signup_button = (Button) findViewById(R.id.signup_button);
        signup_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                fullname = signup_fullName.getText().toString().trim();
                username = signup_username.getText().toString().trim();
                email = signup_email.getText().toString().trim();
                password = signup_password.getText().toString().trim();
                confirmPassword = signup_confirmPassword.getText().toString().trim();

                if (!password.equals(confirmPassword)) {
                    signup_confirmPassword.setError("Passwords do not match.");
                    signup_confirmPassword.requestFocus();
                } else if (!fullname.equals("") && !username.equals("") && !email.equals("") && !password.equals("")) {
                    StringRequest stringRequest = new StringRequest(Request.Method.POST, URL, new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            if (response.equals("Register Successful")) {
                                Toast.makeText(RegisterPage.this, "Register Successful!", Toast.LENGTH_SHORT).show();
                                startActivity(new Intent(RegisterPage.this, LoginPage.class));
                                finish();
                            } else if (response.equals("Register Failed")) {
                                Toast.makeText(RegisterPage.this, "Something Went Wrong! Please Try Again", Toast.LENGTH_SHORT).show();
                            }
                        }
                    }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            Toast.makeText(getApplicationContext(), error.toString().trim(), Toast.LENGTH_SHORT).show();
                        }
                    }) {
                        @Nullable
                        @Override
                        protected Map<String, String> getParams() throws AuthFailureError {
                            Map<String, String> data = new HashMap<>();
                            data.put("fullname", fullname);
                            data.put("username", username);
                            data.put("email", email);
                            data.put("password", password);
                            return data;
                        }
                    };
                    RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
                    requestQueue.add(stringRequest);
                } else {
                    if (fullname.equals("")) {
                        signup_fullName.setError("Full name cannot be empty.");
                        signup_fullName.requestFocus();
                    }

                    if (username.equals("")) {
                        signup_username.setError("Username cannot be empty.");
                        signup_username.requestFocus();
                    }

                    if (email.equals("")) {
                        signup_email.setError("Email cannot be empty.");
                        signup_email.requestFocus();
                    } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                        signup_email.setError("Invalid email format.");
                        signup_email.requestFocus();
                    }

                    if (password.equals("")) {
                        signup_password.setError("Password cannot be empty.");
                        signup_password.requestFocus();
                    } else if (password.length() < 6) {
                        signup_password.setError("Password is too short.");
                        signup_password.requestFocus();
                    }

                    if (confirmPassword.equals("")) {
                        signup_confirmPassword.setError("Confirm password cannot be empty.");
                        signup_confirmPassword.requestFocus();
                    }
                }
            }
        });


        // Click "Already have an account? Login"
        TextView loginRedirectText = (TextView) findViewById(R.id.loginRedirectText);
        loginRedirectText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(RegisterPage.this, LoginPage.class));
            }
        });


        // Hide and Unhide Password
        ImageButton password_toggle1 = (ImageButton) findViewById(R.id.password_toggle1);
        password_toggle1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (signup_password.getTransformationMethod() instanceof PasswordTransformationMethod) {
                    signup_password.setTransformationMethod(null);
                    password_toggle1.setImageResource(R.drawable.baseline_visibility_off_24);
                } else {
                    signup_password.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    password_toggle1.setImageResource(R.drawable.baseline_visibility_24);
                }
            }
        });

        ImageButton password_toggle2 = (ImageButton) findViewById(R.id.password_toggle2);
        password_toggle2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (signup_confirmPassword.getTransformationMethod() instanceof PasswordTransformationMethod) {
                    signup_confirmPassword.setTransformationMethod(null);
                    password_toggle2.setImageResource(R.drawable.baseline_visibility_off_24);
                } else {
                    signup_confirmPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    password_toggle2.setImageResource(R.drawable.baseline_visibility_24);
                }
            }
        });
    }
}