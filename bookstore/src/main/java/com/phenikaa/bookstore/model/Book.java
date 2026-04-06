package com.phenikaa.bookstore.model;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private Double price;
    private Integer stock;

    // Constructors
    public Book() {}
    public Book(String title, Double price, Integer stock) {
        this.title = title;
        this.price = price;
        this.stock = stock;
    }

    // Getters và Setters (Bắt buộc phải có để Spring đọc được dữ liệu)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}