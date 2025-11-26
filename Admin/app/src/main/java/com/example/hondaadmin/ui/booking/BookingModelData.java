package com.example.hondaadmin.ui.booking;

public class BookingModelData {
    private String orderid;
    private String userName;
    private String modelName;
    private String firstName;
    private String LastName;
    private String email;
    private String contactNumber;
    private String dateOfAppointment;
    private String timeOfAppointment;
    private String status;

    public BookingModelData(String orderid, String userName, String modelName, String firstName, String LastName, String email, String contactNumber, String dateOfAppointment, String timeOfAppointment, String status) {
        this.orderid = orderid;
        this.userName = userName;
        this.modelName = modelName;
        this.firstName = firstName;
        this.LastName = LastName;
        this.email = email;
        this.contactNumber = contactNumber;
        this.dateOfAppointment = dateOfAppointment;
        this.timeOfAppointment = timeOfAppointment;
        this.status = status;
    }

    public String getOrderId() {
        return orderid;
    }
    public String getUserName() {
        return userName;
    }

    public String getModelName() {
        return modelName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return LastName;
    }

    public String getEmail() {
        return email;
    }
    public String getContactNumber() {
        return contactNumber;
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
