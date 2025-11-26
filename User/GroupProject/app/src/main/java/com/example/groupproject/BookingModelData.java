package com.example.groupproject;

public class BookingModelData {
    private String orderid;
    private String modelName;
    private String dateOfAppointment;
    private String timeOfAppointment;
    private String status;

    public BookingModelData(String orderid, String modelName, String dateOfAppointment, String timeOfAppointment, String status) {
        this.orderid = orderid;
        this.modelName = modelName;
        this.dateOfAppointment = dateOfAppointment;
        this.timeOfAppointment = timeOfAppointment;
        this.status = status;
    }

    public String getOrderId() {
        return orderid;
    }


    public String getModelName() {
        return modelName;
    }

    public String getDateOfAppointment() {
        return dateOfAppointment;
    }

    public String getTimeOfAppointment() {
        return timeOfAppointment;
    }

    public String getStatus() {
        return status;
    }
}
