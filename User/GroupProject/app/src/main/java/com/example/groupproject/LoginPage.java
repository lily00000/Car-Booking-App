package com.example.groupproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class LoginPage extends AppCompatActivity {
    EditText login_username, login_password, emailBox;
    private String username, password;
    private String URL = "http://10.0.2.2/IBM4203_GroupAssignment/HondaBookingApp/login.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_page);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            toolbar.getNavigationIcon().setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_ATOP);
        }
        toolbar.setNavigationOnClickListener(view -> onBackPressed());


        // Login
        login_username = findViewById(R.id.login_username);
        login_password = findViewById(R.id.login_password);
        username = password = "";

        Button login_button = (Button) findViewById(R.id.login_button);
        login_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                username = login_username.getText().toString().trim();
                password = login_password.getText().toString().trim();

                if (!username.equals("") && !password.equals("")) {
                    StringRequest stringRequest = new StringRequest(Request.Method.POST, URL, new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            if (response.equals("Login Failed")) {
                                Toast.makeText(LoginPage.this, "Invalid Username or Password.\n\t\t\t\t\t\tPlease Try Again", Toast.LENGTH_SHORT).show();
                            } else {
                                try {
                                    JSONObject userData = new JSONObject(response);
                                    Toast.makeText(LoginPage.this, "Login Successful!", Toast.LENGTH_SHORT).show();

                                    SharedPreferences preferences = getSharedPreferences("MyPrefs", MODE_PRIVATE);
                                    SharedPreferences.Editor editor = preferences.edit();
                                    editor.putBoolean("isLoggedIn", true);
                                    editor.putString("userData", userData.toString());
                                    editor.apply();

                                    Intent intent = new Intent(LoginPage.this, HomePage.class);
                                    intent.putExtra("userData", userData.toString());
                                    startActivity(intent);
                                    finish();
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            Toast.makeText(LoginPage.this, error.toString().trim(), Toast.LENGTH_SHORT).show();
                        }
                    }) {
                        @Nullable
                        @Override
                        protected Map<String, String> getParams() throws AuthFailureError {
                            Map<String, String> data = new HashMap<>();
                            data.put("username", username);
                            data.put("password", password);
                            return data;
                        }
                    };
                    RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
                    requestQueue.add(stringRequest);
                } else {
                    if (username.equals("")) {
                        login_username.setError("Username cannot be empty.");
                        login_username.requestFocus();
                    }
                    if (password.equals("")) {
                        login_password.setError("Password cannot be empty.");
                        login_password.requestFocus();
                    }
                }
            }
        });


        // Click "Forgot Password?"
        TextView forgetPasswordTextView = (TextView) findViewById(R.id.forgetPasswordTextView);
        forgetPasswordTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(LoginPage.this);
                View dialogView = getLayoutInflater().inflate(R.layout.dialog_forgotpassword, null);
                emailBox = dialogView.findViewById(R.id.emailBox);

                builder.setView(dialogView);
                AlertDialog dialog = builder.create();

                dialogView.findViewById(R.id.btnReset).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String userEmail = emailBox.getText().toString();

                        if (TextUtils.isEmpty(userEmail) || !Patterns.EMAIL_ADDRESS.matcher(userEmail).matches()) {
                            Toast.makeText(LoginPage.this, "Enter your registered email", Toast.LENGTH_SHORT).show();
                            return;
                        }
                        performPasswordReset(userEmail);
                        dialog.dismiss();
                    }
                });
                dialogView.findViewById(R.id.btnCancel).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });

                if (dialog.getWindow() != null) {
                    dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                }
                dialog.show();
            }
        });


        // Click "Create a new account? Sign Up"
        TextView signupRedirectText = (TextView) findViewById(R.id.signupRedirectText);
        signupRedirectText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LoginPage.this, RegisterPage.class));
                finish();
            }
        });


        // Hide and Unhide Password
        ImageButton password_toggle = (ImageButton) findViewById(R.id.password_toggle);
        password_toggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (login_password.getTransformationMethod() instanceof PasswordTransformationMethod) {
                    login_password.setTransformationMethod(null);
                    password_toggle.setImageResource(R.drawable.baseline_visibility_off_24);
                } else {
                    login_password.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    password_toggle.setImageResource(R.drawable.baseline_visibility_24);
                }
            }
        });
    }

    private void performPasswordReset(String userEmail) {
        String resetURL = "http://10.0.2.2/IBM4203_GroupAssignment/HondaBookingApp/resetPassword.php";

        StringRequest resetRequest = new StringRequest(Request.Method.POST, resetURL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Toast.makeText(LoginPage.this, response, Toast.LENGTH_SHORT).show();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(LoginPage.this, "Password reset failed", Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> data = new HashMap<>();
                data.put("reset_email", userEmail);
                return data;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(resetRequest);
    }
}