package com.example.fruits;

public class Fruits {
    private int fruit_image;
    private String fruit_name;

    public Fruits(int fruit_image, String fruit_name) {
        this.fruit_image = fruit_image;
        this.fruit_name = fruit_name;
    }

    public int getFruit_image() {
        return fruit_image;
    }

    public void setFruit_image(int fruit_image) {
        this.fruit_image = fruit_image;
    }

    public String getFruit_name() {
        return fruit_name;
    }

    public void setFruit_name(String fruit_name) {
        this.fruit_name = fruit_name;
    }
}
