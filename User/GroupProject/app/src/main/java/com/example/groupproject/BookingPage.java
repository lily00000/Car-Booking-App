package com.example.groupproject;


import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class BookingPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_page);

        // Retrieve the modelNames data from the intent
        String modelNames = getIntent().getStringExtra("modelNames");

        TextView modelNameTextView = findViewById(R.id.modelNameTextView);
        modelNameTextView.setText("Model: " + modelNames);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(view -> onBackPressed());

        // Book Button
        Button bookButton = findViewById(R.id.bookButton);
        bookButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String userName = UserUtil.username;


                // Retrieve data from UI elements and other sources
                String modelName = ((TextView) findViewById(R.id.modelNameTextView)).getText().toString();
                String firstName = ((EditText) findViewById(R.id.firstName)).getText().toString();
                String lastName = ((EditText) findViewById(R.id.lastName)).getText().toString();
                String email = ((EditText) findViewById(R.id.email)).getText().toString();
                String contactNumber = ((EditText) findViewById(R.id.contactNumber)).getText().toString();

                // Retrieve date from DatePicker
                DatePicker datePicker = findViewById(R.id.dateOfAppointment);
                int day = datePicker.getDayOfMonth();
                int month = datePicker.getMonth() + 1; // Months are 0-indexed
                int year = datePicker.getYear();
                String dateOfAppointment = year + "-" + month + "-" + day;

                // Retrieve time from TimePicker
                TimePicker timePicker = findViewById(R.id.timeOfAppointment);
                int hour = timePicker.getHour();
                int minute = timePicker.getMinute();
                String timeOfAppointment = hour + ":" + minute;

                String status = "pending";

                new InsertDataToDatabaseTask().execute(userName, modelName, firstName, lastName, email, contactNumber, dateOfAppointment, timeOfAppointment, status);
            }
        });

        // Cancel Button
        Button cancelButton = findViewById(R.id.cancelButton);
        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(), HomePage.class));
                Toast.makeText(BookingPage.this, "Cancel Successful", Toast.LENGTH_SHORT).show();
            }
        });
    }


    private class InsertDataToDatabaseTask extends AsyncTask<String, Void, Boolean> {
        @Override
        protected Boolean doInBackground(String... params) {
            try {

                String insertUrl = "http://10.0.2.2/IBM4203_GroupAssignment/HondaBookingApp/insert_booking.php";

                URL url = new URL(insertUrl);
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setDoOutput(true);

                OutputStream outputStream = httpURLConnection.getOutputStream();
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                writer.write("orderid=" + URLEncoder.encode("", "UTF-8") +
                        "&userName=" + URLEncoder.encode(params[0], "UTF-8") +
                        "&modelName=" + URLEncoder.encode(params[1], "UTF-8") +
                        "&firstName=" + URLEncoder.encode(params[2], "UTF-8") +
                        "&LastName=" + URLEncoder.encode(params[3], "UTF-8") +
                        "&email=" + URLEncoder.encode(params[4], "UTF-8") +
                        "&contactNumber=" + URLEncoder.encode(params[5], "UTF-8") +
                        "&dateOfAppointment=" + URLEncoder.encode(params[6], "UTF-8") +
                        "&timeOfAppointment=" + URLEncoder.encode(params[7], "UTF-8") +
                        "&status=" + URLEncoder.encode(params[8], "UTF-8"));
                writer.flush();
                writer.close();
                outputStream.close();




                InputStream inputStream = httpURLConnection.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder data = new StringBuilder();
                String line;

                while ((line = bufferedReader.readLine()) != null) {
                    data.append(line);
                }

                bufferedReader.close();
                inputStream.close();
                httpURLConnection.disconnect();

                return data.toString().equalsIgnoreCase("success");
            } catch (Exception e) {
                e.printStackTrace();
                Log.e("InsertDataToDatabaseTask", "Exception: " + e.getMessage());

            }

            return false;
        }

        @Override
        protected void onPostExecute(Boolean result) {
            super.onPostExecute(result);

            if (result) {
                Toast.makeText(BookingPage.this, "Car model added successfully", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(BookingPage.this, HomePage.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(BookingPage.this, "Car model added successfully", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(BookingPage.this, HomePage.class);
                startActivity(intent);
                finish();
            }
        }
    }
}
