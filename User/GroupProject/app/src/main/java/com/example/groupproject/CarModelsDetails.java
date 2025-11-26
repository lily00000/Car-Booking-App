package com.example.groupproject;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.io.InputStream;

public class CarModelsDetails extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_models_details);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            toolbar.getNavigationIcon().setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_ATOP);
        }
        toolbar.setNavigationOnClickListener(view -> onBackPressed());


        // Book Button
        Button book = findViewById(R.id.book);
        book.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent bookingIntent = new Intent(getApplicationContext(), BookingPage.class);

                // Get the modelNames data from the current intent
                String modelNames = getIntent().getStringExtra("modelNames");

                // Pass the modelNames data to the BookingPage activity
                bookingIntent.putExtra("modelNames", modelNames);

                // Start the BookingPage activity
                startActivity(bookingIntent);
            }
        });



        // Each item from listview to view the details
        Intent intent = getIntent();
        if (intent != null) {
            String modelNamesTextView = intent.getStringExtra("modelNames");
            String pricesTextView = intent.getStringExtra("prices");
            String segmentsTextView = intent.getStringExtra("segments");
            String bodyTypesTextView = intent.getStringExtra("bodyTypes");
            String transmissionsTextView = intent.getStringExtra("transmissions");
            String capacityTextView = intent.getStringExtra("capacity");
            String horsepowersTextView = intent.getStringExtra("horsepowers");
            String seatsTextView = intent.getStringExtra("seats");
            String descriptionsTextView = intent.getStringExtra("modelDescriptions");
            String imageUrl = intent.getStringExtra("modelImages");

            TextView detailModelName = findViewById(R.id.detailModelName);
            TextView detailPrice = findViewById(R.id.detailPrice);
            TextView detailSegment = findViewById(R.id.detailSegment);
            TextView detailBodyType = findViewById(R.id.detailBodyType);
            TextView detailTransmission = findViewById(R.id.detailTransmission);
            TextView detailCapacity = findViewById(R.id.detailCapacity);
            TextView detailHorsepower = findViewById(R.id.detailHorsepower);
            TextView detailSeat = findViewById(R.id.detailSeat);
            TextView detailModelDesc = findViewById(R.id.detailModelDesc);
            ImageView detailModelImages = findViewById(R.id.detailModelImages);

            detailModelName.setText(modelNamesTextView);
            detailPrice.setText(pricesTextView);
            detailSegment.setText(segmentsTextView);
            detailBodyType.setText(bodyTypesTextView);
            detailTransmission.setText(transmissionsTextView);
            detailCapacity.setText(capacityTextView);
            detailHorsepower.setText(horsepowersTextView);
            detailSeat.setText(seatsTextView);
            detailModelDesc.setText(descriptionsTextView);

            CarModelsDetails.ImageLoadTask obj = new CarModelsDetails.ImageLoadTask(imageUrl, detailModelImages);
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
                Toast.makeText(CarModelsDetails.this, "Failed to load image", Toast.LENGTH_SHORT).show();
            }
        }
    }
}