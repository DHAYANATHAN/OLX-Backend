package com.olx_backend.model;

import jakarta.persistence.*;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String price;
    private String description;
    private String image;

    public Product() {}

    public Product(String name, String price, String image) {
        this.name = name;
        this.price = price;
        this.image = image;
    }

    public Product(String name, String price, String description, String image) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.image = image;
    }

    public Long getId(){ return id; }
    public String getName(){ return name; }
    public String getPrice(){ return price; }
    public String getDescription(){ return description; }
    public String getImage(){ return image; }

    public void setName(String name){ this.name = name; }
    public void setPrice(String price){ this.price = price; }
    public void setDescription(String description){ this.description = description; }
    public void setImage(String image){ this.image = image; }
}