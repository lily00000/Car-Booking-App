package com.example.hondaadmin.ui.booking;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.hondaadmin.R;
import com.example.hondaadmin.ui.car_model.CarModelData;
import com.example.hondaadmin.ui.car_model.UpdateCarModel;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class BookingModelDataAdapter extends ArrayAdapter<BookingModelData> {
    private Context context;
    public BookingModelDataAdapter(@NonNull Context context, int resource, @NonNull List<BookingModelData> objects) {
        super(context, resource, objects);
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View itemView = convertView;
        if (itemView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            itemView = inflater.inflate(R.layout.custom_booking_model_list_item, parent, false);
        }

        TextView orderIdTextView = itemView.findViewById(R.id.orderIdTextView);
        TextView userNameTextView = itemView.findViewById(R.id.userNameTextView);
        TextView modelNameTextView = itemView.findViewById(R.id.modelNameTextView);
        TextView firstNameTextView = itemView.findViewById(R.id.firstNameTextView);
        TextView lastNameTextView = itemView.findViewById(R.id.lastNameTextView);
        TextView emailTextView = itemView.findViewById(R.id.emailTextView);
        TextView contactNumberTextView = itemView.findViewById(R.id.contactNumberTextView);
        TextView dateOfAppointmentTextView = itemView.findViewById(R.id.dateOfAppointmentTextView);
        TextView timeOfAppointmentTextView = itemView.findViewById(R.id.timeOfAppointmentTextView);
        TextView statusTextView = itemView.findViewById(R.id.statusTextView);
        Button updateButton = itemView.findViewById(R.id.updateButton);

        BookingModelData currentBookingModel = getItem(position);

        orderIdTextView.setText(currentBookingModel.getOrderId());
        userNameTextView.setText(currentBookingModel.getUserName());
        modelNameTextView.setText(currentBookingModel.getModelName());
        firstNameTextView.setText(currentBookingModel.getFirstName());
        lastNameTextView.setText(currentBookingModel.getLastName());
        emailTextView.setText(currentBookingModel.getEmail());
        contactNumberTextView.setText(currentBookingModel.getContactNumber());
        dateOfAppointmentTextView.setText(currentBookingModel.getDateOfAppointment());
        timeOfAppointmentTextView.setText(currentBookingModel.getTimeOfAppointment());
        statusTextView.setText(currentBookingModel.getStatus());

        updateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                BookingModelData clickedItem = getItem(position);

                new com.example.hondaadmin.ui.booking.BookingModelDataAdapter.UpdateDataFromDatabaseTask(context).execute(clickedItem.getOrderId());

                //update(clickedItem);

                notifyDataSetChanged();
            }
        });
        return itemView;
    }

    private static class UpdateDataFromDatabaseTask extends AsyncTask<String, Void, Boolean> {
        private final Context context;

        UpdateDataFromDatabaseTask(Context context) {
            this.context = context;
        }

        @Override
        protected Boolean doInBackground(String... params) {
            try {
                String id = params[0];
                URL url = new URL("http://10.0.2.2/IBM4203_GroupAssignment/Database/Booking/updateBookingStatus.php?orderid=" + id);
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
                Toast.makeText(context, "Updated successfully", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(context, Booking.class);
                context.startActivity(intent);
                ((Activity) context).finish();
            } else {
                Toast.makeText(context, "Updated successfully", Toast.LENGTH_SHORT).show();
            }
        }
    }
}



