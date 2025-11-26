package com.example.hondaadmin.ui.car_model;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.example.hondaadmin.R;
import android.os.AsyncTask;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class AddCarModel extends AppCompatActivity {

    private EditText modelNameEditText, priceEditText, segmentEditText, bodyTypeEditText,
            transmissionEditText, capacityEditText, horsepowerEditText, seatsEditText,
            modelDescriptionEditText, modelImageEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_car_model);

        modelNameEditText = findViewById(R.id.modelNameEditText);
        priceEditText = findViewById(R.id.priceEditText);
        segmentEditText = findViewById(R.id.segmentEditText);
        bodyTypeEditText = findViewById(R.id.bodyTypeEditText);
        transmissionEditText = findViewById(R.id.transmissionEditText);
        capacityEditText = findViewById(R.id.capacityEditText);
        horsepowerEditText = findViewById(R.id.horsepowerEditText);
        seatsEditText = findViewById(R.id.seatsEditText);
        modelDescriptionEditText = findViewById(R.id.modelDescriptionEditText);
        modelImageEditText = findViewById(R.id.modelImageEditText);

        Button addButton = findViewById(R.id.addButton);
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String modelName = modelNameEditText.getText().toString();
                String price = priceEditText.getText().toString();
                String segment = segmentEditText.getText().toString();
                String bodyType = bodyTypeEditText.getText().toString();
                String transmission = transmissionEditText.getText().toString();
                String capacity = capacityEditText.getText().toString();
                String horsepower = horsepowerEditText.getText().toString();
                String seats = seatsEditText.getText().toString();
                String modelDescription = modelDescriptionEditText.getText().toString();
                String modelImage = modelImageEditText.getText().toString();

                new InsertDataToDatabaseTask().execute(modelName, price, segment, bodyType,
                        transmission, capacity, horsepower, seats, modelDescription, modelImage);
            }
        });
    }

    private class InsertDataToDatabaseTask extends AsyncTask<String, Void, Boolean> {
        @Override
        protected Boolean doInBackground(String... params) {
            try {

                String insertUrl = "http://10.0.2.2/IBM4203_GroupAssignment/Database/CarModel/insertCarModel.php";

                URL url = new URL(insertUrl);
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setDoOutput(true);

                OutputStream outputStream = httpURLConnection.getOutputStream();
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                writer.write("id=" + URLEncoder.encode("", "UTF-8") +
                        "&modelNames=" + URLEncoder.encode(params[0], "UTF-8") +
                        "&prices=" + URLEncoder.encode(params[1], "UTF-8") +
                        "&segments=" + URLEncoder.encode(params[2], "UTF-8") +
                        "&bodyTypes=" + URLEncoder.encode(params[3], "UTF-8") +
                        "&transmissions=" + URLEncoder.encode(params[4], "UTF-8") +
                        "&capacity=" + URLEncoder.encode(params[5], "UTF-8") +
                        "&horsepowers=" + URLEncoder.encode(params[6], "UTF-8") +
                        "&seats=" + URLEncoder.encode(params[7], "UTF-8") +
                        "&modelDescriptions=" + URLEncoder.encode(params[8], "UTF-8") +
                        "&modelImages=" + URLEncoder.encode(params[9], "UTF-8"));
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
            }

            return false;
        }

        @Override
        protected void onPostExecute(Boolean result) {
            super.onPostExecute(result);

            if (result) {

                Toast.makeText(AddCarModel.this, "Car model added successfully", Toast.LENGTH_SHORT).show();

                clearEditTextFields();
            } else {

                Toast.makeText(AddCarModel.this, "Car model added successfully", Toast.LENGTH_SHORT).show();
                clearEditTextFields();
            }
        }
    }


    private void clearEditTextFields() {
        modelNameEditText.setText("");
        priceEditText.setText("");
        segmentEditText.setText("");
        bodyTypeEditText.setText("");
        transmissionEditText.setText("");
        capacityEditText.setText("");
        horsepowerEditText.setText("");
        seatsEditText.setText("");
        modelDescriptionEditText.setText("");
        modelImageEditText.setText("");
    }
}
