package com.example.hondaadmin.ui.car_model;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;

import com.example.hondaadmin.R;
import com.example.hondaadmin.ui.login.Login;
import com.example.hondaadmin.ui.register.Register;
import com.example.hondaadmin.ui.booking.Booking;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class CarModel extends AppCompatActivity {

    DrawerLayout drawerLayout;
    ImageView menu;
    LinearLayout carModel, booking, register, logout;
    private Button addButton;
    private ListView listView;
    private List<CarModelData> carModelList;
    private CarModelDataAdapter carModelAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_model);

        drawerLayout = findViewById(R.id.drawerLayout);
        menu = findViewById(R.id.menu);
        carModel = findViewById(R.id.carModel);
        booking = findViewById(R.id.booking);
        register = findViewById(R.id.register);
        logout = findViewById(R.id.logout);

        addButton = findViewById(R.id.addButton);
        listView = findViewById(R.id.listViewCarModels);

        carModelList = new ArrayList<>();
        carModelAdapter = new CarModelDataAdapter(this, R.layout.custom_car_model_list_item, carModelList);
        listView.setAdapter(carModelAdapter);


        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CarModel.this, AddCarModel.class);

                startActivity(intent);
            }
        });



        new LoadDataFromDatabaseTask().execute();

        menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDrawer(drawerLayout);
            }
        });
        carModel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                recreate();
            }
        });
        booking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(CarModel.this, Booking.class);
            }
        });
        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(CarModel.this, Register.class);
            }
        });
        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences sharedPreferences = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.remove("adminid");
                editor.apply();

                Intent intent = new Intent(CarModel.this, Login.class);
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

    private class LoadDataFromDatabaseTask extends AsyncTask<Void, Void, List<CarModelData>> {
        @Override
        protected List<CarModelData> doInBackground(Void... voids) {
            List<CarModelData> loadedData = new ArrayList<>();

            try {
                URL url = new URL("http://10.0.2.2/IBM4203_GroupAssignment/Database/CarModel/getCarModel.php");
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
                    String id = jsonObject.getString("id");
                    String modelName = jsonObject.getString("modelName");
                    String price = jsonObject.getString("price");
                    String imagePath = jsonObject.getString("imagePath");

                    CarModelData carModelData = new CarModelData(id, modelName, price, imagePath);
                    loadedData.add(carModelData);
                }

                bufferedReader.close();
                inputStream.close();
                httpURLConnection.disconnect();

            } catch (Exception e) {
                e.printStackTrace();
            }

            return loadedData;
        }

        @Override
        protected void onPostExecute(List<CarModelData> loadedData) {
            super.onPostExecute(loadedData);

            carModelList.clear();
            carModelList.addAll(loadedData);
            carModelAdapter.notifyDataSetChanged();
        }
    }
}