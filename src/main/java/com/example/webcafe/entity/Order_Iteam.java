package com.example.webcafe.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "oder_iteams")
public class Order_Iteam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long oderId;
    private Long productId;
    private int quantity;
    private Double price;
    public Order_Iteam() {
    }
    public Order_Iteam(Long oderId, Long productId, int quantity, Double price) {
        this.oderId = oderId;
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
        this.quantity = quantity;

    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getOderId() {
        return oderId;
    }
    public void setOderId(Long oderId) {
        this.oderId = oderId;
    }
    public Long getProductId() {
        return productId;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public Double getPrice() {
        return price;
    }
    public void setPrice(Double price) {
        this.price = price;
    }
}
