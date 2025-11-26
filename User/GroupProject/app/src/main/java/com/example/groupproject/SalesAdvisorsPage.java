package com.example.groupproject;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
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
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Locale;

public class SalesAdvisorsPage extends AppCompatActivity {
    private static final String apiurl = "http://10.0.2.2/IBM4203_GroupAssignment/HondaBookingApp/salesAdvisors.php";
    SearchView searchView;
    ListView listView;
    private static String names[];
    private static String salesAdvisors[];
    private static String branches[];
    private static String yearsOfExperience[];
    private static String loanPassed[];
    private static String carSales[];
    private static String customers[];
    private static String descriptions[];
    private static String images[];
    private String selectedLocation = "";
    private String selectedExperience = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sales_advisors_page);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            toolbar.getNavigationIcon().setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_ATOP);
        }
        toolbar.setNavigationOnClickListener(view -> onBackPressed());


        // List View
        listView = findViewById(R.id.listview_salesAdvisors);
        fetch_data_into_array(listView);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(SalesAdvisorsPage.this, SalesAdvisorsDetails.class);
            intent.putExtra("names", names[position]);
            intent.putExtra("branches", branches[position]);
            intent.putExtra("yearsOfExperience", yearsOfExperience[position]);
            intent.putExtra("loanPassed", loanPassed[position]);
            intent.putExtra("carSales", carSales[position]);
            intent.putExtra("customers", customers[position]);
            intent.putExtra("descriptions", descriptions[position]);
            intent.putExtra("images", images[position]);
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
                    searchAdapter(names, salesAdvisors, branches, yearsOfExperience, images);
                } else {
                    ArrayList<String> filteredNames = new ArrayList<>();
                    ArrayList<String> filteredSalesAdvisors = new ArrayList<>();
                    ArrayList<String> filteredBranches = new ArrayList<>();
                    ArrayList<String> filteredYearsOfExperience = new ArrayList<>();
                    ArrayList<String> filteredImages = new ArrayList<>();

                    for (int i = 0; i < names.length; i++) {
                        if (names[i].toLowerCase(Locale.getDefault()).contains(newText.toLowerCase(Locale.getDefault()))) {
                            filteredNames.add(names[i]);
                            filteredSalesAdvisors.add(salesAdvisors[i]);
                            filteredBranches.add(branches[i]);
                            filteredYearsOfExperience.add(yearsOfExperience[i]);
                            filteredImages.add(images[i]);
                        }
                    }
                    searchAdapter(
                            filteredNames.toArray(new String[0]),
                            filteredSalesAdvisors.toArray(new String[0]),
                            filteredBranches.toArray(new String[0]),
                            filteredYearsOfExperience.toArray(new String[0]),
                            filteredImages.toArray(new String[0])
                    );

                    if (filteredNames.isEmpty()) {
                        Toast.makeText(SalesAdvisorsPage.this, "Not found", Toast.LENGTH_SHORT).show();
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

                    names = new String[ja.length()];
                    salesAdvisors = new String[ja.length()];
                    branches = new String[ja.length()];
                    yearsOfExperience = new String[ja.length()];
                    loanPassed = new String[ja.length()];
                    carSales = new String[ja.length()];
                    customers = new String[ja.length()];
                    descriptions = new String[ja.length()];
                    images = new String[ja.length()];

                    for (int i = 0; i < ja.length(); i++) {
                        jo = ja.getJSONObject(i);
                        names[i] = jo.getString("names");
                        salesAdvisors[i] = jo.getString("salesAdvisors");
                        branches[i] = jo.getString("branches");
                        yearsOfExperience[i] = jo.getString("yearsOfExperience");
                        loanPassed[i] = jo.getString("loanPassed");
                        carSales[i] = jo.getString("carSales");
                        customers[i] = jo.getString("customers");
                        descriptions[i] = jo.getString("descriptions");
                        images[i] = "http://10.0.2.2/IBM4203_GroupAssignment/HondaBookingApp/images/salesAdvisorsImages/" + jo.getString("images");
                    }
                    myadapter adptr = new myadapter(getApplicationContext(), names, salesAdvisors, branches, yearsOfExperience, images);
                    listView.setAdapter(adptr);
                } catch (Exception e) {
                    Toast.makeText(SalesAdvisorsPage.this, e.getMessage(), Toast.LENGTH_LONG).show();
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
    class myadapter extends ArrayAdapter<String> {
        Context context;
        String hnames[];
        String hsalesAdvisors[];
        String hbranches[];
        String hyearsOfExperience[];
        String himages[];

        myadapter(Context c, String hnames[], String hsalesAdvisors[], String hbranches[], String hyearsOfExperience[], String himages[]) {
            super(c, R.layout.listview_sales_advisors, R.id.nameTextView, hnames);
            context = c;
            this.hnames = hnames;
            this.hsalesAdvisors = hsalesAdvisors;
            this.hbranches = hbranches;
            this.hyearsOfExperience = hyearsOfExperience;
            this.himages = himages;
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            LayoutInflater inflater = (LayoutInflater) getApplicationContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View listsalesadvisors = inflater.inflate(R.layout.listview_sales_advisors, parent, false);

            ImageView listImageView = listsalesadvisors.findViewById(R.id.listImageView);
            TextView nameTextView = listsalesadvisors.findViewById(R.id.nameTextView);
            TextView salesAdvisorTextView = listsalesadvisors.findViewById(R.id.salesAdvisorTextView);
            TextView branchesTextView = listsalesadvisors.findViewById(R.id.branchesTextView);
            TextView yearsOfExperienceTextView = listsalesadvisors.findViewById(R.id.yearsOfExperienceTextView);

            nameTextView.setText(hnames[position]);
            salesAdvisorTextView.setText(hsalesAdvisors[position]);
            branchesTextView.setText(hbranches[position]);
            yearsOfExperienceTextView.setText(hyearsOfExperience[position]);
            String url = himages[position];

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
                        Bitmap resized = Bitmap.createScaledBitmap(myBitmap, 300, 400, true);
                        return resized;
                    } catch (Exception e) {
                        Toast.makeText(SalesAdvisorsPage.this, e.getMessage(), Toast.LENGTH_LONG).show();
                    }
                    return null;
                }

                protected void onPostExecute(Bitmap result) {
                    super.onPostExecute(result);
                    imageView.setImageBitmap(result);
                }
            }
            ImageLoadTask obj = new ImageLoadTask(url, listImageView);
            obj.execute();
            return listsalesadvisors;
        }
    }


    // Search View Adapter
    private void searchAdapter(String[] names, String[] salesAdvisors, String[] branches, String[] yearsOfExperience, String[] images) {
        myadapter adptr = new myadapter(getApplicationContext(), names, salesAdvisors, branches, yearsOfExperience, images);
        listView.setAdapter(adptr);
    }

}