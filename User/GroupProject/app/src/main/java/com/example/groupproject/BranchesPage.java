package com.example.groupproject;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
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
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Locale;

public class BranchesPage extends AppCompatActivity {
    private static final String apiurl = "http://10.0.2.2/IBM4203_GroupAssignment/HondaBookingApp/branches.php";
    SearchView searchView;
    ListView listView;
    private static String location[];
    private static String address[];
    private static String contactNumber[];
    private static String hour[];
    private static String locationURL[];
    private String selectedAddress = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_branches_page);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            toolbar.getNavigationIcon().setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_ATOP);
        }
        toolbar.setNavigationOnClickListener(view -> onBackPressed());


        // List View
        listView = findViewById(R.id.listview_branches);
        fetch_data_into_array(listView);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(BranchesPage.this, BranchesDetails.class);
            intent.putExtra("location", location[position]);
            intent.putExtra("address", address[position]);
            intent.putExtra("contactNumber", contactNumber[position]);
            intent.putExtra("hour", hour[position]);
            intent.putExtra("locationURL", locationURL[position]);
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
                    searchAdapter(location, address);
                } else {
                    ArrayList<String> filteredLocation = new ArrayList<>();
                    ArrayList<String> filteredAddress = new ArrayList<>();

                    for (int i = 0; i < location.length; i++) {
                        if (location[i].toLowerCase(Locale.getDefault()).contains(newText.toLowerCase(Locale.getDefault()))) {
                            filteredLocation.add(location[i]);
                            filteredAddress.add(address[i]);
                        }
                    }
                    searchAdapter(
                            filteredLocation.toArray(new String[0]),
                            filteredAddress.toArray(new String[0])
                    );

                    if (filteredLocation.isEmpty()) {
                        Toast.makeText(BranchesPage.this, "Not found", Toast.LENGTH_SHORT).show();
                    }
                }
                return true;
            }
        });



    }


    // List View
    public void fetch_data_into_array(View view) {
        class dbManager extends AsyncTask<String, Void, String> {
            protected void onPostExecute(String data) {
                try {
                    JSONArray ja = new JSONArray(data);
                    JSONObject jo = null;

                    location = new String[ja.length()];
                    address = new String[ja.length()];
                    contactNumber = new String[ja.length()];
                    hour = new String[ja.length()];
                    locationURL = new String[ja.length()];

                    for (int i = 0; i < ja.length(); i++) {
                        jo = ja.getJSONObject(i);
                        location[i] = jo.getString("location");
                        address[i] = jo.getString("address");
                        contactNumber[i] = jo.getString("contactNumber");
                        hour[i] = jo.getString("hour");
                        locationURL[i] = jo.getString("locationURL");
                    }

                    for (int i = 0; i < location.length; i++) {
                        Log.d("AsyncTask", "Location: " + location[i] + ", Address: " + address[i]);
                    }
                    BranchesPage.branchesAdapter branchesadapter = new BranchesPage.branchesAdapter(getApplicationContext(), location, address);
                    listView.setAdapter(branchesadapter);
                } catch (Exception e) {
                    Log.e("AsyncTask", "Error parsing JSON: " + e.getMessage());
                    Toast.makeText(BranchesPage.this, e.getMessage(), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            protected String doInBackground(String... strings) {
                try {
                    URL url = new URL(strings[0]);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    int responseCode = conn.getResponseCode();
                    BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));

                    StringBuffer data = new StringBuffer();
                    String line;

                    while ((line = br.readLine()) != null) {
                        data.append(line + "\n");
                    }
                    br.close();
                    Log.d("AsyncTask", "Data from PHP: " + data.toString());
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
    class branchesAdapter extends ArrayAdapter<String> {
        Context context;
        String hlocation[];
        String haddress[];

        branchesAdapter(Context c, String hlocation[], String haddress[]) {
            super(c, R.layout.listview_branches, R.id.branchesNameTextView, hlocation);
            context = c;
            this.hlocation = hlocation;
            this.haddress = haddress;
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            LayoutInflater inflater = (LayoutInflater) getApplicationContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View listbranches = inflater.inflate(R.layout.listview_branches, parent, false);

            TextView branchesNameTextView = listbranches.findViewById(R.id.branchesNameTextView);
            TextView branchesAddressTextView = listbranches.findViewById(R.id.branchesAddressTextView);

            branchesNameTextView.setText(hlocation[position]);
            branchesAddressTextView.setText(haddress[position]);

            return listbranches;
        }
    }


    // Search View Adapter
    private void searchAdapter(String[] location, String[] address) {
        branchesAdapter branchesadapter = new branchesAdapter(getApplicationContext(), location, address);
        listView.setAdapter(branchesadapter);
    }


}