package com.pharmacy.service;

import com.pharmacy.model.Medicine;
import java.time.LocalDate;
import java.util.List;

public class InventoryService {
    private final MedicineService medicineService=new MedicineService();
    public void addStock(int medicineId,int quantity){
        if(quantity<=0)throw new IllegalArgumentException("Quantity must be greater than zero.");
        Medicine m=medicineService.findById(medicineId);
        if(m==null)throw new IllegalArgumentException("Medicine not found.");
        m.setQuantity(m.getQuantity()+quantity);medicineService.updateMedicine(m);
    }
    public void updateStock(int medicineId,int newQuantity){
        if(newQuantity<0)throw new IllegalArgumentException("Quantity cannot be negative.");
        Medicine m=medicineService.findById(medicineId);
        if(m==null)throw new IllegalArgumentException("Medicine not found.");
        m.setQuantity(newQuantity);medicineService.updateMedicine(m);
    }
    public List<Medicine> getLowStockMedicines(){return medicineService.getAllMedicines().stream().filter(Medicine::isLowStock).toList();}
    public List<Medicine> getExpiredMedicines(){return medicineService.getAllMedicines().stream().filter(Medicine::isExpired).toList();}
    public List<Medicine> getSoonToExpireMedicines(){return medicineService.getAllMedicines().stream().filter(Medicine::isSoonToExpire).toList();}
}
