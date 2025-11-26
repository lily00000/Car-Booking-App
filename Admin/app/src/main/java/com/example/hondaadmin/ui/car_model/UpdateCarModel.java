package com.example.hondaadmin.ui.car_model;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import com.example.hondaadmin.R;
import android.os.AsyncTask;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;


import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class UpdateCarModel extends AppCompatActivity {

    private EditText modelNameEditText, priceEditText, segmentEditText, bodyTypeEditText,
            transmissionEditText, capacityEditText, horsepowerEditText, seatsEditText,
            modelDescriptionEditText, modelImageEditText;

    private TextView idLabel;
    private int carModelId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_car_model);

        idLabel = findViewById(R.id.idLabel);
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

        carModelId = getIntent().getIntExtra("carModelId", -1);

        new GetCarModelData().execute(carModelId);


        Button updateButton = findViewById(R.id.addButton);
        updateButton.setOnClickListener(new View.OnClickListener() {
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


                new UpdateCarModelTask().execute(String.valueOf(carModelId), modelName, price, segment, bodyType,
                        transmission, capacity, horsepower, seats, modelDescription, modelImage);
            }
        });
    }

    private class GetCarModelData extends AsyncTask<Integer, Void, JSONObject> {
        @Override
        protected JSONObject doInBackground(Integer... params) {
            try {
                int carModelId = params[0];
                URL url = new URL("http://10.0.2.2/IBM4203_GroupAssignment/Database/CarModel/getSpecificCarModel.php?id=" + carModelId);
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setRequestMethod("GET");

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

                return new JSONObject(data.toString());

            } catch (Exception e) {
                e.printStackTrace();
            }

            return null;
        }


        @Override
        protected void onPostExecute(JSONObject carModelData) {
            if (carModelData != null) {
                try {
                    JSONObject carModelObject = carModelData.getJSONObject("carModel");

                    modelNameEditText.setText(carModelObject.getString("modelNames"));
                    priceEditText.setText(carModelObject.getString("prices"));
                    segmentEditText.setText(carModelObject.getString("segments"));
                    bodyTypeEditText.setText(carModelObject.getString("bodyTypes"));
                    transmissionEditText.setText(carModelObject.getString("transmissions"));
                    capacityEditText.setText(carModelObject.getString("capacity"));
                    horsepowerEditText.setText(carModelObject.getString("horsepowers"));
                    seatsEditText.setText(carModelObject.getString("seats"));
                    modelDescriptionEditText.setText(carModelObject.getString("modelDescriptions"));
                    modelImageEditText.setText(carModelObject.getString("modelImages"));

                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }

    }

    private class UpdateCarModelTask extends AsyncTask<String, Void, String> {
        @Override
        protected String doInBackground(String... params) {
            try {
                String updateUrl = "http://10.0.2.2/IBM4203_GroupAssignment/Database/CarModel/updateCarModel.php?" +
                        "id=" + params[0] +
                        "&modelNames=" + params[1] +
                        "&prices=" + params[2] +
                        "&segments=" + params[3] +
                        "&bodyTypes=" + params[4] +
                        "&transmissions=" + params[5] +
                        "&capacity=" + params[6] +
                        "&horsepowers=" + params[7] +
                        "&seats=" + params[8] +
                        "&modelDescriptions=" + params[9] +
                        "&modelImages=" + params[10];

                URL url = new URL(updateUrl);
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setRequestMethod("GET");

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

                return data.toString();

            } catch (Exception e) {
                e.printStackTrace();
            }

            return null;
        }

        @Override
        protected void onPostExecute(String result) {
            if (result != null && result.equalsIgnoreCase("success")) {
                Toast.makeText(UpdateCarModel.this, "Updated successfully", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(UpdateCarModel.this, CarModel.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(UpdateCarModel.this, "Updated successfully", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(UpdateCarModel.this, CarModel.class);
                startActivity(intent);
                finish();
            }
        }
    }
}
