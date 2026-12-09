package com.pharmacy.model;

public class SaleItem {
    private int medicineId;
    private String medicineName;
    private int quantity;
    private double unitPrice;
    private double subtotal;

    public SaleItem() {}
    public SaleItem(int medicineId,String medicineName,int quantity,double unitPrice){
        this.medicineId=medicineId; this.medicineName=medicineName; this.quantity=quantity;
        this.unitPrice=unitPrice; calculateSubtotal();
    }
    public int getMedicineId(){return medicineId;} public void setMedicineId(int v){medicineId=v;}
    public String getMedicineName(){return medicineName;} public void setMedicineName(String v){medicineName=v;}
    public int getQuantity(){return quantity;} public void setQuantity(int v){quantity=v; calculateSubtotal();}
    public double getUnitPrice(){return unitPrice;} public void setUnitPrice(double v){unitPrice=v; calculateSubtotal();}
    public double getSubtotal(){return subtotal;} public void setSubtotal(double v){subtotal=v;}
    public double calculateSubtotal(){subtotal=quantity*unitPrice; return subtotal;}
}
