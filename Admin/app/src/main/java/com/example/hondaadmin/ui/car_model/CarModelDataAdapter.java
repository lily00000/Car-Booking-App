package com.example.hondaadmin.ui.car_model;

// CarModelDataAdapter.java
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.hondaadmin.R;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class CarModelDataAdapter extends ArrayAdapter<CarModelData> {
    private Context context;
    public CarModelDataAdapter(@NonNull Context context, int resource, @NonNull List<CarModelData> objects) {
        super(context, resource, objects);
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View itemView = convertView;
        if (itemView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            itemView = inflater.inflate(R.layout.custom_car_model_list_item, parent, false);
        }

        TextView modelNameTextView = itemView.findViewById(R.id.modelNameTextView);
        TextView priceTextView = itemView.findViewById(R.id.priceTextView);
        ImageView imageView = itemView.findViewById(R.id.modelImageView);
        ImageButton deleteButton = itemView.findViewById(R.id.deleteButton);

        CarModelData currentCarModel = getItem(position);

        modelNameTextView.setText(currentCarModel.getModelName());
        priceTextView.setText(currentCarModel.getPrice());

        itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int carModelId = Integer.parseInt(currentCarModel.getId());

                Intent intent = new Intent(context, UpdateCarModel.class);
                intent.putExtra("carModelId", carModelId);
                context.startActivity(intent);
            }
        });

        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CarModelData clickedItem = getItem(position);

                new DeleteDataFromDatabaseTask(context).execute(clickedItem.getId());

                remove(clickedItem);

                notifyDataSetChanged();
            }
        });
        DownloadImageTask downloadImageTask = new DownloadImageTask(imageView);
        downloadImageTask.execute(currentCarModel.getImagePath());
        return itemView;
    }

    private static class DeleteDataFromDatabaseTask extends AsyncTask<String, Void, Boolean> {
        private final Context context;

        DeleteDataFromDatabaseTask(Context context) {
            this.context = context;
        }

        @Override
        protected Boolean doInBackground(String... params) {
            try {
                String id = params[0];
                URL url = new URL("http://10.0.2.2/IBM4203_GroupAssignment/Database/CarModel/deleteCarModel.php?id=" + id);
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

                return data.toString().equalsIgnoreCase("success");

            } catch (Exception e) {
                e.printStackTrace();
            }

            return false;
        }

        @Override
        protected void onPostExecute(Boolean deleteSuccess) {
            super.onPostExecute(deleteSuccess);

            if (deleteSuccess) {
                Toast.makeText(context, "Deleted successfully", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(context, "Deleted successfully", Toast.LENGTH_SHORT).show();
            }
        }
    }




    private class DownloadImageTask extends AsyncTask<String, Void, Bitmap> {
        private final ImageView imageView;

        DownloadImageTask(ImageView imageView) {
            this.imageView = imageView;
        }

        protected Bitmap doInBackground(String... urls) {
            String urlDisplay = urls[0];
            Bitmap bitmap = null;
            try {
                InputStream in = new java.net.URL(urlDisplay).openStream();
                bitmap = BitmapFactory.decodeStream(in);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return bitmap;
        }

        protected void onPostExecute(Bitmap result) {
            imageView.setImageBitmap(result);
        }
    }
}


