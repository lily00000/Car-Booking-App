package com.example.groupproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;
import com.google.android.material.navigation.NavigationView;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class HomePage extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    private static final int PROFILE_UPDATE_REQUEST_CODE = 101;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_page);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);


        // Navigation Menu
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);

        navigationView.bringToFront();
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(this);
        toolbar.getNavigationIcon().setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_ATOP);

        SharedPreferences preferences = getSharedPreferences("MyPrefs", MODE_PRIVATE);
        boolean isLoggedIn = preferences.getBoolean("isLoggedIn", false);
        String userDataString = preferences.getString("userData", "");

        Menu nav_Menu = navigationView.getMenu();

        if (isLoggedIn && !userDataString.isEmpty()) {
            try {
                JSONObject userData = new JSONObject(userDataString);
                String username = userData.getString("username");
                String email = userData.getString("email");

                View headerView = navigationView.getHeaderView(0);
                TextView navUsername = headerView.findViewById(R.id.navUsername);
                TextView navEmail = headerView.findViewById(R.id.navEmail);

                navUsername.setText(username);
                navEmail.setText(email);

                nav_Menu.findItem(R.id.nav_login).setVisible(false);
                nav_Menu.findItem(R.id.nav_profile).setVisible(true);
                nav_Menu.findItem(R.id.nav_logout).setVisible(true);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } else {
            nav_Menu.findItem(R.id.nav_login).setVisible(true);
            nav_Menu.findItem(R.id.nav_profile).setVisible(false);
            nav_Menu.findItem(R.id.nav_logout).setVisible(false);
        }


        // Auto image sliders
        ImageSlider imageSlider1 = findViewById(R.id.imageSlider1);
        ArrayList<SlideModel> sliderModels1 = new ArrayList<>();
        sliderModels1.add(new SlideModel(R.drawable.autoslider1, ScaleTypes.FIT));
        sliderModels1.add(new SlideModel(R.drawable.autoslider2, ScaleTypes.FIT));
        sliderModels1.add(new SlideModel(R.drawable.autoslider3, ScaleTypes.FIT));
        sliderModels1.add(new SlideModel(R.drawable.autoslider4, ScaleTypes.FIT));
        sliderModels1.add(new SlideModel(R.drawable.autoslider5, ScaleTypes.FIT));
        sliderModels1.add(new SlideModel(R.drawable.autoslider6, ScaleTypes.FIT));
        sliderModels1.add(new SlideModel(R.drawable.autoslider7, ScaleTypes.FIT));
        imageSlider1.setImageList(sliderModels1, ScaleTypes.FIT);

        ImageSlider imageSlider2 = findViewById(R.id.imageSlider2);
        ArrayList<SlideModel> sliderModels2 = new ArrayList<>();
        sliderModels2.add(new SlideModel(R.drawable.happening1, ScaleTypes.FIT));
        sliderModels2.add(new SlideModel(R.drawable.happeningdesc1, ScaleTypes.FIT));
        imageSlider2.setImageList(sliderModels2, ScaleTypes.FIT);

        ImageSlider imageSlider3 = findViewById(R.id.imageSlider3);
        ArrayList<SlideModel> sliderModels3 = new ArrayList<>();
        sliderModels3.add(new SlideModel(R.drawable.happening2, ScaleTypes.FIT));
        sliderModels3.add(new SlideModel(R.drawable.happeningdesc2, ScaleTypes.FIT));
        imageSlider3.setImageList(sliderModels3, ScaleTypes.FIT);

        ImageSlider imageSlider4 = findViewById(R.id.imageSlider4);
        ArrayList<SlideModel> sliderModels4 = new ArrayList<>();
        sliderModels4.add(new SlideModel(R.drawable.happening3, ScaleTypes.FIT));
        sliderModels4.add(new SlideModel(R.drawable.happeningdesc3, ScaleTypes.FIT));
        imageSlider4.setImageList(sliderModels4, ScaleTypes.FIT);
        
        ImageSlider imageSlider5 = findViewById(R.id.imageSlider5);
        ArrayList<SlideModel> sliderModels5 = new ArrayList<>();
        sliderModels5.add(new SlideModel(R.drawable.model1, ScaleTypes.FIT));
        sliderModels5.add(new SlideModel(R.drawable.model2, ScaleTypes.FIT));
        sliderModels5.add(new SlideModel(R.drawable.model3, ScaleTypes.FIT));
        sliderModels5.add(new SlideModel(R.drawable.model4, ScaleTypes.FIT));
        imageSlider5.setImageList(sliderModels5, ScaleTypes.FIT);


        // Buttons
        Button exploreButton = (Button) findViewById(R.id.exploreButton);
        exploreButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(), CarModelsPage.class));
            }
        });

        Button salesAdvisorsButton = (Button) findViewById(R.id.salesAdvisorButton);
        salesAdvisorsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(), SalesAdvisorsPage.class));
            }
        });

        Button branchesButton = (Button) findViewById(R.id.branchesButton);
        branchesButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(), BranchesPage.class));
            }
        });


        Button aboutUsButton = (Button) findViewById(R.id.aboutUsButton);
        aboutUsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(), AboutUsPage.class));
            }
        });
    }


    // Navigation Menu
    public void onBackPressed(){
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        }
        else {
            super.onBackPressed();
        }
    }


    // Navigation Menu Click to the Page
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.nav_home) {

        } else if (item.getItemId() == R.id.nav_carModels) {
            startActivity(new Intent(getApplicationContext(), CarModelsPage.class));
            overridePendingTransition(0, 0);
            onBackPressed();
            return true;
        } else if (item.getItemId() == R.id.nav_salesAdvisors) {
            startActivity(new Intent(getApplicationContext(), SalesAdvisorsPage.class));
            overridePendingTransition(0, 0);
            onBackPressed();
            return true;
        } else if (item.getItemId() == R.id.nav_branches) {
            startActivity(new Intent(getApplicationContext(), BranchesPage.class));
            overridePendingTransition(0, 0);
            onBackPressed();
            return true;
        } else if (item.getItemId() == R.id.nav_booking) {
            Intent bookingIntent = new Intent(getApplicationContext(), BookingHistoryPage.class);
            bookingIntent.putExtra("username", getIntent().getStringExtra("userData"));
            startActivity(bookingIntent);
            overridePendingTransition(0, 0);
            onBackPressed();
            return true;
        } else if (item.getItemId() == R.id.nav_aboutUs) {
            startActivity(new Intent(getApplicationContext(), AboutUsPage.class));
            overridePendingTransition(0, 0);
            onBackPressed();
            return true;
        } else if (item.getItemId() == R.id.nav_login) {
            startActivity(new Intent(getApplicationContext(), LoginPage.class));
            overridePendingTransition(0, 0);
            onBackPressed();
            return true;
        } else if (item.getItemId() == R.id.nav_profile) {
            Menu nav_Menu = navigationView.getMenu();
            nav_Menu.findItem(R.id.nav_login).setVisible(false);
            nav_Menu.findItem(R.id.nav_profile).setVisible(true);
            nav_Menu.findItem(R.id.nav_logout).setVisible(true);
            Intent profileIntent = new Intent(getApplicationContext(), ProfilePage.class);
            profileIntent.putExtra("userData", getIntent().getStringExtra("userData"));
            startActivityForResult(profileIntent, PROFILE_UPDATE_REQUEST_CODE);
            overridePendingTransition(0, 0);
            onBackPressed();
            return true;
        } else if (item.getItemId() == R.id.nav_logout) {
            SharedPreferences preferences = getSharedPreferences("MyPrefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = preferences.edit();
            editor.putBoolean("isLoggedIn", false);
            editor.apply();
            Menu nav_Menu = navigationView.getMenu();
            nav_Menu.findItem(R.id.nav_login).setVisible(true);
            nav_Menu.findItem(R.id.nav_profile).setVisible(false);
            nav_Menu.findItem(R.id.nav_logout).setVisible(false);
            Toast.makeText(HomePage.this, "Logout Successful", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(getApplicationContext(), HomePage.class));
            overridePendingTransition(0, 0);
            onBackPressed();
            finish();
            return true;
        }
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }


    // Navigation Menu for Profile
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PROFILE_UPDATE_REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            String updatedUserData = data.getStringExtra("userData");
            String updatedFullName = data.getStringExtra("fullName");
            String updatedUsername = data.getStringExtra("username");
            String updatedEmail = data.getStringExtra("email");
            String updatedPassword = data.getStringExtra("password");

            if (updatedUserData != null) {
                Intent intent = new Intent();
                intent.putExtra("userData", updatedUserData);
                intent.putExtra("fullName", updatedFullName);
                intent.putExtra("username", updatedUsername);
                intent.putExtra("email", updatedEmail);
                intent.putExtra("password", updatedPassword);
                setResult(RESULT_OK, intent);
            }

            View headerView = navigationView.getHeaderView(0);
            TextView navEmail = headerView.findViewById(R.id.navEmail);
            navEmail.setText(updatedEmail);
        }
    }
}