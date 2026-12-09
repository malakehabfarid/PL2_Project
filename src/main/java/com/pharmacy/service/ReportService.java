package com.pharmacy.service;

import com.pharmacy.model.Medicine;
import com.pharmacy.model.Sale;
import java.time.LocalDate;
import java.util.List;

public class ReportService {
    private final SalesService salesService=new SalesService();
    private final MedicineService medicineService=new MedicineService();
    private final InventoryService inventoryService=new InventoryService();

    public List<Sale> getTodaySales(){
        String today=LocalDate.now().toString();
        return salesService.getAllSales().stream().filter(s->s.getSaleDate()!=null&&s.getSaleDate().startsWith(today)).toList();
    }
    public double getTodayTotal(){
        return getTodaySales().stream().mapToDouble(Sale::getTotalAmount).sum();
    }
    public List<Medicine> getInventory(){return medicineService.getAllMedicines();}
    public List<Medicine> getLowStock(){return inventoryService.getLowStockMedicines();}
    public List<Medicine> getExpired(){return inventoryService.getExpiredMedicines();}
    public List<Medicine> getSoonToExpire(){return inventoryService.getSoonToExpireMedicines();}
}
