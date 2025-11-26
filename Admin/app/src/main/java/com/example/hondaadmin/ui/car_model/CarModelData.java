package com.example.hondaadmin.ui.car_model;

public class CarModelData {
    private String id;
    private String modelName;
    private String price;
    private String imagePath;

    public CarModelData(String id, String modelName, String price, String imagePath) {
        this.id = id;
        this.modelName = modelName;
        this.price = price;
        this.imagePath = imagePath;
    }

    public String getId() {
        return id;
    }

    public String getModelName() {
        return modelName;
    }

    public String getPrice() {
        return price;
    }

    public String getImagePath() {
        return imagePath;
    }
}


