package com.example.maapitambaraapp;

public class TourPackage {

    String title;
    String destination;
    String price;

    public TourPackage(String title, String destination, String price) {
        this.title = title;
        this.destination = destination;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public String getDestination() {
        return destination;
    }

    public String getPrice() {
        return price;
    }
}
