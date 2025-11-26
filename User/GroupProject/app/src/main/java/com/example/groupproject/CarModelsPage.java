package com.example.groupproject;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Locale;

public class CarModelsPage extends AppCompatActivity {
    private static final String apiurl = "http://10.0.2.2/IBM4203_GroupAssignment/HondaBookingApp/carModels.php";
    SearchView searchView;
    ListView listView;

    ImageButton filterCar;
    private static String modelNames[];
    private static String prices[];
    private static String segments[];
    private static String bodyTypes[];
    private static String transmissions[];
    private static String capacity[];
    private static String horsepowers[];
    private static String seats[];
    private static String modelDescriptions[];
    private static String modelImages[];
    private Dialog dialog;  // Add this line

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_models_page);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        filterCar = findViewById(R.id.filterBtn);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            toolbar.getNavigationIcon().setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_ATOP);
        }
        toolbar.setNavigationOnClickListener(view -> onBackPressed());


        filterCar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFilterDialog();
            }
        });


        // List View
        listView = findViewById(R.id.listview_carModels);
        fetch_data_into_array(listView);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(CarModelsPage.this, CarModelsDetails.class);
            intent.putExtra("modelNames", modelNames[position]);
            intent.putExtra("prices", prices[position]);
            intent.putExtra("segments", segments[position]);
            intent.putExtra("bodyTypes", bodyTypes[position]);
            intent.putExtra("transmissions", transmissions[position]);
            intent.putExtra("capacity", capacity[position]);
            intent.putExtra("horsepowers", horsepowers[position]);
            intent.putExtra("seats", seats[position]);
            intent.putExtra("modelDescriptions", modelDescriptions[position]);
            intent.putExtra("modelImages", modelImages[position]);
            startActivity(intent);
        });


        // Search View
        searchView = findViewById(R.id.searchBar);
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (TextUtils.isEmpty(newText)) {
                    searchAdapter(modelNames, prices, modelImages);
                } else {
                    ArrayList<String> filteredModelNames = new ArrayList<>();
                    ArrayList<String> filteredPrices = new ArrayList<>();
                    ArrayList<String> filteredModelImages = new ArrayList<>();

                    for (int i = 0; i < modelNames.length; i++) {
                        if (modelNames[i].toLowerCase(Locale.getDefault()).contains(newText.toLowerCase(Locale.getDefault()))) {
                            filteredModelNames.add(modelNames[i]);
                            filteredPrices.add(prices[i]);
                            filteredModelImages.add(modelImages[i]);
                        }
                    }
                    searchAdapter(
                            filteredModelNames.toArray(new String[0]),
                            filteredPrices.toArray(new String[0]),
                            filteredModelImages.toArray(new String[0])
                    );

                    if (filteredModelNames.isEmpty()) {
                        Toast.makeText(CarModelsPage.this, "Not found", Toast.LENGTH_SHORT).show();
                    }
                }
                return true;
            }
        });
    }

    public void showFilterDialog() {
        final Dialog dialog = new Dialog(this);

        dialog.setContentView(R.layout.dialog_filter_car);

        Button btnApplyFilter = dialog.findViewById(R.id.btnApplyFilter);
        CheckBox checkbox5 = dialog.findViewById(R.id.checkbox5);
        CheckBox checkbox7 = dialog.findViewById(R.id.checkbox7);


        btnApplyFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean isCheckbox5Checked = checkbox5.isChecked();
                boolean isCheckbox7Checked = checkbox7.isChecked();

                filterModelsBySeats(isCheckbox5Checked, isCheckbox7Checked);

                dialog.dismiss();
            }
        });

        dialog.show();
    }

    //Filter by Seats
    private void filterModelsBySeats(boolean isCheckbox5Checked, boolean isCheckbox7Checked) {
        ArrayList<String> filteredModelNames = new ArrayList<>();
        ArrayList<String> filteredPrices = new ArrayList<>();
        ArrayList<String> filteredModelImages = new ArrayList<>();

        for (int i = 0; i < modelNames.length; i++) {
            if ((!isCheckbox5Checked || seats[i].equals("5")) &&
                    (!isCheckbox7Checked || seats[i].equals("7"))) {
                filteredModelNames.add(modelNames[i]);
                filteredPrices.add(prices[i]);
                filteredModelImages.add(modelImages[i]);
            }
        }

        searchAdapter(
                filteredModelNames.toArray(new String[0]),
                filteredPrices.toArray(new String[0]),
                filteredModelImages.toArray(new String[0])
        );

    }




    // List View
    public void fetch_data_into_array(View view) {
        class dbManager extends AsyncTask<String, Void, String> {
            protected void onPostExecute(String data) {
                try {
                    JSONArray ja = new JSONArray(data);
                    JSONObject jo = null;

                    modelNames = new String[ja.length()];
                    prices = new String[ja.length()];
                    segments = new String[ja.length()];
                    bodyTypes = new String[ja.length()];
                    transmissions = new String[ja.length()];
                    capacity = new String[ja.length()];
                    horsepowers = new String[ja.length()];
                    seats = new String[ja.length()];
                    modelDescriptions = new String[ja.length()];
                    modelImages = new String[ja.length()];

                    for (int i = 0; i < ja.length(); i++) {
                        jo = ja.getJSONObject(i);
                        modelNames[i] = jo.getString("modelNames");
                        prices[i] = jo.getString("prices");
                        segments[i] = jo.getString("segments");
                        bodyTypes[i] = jo.getString("bodyTypes");
                        transmissions[i] = jo.getString("transmissions");
                        capacity[i] = jo.getString("capacity");
                        horsepowers[i] = jo.getString("horsepowers");
                        seats[i] = jo.getString("seats");
                        modelDescriptions[i] = jo.getString("modelDescriptions");
                        modelImages[i] = "http://10.0.2.2/IBM4203_GroupAssignment/HondaBookingApp/images/carModelsImages/" + jo.getString("modelImages");
                    }
                    carAdapter caradapter = new carAdapter(getApplicationContext(), modelNames, prices, modelImages);
                    listView.setAdapter(caradapter);
                } catch(Exception e) {
                    Toast.makeText(CarModelsPage.this, e.getMessage(), Toast.LENGTH_LONG).show();
                }
            }
            @Override
            protected String doInBackground(String... strings) {
                try {
                    URL url = new URL(strings[0]);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));

                    StringBuffer data = new StringBuffer();
                    String line;

                    while ((line = br.readLine()) != null) {
                        data.append(line + "\n");
                    }
                    br.close();

                    return data.toString();
                } catch (IOException ex) {
                    return ex.getMessage();
                }
            }
        }
        dbManager obj = new dbManager();
        obj.execute(apiurl);
    }


    // List View Adapter
    class carAdapter extends ArrayAdapter<String> {
        Context context;
        String cmodelNames[];
        String cprices[];
        String cmodelImages[];

        carAdapter(Context c, String cmodelNames[], String cprices[], String cmodelImages[]) {
            super(c, R.layout.listview_car_models, R.id.modelNameTextView, cmodelNames);
            context = c;
            this.cmodelNames = cmodelNames;
            this.cprices = cprices;
            this.cmodelImages = cmodelImages;
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            LayoutInflater inflater = (LayoutInflater) getApplicationContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View carModelLists = inflater.inflate(R.layout.listview_car_models, parent, false);

            ImageView modelImageView = carModelLists.findViewById(R.id.modelImageView);
            TextView modelNameTextView = carModelLists.findViewById(R.id.modelNameTextView);
            TextView modelPriceTextView = carModelLists.findViewById(R.id.modelPriceTextView);

            modelNameTextView.setText(cmodelNames[position]);
            modelPriceTextView.setText(cprices[position]);
            String url = cmodelImages[position];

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
                        URL connection = new URL(url);
                        InputStream input = connection.openStream();
                        Bitmap myBitmap = BitmapFactory.decodeStream(input);
                        Bitmap resized = Bitmap.createScaledBitmap(myBitmap, 350, 190, true);
                        return resized;
                    } catch (Exception e) {
                        Toast.makeText(CarModelsPage.this, e.getMessage(), Toast.LENGTH_LONG).show();
                    }
                    return null;
                }

                protected void onPostExecute(Bitmap result) {
                    super.onPostExecute(result);
                    imageView.setImageBitmap(result);
                }
            }
            ImageLoadTask obj = new ImageLoadTask(url, modelImageView);
            obj.execute();
            return carModelLists;
        }
    }


    // Search View Adapter
    private void searchAdapter(String[] modelNames, String[] prices, String[] modelImages) {
        carAdapter caradapter = new carAdapter(
                getApplicationContext(),
                modelNames,
                prices,
                modelImages
        );
        listView.setAdapter(caradapter);
    }
}