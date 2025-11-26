package com.example.groupproject;

import android.content.Context;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class BookingModelDataAdapter extends ArrayAdapter<BookingModelData> {
    private Context context;

    public BookingModelDataAdapter(@NonNull Context context, int resource, @NonNull List<BookingModelData> objects) {
        super(context, resource, objects);
        this.context = context;
        Log.d("BookingModelDataAdapter", "Constructor executed");
        for (BookingModelData data : objects) {
            Log.d("BookingModelDataAdapter", "Data: " + data.toString());
        }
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
        TextView modelNameTextView = itemView.findViewById(R.id.modelNameTextView);
        TextView dateOfAppointmentTextView = itemView.findViewById(R.id.dateOfAppointmentTextView);
        TextView timeOfAppointmentTextView = itemView.findViewById(R.id.timeOfAppointmentTextView);
        TextView statusTextView = itemView.findViewById(R.id.statusTextView);

        BookingModelData currentBookingModel = getItem(position);

        orderIdTextView.setText(currentBookingModel.getOrderId());
        modelNameTextView.setText(currentBookingModel.getModelName());
        dateOfAppointmentTextView.setText(currentBookingModel.getDateOfAppointment());
        timeOfAppointmentTextView.setText(currentBookingModel.getTimeOfAppointment());
        statusTextView.setText(currentBookingModel.getStatus());


        return itemView;
    }
}




