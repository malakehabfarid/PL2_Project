package com.pharmacy.model;

import java.util.ArrayList;
import java.util.List;

public class Sale {

    private int id;
    private String saleDate;
    private int pharmacistId;
    private List<SaleItem> items = new ArrayList<>();
    private double totalAmount;

    public Sale() {
    }

    public Sale(int id, String saleDate, int pharmacistId, List<SaleItem> items) {
        this.id = id;
        this.saleDate = saleDate;
        this.pharmacistId = pharmacistId;
        this.items = items == null ? new ArrayList<>() : items;
        calculateTotal();
    }

    public int getId() {
        return id;
    }

    public void setId(int v) {
        id = v;
    }

    public String getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(String v) {
        saleDate = v;
    }

    public int getPharmacistId() {
        return pharmacistId;
    }

    public void setPharmacistId(int v) {
        pharmacistId = v;
    }

    public List<SaleItem> getItems() {
        return items;
    }

    public void setItems(List<SaleItem> v) {
        items = v == null ? new ArrayList<>() : v;
        calculateTotal();
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double v) {
        totalAmount = v;
    }

    public double calculateTotal() {
        totalAmount = 0;
        for (SaleItem item : items) {
            totalAmount += item.calculateSubtotal();
        }
        return totalAmount;
    }
}
