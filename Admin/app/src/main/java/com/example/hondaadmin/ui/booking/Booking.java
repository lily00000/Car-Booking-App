package com.example.hondaadmin.ui.booking;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;

import com.example.hondaadmin.ui.car_model.CarModel;
import com.example.hondaadmin.R;
import com.example.hondaadmin.ui.login.Login;
import com.example.hondaadmin.ui.register.Register;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class Booking extends AppCompatActivity {

    DrawerLayout drawerLayout;
    ImageView menu;
    LinearLayout carModel, booking, register, logout;
    private ListView listView;
    private List<BookingModelData> bookingModelList;
    private BookingModelDataAdapter bookingModelAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        drawerLayout = findViewById(R.id.drawerLayout);
        menu = findViewById(R.id.menu);
        carModel = findViewById(R.id.carModel);
        booking = findViewById(R.id.booking);
        register = findViewById(R.id.register);
        logout = findViewById(R.id.logout);

        listView = findViewById(R.id.listViewBookingModels);

        bookingModelList = new ArrayList<>();
        bookingModelAdapter = new BookingModelDataAdapter(this, R.layout.custom_booking_model_list_item, bookingModelList);
        listView.setAdapter(bookingModelAdapter);

        new Booking.LoadDataFromDatabaseTask().execute();

        menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDrawer(drawerLayout);
            }
        });
        carModel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(Booking.this, CarModel.class);
            }
        });
        booking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                recreate();
            }
        });
        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(Booking.this, Register.class);
            }
        });
        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences sharedPreferences = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.remove("adminid");
                editor.apply();

                Intent intent = new Intent(Booking.this, Login.class);
                startActivity(intent);
                finish();
            }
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

    private class LoadDataFromDatabaseTask extends AsyncTask<Void, Void, List<BookingModelData>> {
        @Override
        protected List<BookingModelData> doInBackground(Void... voids) {
            List<BookingModelData> loadedData = new ArrayList<>();

            try {
                URL url = new URL("http://10.0.2.2/IBM4203_GroupAssignment/Database/Booking/getBookingModel.php");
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
                    String userName = jsonObject.getString("userName");
                    String modelName = jsonObject.getString("modelName");
                    String firstName = jsonObject.getString("firstName");
                    String LastName = jsonObject.getString("LastName");
                    String email = jsonObject.getString("email");
                    String contactNumber = jsonObject.getString("contactNumber");
                    String dateOfAppointment = jsonObject.getString("dateOfAppointment");
                    String timeOfAppointment = jsonObject.getString("timeOfAppointment");
                    String status = jsonObject.getString("status");

                    BookingModelData bookingModelData = new BookingModelData(id, userName, modelName, firstName, LastName, email, contactNumber, dateOfAppointment, timeOfAppointment, status);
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

            bookingModelList.clear();
            bookingModelList.addAll(loadedData);
            bookingModelAdapter.notifyDataSetChanged();
        }
    }
}