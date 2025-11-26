package com.example.groupproject;

import android.content.Intent;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class BranchesDetails extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_branches_details);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            toolbar.getNavigationIcon().setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_ATOP);
        }
        toolbar.setNavigationOnClickListener(view -> onBackPressed());


        // Each item from listview to view the details
        Intent intent = getIntent();
        if (intent != null) {
            String locationTextView = intent.getStringExtra("location");
            String addressTextView = intent.getStringExtra("address");
            String contactNumberTextView = intent.getStringExtra("contactNumber");
            String hourTextView = intent.getStringExtra("hour");
            String locationURLWebView = intent.getStringExtra("locationURL");

            TextView detailLocation = findViewById(R.id.detailLocation);
            TextView detailAddress = findViewById(R.id.detailAddress);
            TextView detailContactNumber = findViewById(R.id.detailContactNumber);
            TextView detailHours = findViewById(R.id.detailHours);
            WebView detailBranches = findViewById(R.id.detailWebViewBranch);

            detailLocation.setText(locationTextView);
            detailAddress.setText(addressTextView);
            detailContactNumber.setText(contactNumberTextView);
            detailHours.setText(hourTextView);

            if (locationURLWebView != null && !locationURLWebView.isEmpty()) {
                detailBranches.getSettings().setJavaScriptEnabled(true);
                detailBranches.loadUrl(locationURLWebView);
            } else {
                detailBranches.loadData("<html><body>No URL available</body></html>", "text/html", "UTF-8");
            }
        } else {
            Toast.makeText(this, "No data available", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}