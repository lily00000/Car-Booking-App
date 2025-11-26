package com.example.hondaadmin.ui.register;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.example.hondaadmin.R;
import com.example.hondaadmin.ui.login.Login;
import com.example.hondaadmin.ui.booking.Booking;
import com.example.hondaadmin.ui.car_model.CarModel;

public class Register extends AppCompatActivity {

    DrawerLayout drawerLayout;
    ImageView menu;
    LinearLayout carModel, booking, register, logout;
    EditText adminidRegister;
    EditText passwordRegister;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        drawerLayout = findViewById(R.id.drawerLayout);
        menu = findViewById(R.id.menu);
        carModel = findViewById(R.id.carModel);
        booking = findViewById(R.id.booking);
        register = findViewById(R.id.register);
        logout = findViewById(R.id.logout);

        adminidRegister = findViewById(R.id.txtAdminId);
        passwordRegister = findViewById(R.id.txtPassword);
        btnRegister = findViewById(R.id.btnRegister);

        menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDrawer(drawerLayout);
            }
        });

        carModel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(Register.this, CarModel.class);
            }
        });
        booking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(Register.this, Booking.class);
            }
        });

        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                recreate();
            }
        });
        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences sharedPreferences = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.remove("adminid");
                editor.apply();

                Intent intent = new Intent(Register.this, Login.class);
                startActivity(intent);
                finish();
            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String adminid = adminidRegister.getText().toString();
                String password = passwordRegister.getText().toString();
                if (adminid.isEmpty() || password.isEmpty()) {
                    // Check if any of the fields are empty
                    Toast.makeText(Register.this, "All fields are required", Toast.LENGTH_SHORT).show();
                } else if (adminid.length() < 8 || password.length() < 8) {
                    // Check if username or password is less than 8 characters
                    Toast.makeText(Register.this, "Username and password must be at least 8 characters", Toast.LENGTH_SHORT).show();
                } else {
                    String url ="http://10.0.2.2/IBM4203_GroupAssignment/Database/Register/register.php";;
                    String type = "register";
                    RegisterFunction backgroundWorker = new RegisterFunction(Register.this);
                    backgroundWorker.execute(url,type,adminid,password);
                    adminidRegister.setText("");
                    passwordRegister.setText("");
                }}
        });
    }
    public static void openDrawer(DrawerLayout drawerLayout){
        drawerLayout.openDrawer(GravityCompat.START);
    }
    public static void closeDrawer(DrawerLayout drawerLayout){
        if(drawerLayout.isDrawerOpen(GravityCompat.START)){
            drawerLayout.closeDrawer(GravityCompat.START);
        }
    }
    public static void redirectActivity(Activity activity, Class secondActivity){
        Intent intent = new Intent(activity, secondActivity);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        activity.startActivity(intent);
        activity.finish();
    }

    @Override
    protected void onPause() {
        super.onPause();
        closeDrawer(drawerLayout);
    }
}