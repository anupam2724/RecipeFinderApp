package com.example.recipefinderapp;

public class Recipe {
    String title;
    String image;
    int id;

    public Recipe(String title, String image, int id) {
        this.title = title;
        this.image = image;
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public String getImage() {
        return image;
    }

    public int getId() {
        return id;
    }
}