package com.example.packingtrial.model;

public class Product {
    private String sku;
    private int quantity;

    // constructors, getters, setters
    public Product() {}
    public Product(String sku, int quantity) { this.sku = sku; this.quantity = quantity; }
    public String getSku(){return sku;}
    public void setSku(String s){this.sku=s;}
    public int getQuantity(){return quantity;}
    public void setQuantity(int q){this.quantity=q;}
}
