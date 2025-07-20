package com.example.packingtrial.model;

import java.util.List;

public class Order {
    private String orderId;
    private List<Product> products;

    public Order() {}
    public String getOrderId(){return orderId;}
    public void setOrderId(String id){this.orderId=id;}
    public List<Product> getProducts(){return products;}
    public void setProducts(List<Product> p){this.products=p;}
}
