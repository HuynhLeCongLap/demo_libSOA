package com.example.bookservice.model;

import jakarta.persistence.*;
@Entity
@Table(name = "books")
public class Book {

    @Id
    private Long id;
    private String title;
    private Integer quantity;

    public Book() {}

    public Book(Long id, String title, Integer quantity) {
        this.id = id;
        this.title = title;
        this.quantity = quantity;
    }

    // Getters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public Integer getQuantity() { return quantity; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return "Book{id=" + id + ", title='" + title + "', quantity=" + quantity + "}";
    }
}