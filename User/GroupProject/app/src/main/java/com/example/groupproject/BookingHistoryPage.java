package com.example.groupproject;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.graphics.PorterDuff;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;


public class BookingHistoryPage extends AppCompatActivity {
    private ListView listView;
    private List<BookingModelData> bookingModelList;
    private BookingModelDataAdapter bookingModelAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_history_page);

        listView = findViewById(R.id.listViewBookingModels);

        bookingModelList = new ArrayList<>();
        bookingModelAdapter = new BookingModelDataAdapter(this, R.layout.custom_booking_model_list_item, bookingModelList);
        listView.setAdapter(bookingModelAdapter);
        Log.d("BookingHistoryPage", "Size of bookingModelList: " + bookingModelList.size());

        String currentUserName = getIntent().getStringExtra("username");

        new BookingHistoryPage.LoadDataFromDatabaseTask(currentUserName).execute();

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            toolbar.getNavigationIcon().setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_ATOP);
        }
        toolbar.setNavigationOnClickListener(view -> onBackPressed());
    }

    private class LoadDataFromDatabaseTask extends AsyncTask<Void, Void, List<BookingModelData>> {
        private String currentUserName;

        public LoadDataFromDatabaseTask(String currentUserName) {
            this.currentUserName = currentUserName;
        }
        @Override
        protected List<BookingModelData> doInBackground(Void... voids) {
            List<BookingModelData> loadedData = new ArrayList<>();

            try {
                Log.d("LoadDataFromDatabaseTask", "Username: " + currentUserName);
                URL url = new URL("http://10.0.2.2/IBM4203_GroupAssignment/HondaBookingApp/getBookingHistory.php?username=" + currentUserName);
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();

                InputStream inputStream = httpURLConnection.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

                StringBuilder data = new StringBuilder();
                String line;

                while ((line = bufferedReader.readLine()) != null) {
                    data.append(line);
                }

                JSONArray jsonArray = new JSONArray(data.toString());

                for (int i = 0; i < jsonArray.length(); i++) {
                    JSONObject jsonObject = jsonArray.getJSONObject(i);
                    Log.d("RawJSONData", "Raw JSON Data: " + jsonObject.toString());
                    String id = jsonObject.getString("orderid");
                    String modelName = jsonObject.getString("modelName");
                    String dateOfAppointment = jsonObject.getString("dateOfAppointment");
                    String timeOfAppointment = jsonObject.getString("timeOfAppointment");
                    String status = jsonObject.getString("status");

                    BookingModelData bookingModelData = new BookingModelData(id, modelName, dateOfAppointment, timeOfAppointment, status);
                    loadedData.add(bookingModelData);
                }

                bufferedReader.close();
                inputStream.close();
                httpURLConnection.disconnect();

            } catch (Exception e) {
                e.printStackTrace();
                Log.e("LoadDataFromDatabaseTask", "Error: " + e.getMessage());
            }

            return loadedData;
        }

        @Override
        protected void onPostExecute(List<BookingModelData> loadedData) {
            super.onPostExecute(loadedData);
            Log.d("LoadDataFromDatabaseTask", "Loaded data size: " + loadedData.size());
            bookingModelList.clear();
            bookingModelList.addAll(loadedData);
            bookingModelAdapter.notifyDataSetChanged();

            listView.setAdapter(bookingModelAdapter);
        }
    }
}






