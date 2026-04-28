package com.example.my;

public class Movie {
    private String title;
    private String hall;
    private int image;
    private String description;
    private double rating;

    public Movie(String title, String hall, int image, String description, double rating) {
        this.title = title;
        this.hall = hall;
        this.image = image;
        this.description = description;
        this.rating = rating;
    }

    public String getTitle() { return title; }
    public String getHall() { return hall; }
    public int getImage() { return image; }
    public String getDescription() { return description; }
    public double getRating() { return rating; }
}