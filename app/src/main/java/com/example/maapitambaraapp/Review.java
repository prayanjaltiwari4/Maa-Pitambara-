package com.example.maapitambaraapp;

public class Review {

    private String name;
    private String comment;
    private float rating;

    public Review(){}

    public Review(String name, String comment, float rating){
        this.name = name;
        this.comment = comment;
        this.rating = rating;
    }

    public String getName() { return name; }
    public String getComment() { return comment; }
    public float getRating() { return rating; }
}
