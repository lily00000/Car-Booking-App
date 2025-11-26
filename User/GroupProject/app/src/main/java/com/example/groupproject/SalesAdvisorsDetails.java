package com.example.groupproject;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.io.InputStream;

public class SalesAdvisorsDetails extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sales_advisors_details);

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
            String nameTextView = intent.getStringExtra("names");
            String branchTextView = intent.getStringExtra("branches");
            String experienceTextView = intent.getStringExtra("yearsOfExperience");
            String loanPassedTextView = intent.getStringExtra("loanPassed");
            String carSalesTextView = intent.getStringExtra("carSales");
            String customersTextView = intent.getStringExtra("customers");
            String descriptionsTextView = intent.getStringExtra("descriptions");
            String imageUrl = intent.getStringExtra("images");

            TextView detailName = findViewById(R.id.detailName);
            TextView detailBranches = findViewById(R.id.detailBranches);
            TextView detailExperience = findViewById(R.id.detailExperience);
            TextView detailLoanPassed = findViewById(R.id.detailLoanPassed);
            TextView detailCarSales = findViewById(R.id.detailCarSales);
            TextView detailCustomers = findViewById(R.id.detailCustomers);
            TextView detailDesc = findViewById(R.id.detailDesc);
            ImageView detailImages = findViewById(R.id.detailImages);

            detailName.setText(nameTextView);
            detailBranches.setText(branchTextView);
            detailExperience.setText(experienceTextView);
            detailLoanPassed.setText(loanPassedTextView);
            detailCarSales.setText(carSalesTextView);
            detailCustomers.setText(customersTextView);
            detailDesc.setText(descriptionsTextView);

            ImageLoadTask obj = new ImageLoadTask(imageUrl, detailImages);
            obj.execute();
        } else {
            Toast.makeText(this, "No data available", Toast.LENGTH_SHORT).show();
            finish();
        }
    }


    // Display image
    class ImageLoadTask extends AsyncTask<Void, Void, Bitmap> {
        private String url;
        private ImageView imageView;

        public ImageLoadTask(String url, ImageView imageView) {
            this.url = url;
            this.imageView = imageView;
        }

        @Override
        protected Bitmap doInBackground(Void... params) {
            try {
                InputStream input = new java.net.URL(url).openStream();
                return BitmapFactory.decodeStream(input);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        protected void onPostExecute(Bitmap result) {
            if (result != null) {
                imageView.setImageBitmap(result);
            } else {
                Toast.makeText(SalesAdvisorsDetails.this, "Failed to load image", Toast.LENGTH_SHORT).show();
            }
        }
    }
}