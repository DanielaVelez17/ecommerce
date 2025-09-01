package com.icodeap.ecommerce.domain.model.stock;

import com.icodeap.ecommerce.domain.model.product.Product;

import java.time.LocalDateTime;

public class Stock {
    private Integer id;
    private LocalDateTime dateCreated;
    private Integer unitIn;
    private Integer unitOut;
    private String description;
    private Integer balance;
    private Product product;

    public Stock(Integer id, LocalDateTime dateCreated, Integer unitIn, Integer unitOut, String description, Integer balance, Product product) {
        this.id = id;
        this.dateCreated = dateCreated;
        this.unitIn = unitIn;
        this.unitOut = unitOut;
        this.description = description;
        this.balance = balance;
        this.product = product;
    }

    public Stock() {
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Integer getBalance() {
        return balance;
    }

    public void setBalance(Integer balance) {
        this.balance = balance;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getUnitOut() {
        return unitOut;
    }

    public void setUnitOut(Integer unitOut) {
        this.unitOut = unitOut;
    }

    public Integer getUnitIn() {
        return unitIn;
    }

    public void setUnitIn(Integer unitIn) {
        this.unitIn = unitIn;
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(LocalDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}
