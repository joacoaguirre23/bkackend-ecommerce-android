package com.ecommerce.api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 120)
    private String name;

    private Double price;

    @Column(length = 80)
    private String image;

    public Product() {}

    public Product(String name, Double price, String image) {
        this.name = name;
        this.price = price;
        this.image = image;
    }

    // Getters y setters
    public Long getId() { return id; }

    public String getName() { return name; }
    public Double getPrice() { return price; }
    public String getImage() { return image; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPrice(Double price) { this.price = price; }
    public void setImage(String image) { this.image = image; }
}
