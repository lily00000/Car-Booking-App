package com.example.hondaadmin.ui.login;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.hondaadmin.R;

public class Login extends AppCompatActivity {

    EditText adminidLogin;
    EditText passwordLogin;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        adminidLogin = findViewById(R.id.txtAdminId);
        passwordLogin = findViewById(R.id.txtPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String adminid = adminidLogin.getText().toString();
                String password = passwordLogin.getText().toString();
                if (adminid.isEmpty() || password.isEmpty()) {
                    Toast.makeText(Login.this, "All fields are required", Toast.LENGTH_SHORT).show();
                } else if (adminid.length() < 8 || password.length() < 8) {
                    Toast.makeText(Login.this, "Username and password must be at least 8 characters", Toast.LENGTH_SHORT).show();
                } else {
                    String url = "http://10.0.2.2/IBM4203_GroupAssignment/Database/Login/login.php";
                    String type = "login";
                    LoginFunction backgroundWorker = new LoginFunction(Login.this);
                    backgroundWorker.execute(url, type, adminid, password);
                }
            }
        });
    }
}