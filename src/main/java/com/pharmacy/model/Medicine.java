package com.pharmacy.model;

public class Medicine {

    private int id;
    private String code;
    private String name;
    private String category;
    private double price;
    private int quantity;
    private int minStock;
    private String expirationDate;
    private int supplierId;

    public Medicine() {
    }

    public Medicine(int id, String code, String name, String category, double price,
            int quantity, int minStock, String expirationDate, int supplierId) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.minStock = minStock;
        this.expirationDate = expirationDate;
        this.supplierId = supplierId;
    }

    public int getId() {
        return id;
    }

    public void setId(int v) {
        id = v;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String v) {
        code = v;
    }

    public String getName() {
        return name;
    }

    public void setName(String v) {
        name = v;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String v) {
        category = v;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double v) {
        price = v;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int v) {
        quantity = v;
    }

    public int getMinStock() {
        return minStock;
    }

    public void setMinStock(int v) {
        minStock = v;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(String v) {
        expirationDate = v;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(int v) {
        supplierId = v;
    }

    public boolean isLowStock() {
        return quantity <= minStock;
    }

    public boolean isExpired() {
        try {
            return java.time.LocalDate.parse(expirationDate).isBefore(java.time.LocalDate.now());
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSoonToExpire() {
        try {
            java.time.LocalDate d = java.time.LocalDate.parse(expirationDate);
            return !d.isBefore(java.time.LocalDate.now()) && !d.isAfter(java.time.LocalDate.now().plusDays(30));
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public String toString() {
        return name + " [" + code + "]";
    }
}
