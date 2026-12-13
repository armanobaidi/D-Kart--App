package com.diwanji.dkart;

public class Product {
    public int id;
    public String title, price, commission, image;

    public Product(int id, String title, String price, String commission, String image) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.commission = commission;
        this.image = image;
    }
}
