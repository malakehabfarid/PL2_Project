package com.pharmacy.service;

import com.pharmacy.file.JsonFileManager;
import com.pharmacy.model.Medicine;
import com.pharmacy.model.Sale;
import com.pharmacy.model.SaleItem;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SalesService {

    private final MedicineService medicineService = new MedicineService();

    public List<Sale> getAllSales() {
        return JsonFileManager.readFromFile(DataPaths.SALES, Sale[].class);
    }

    public Sale completeSale(int pharmacistId, List<SaleItem> requestedItems) {
        if (requestedItems == null || requestedItems.isEmpty()) {
            throw new IllegalArgumentException("Add at least one medicine.");
        }
        List<Medicine> medicines = medicineService.getAllMedicines();
        for (SaleItem item : requestedItems) {
            Medicine m = medicines.stream().filter(x -> x.getId() == item.getMedicineId()).findFirst().orElse(null);
            if (m == null) {
                throw new IllegalArgumentException("Medicine not found: " + item.getMedicineName());
            }
            if (item.getQuantity() <= 0) {
                throw new IllegalArgumentException("Quantity must be positive.");
            }
            if (m.getQuantity() < item.getQuantity()) {
                throw new IllegalArgumentException("Not enough stock for " + m.getName());
            }
            if (m.isExpired()) {
                throw new IllegalArgumentException("Cannot sell expired medicine: " + m.getName());
            }
        }
        List<SaleItem> savedItems = new ArrayList<>();
        for (SaleItem item : requestedItems) {
            Medicine m = medicines.stream().filter(x -> x.getId() == item.getMedicineId()).findFirst().orElseThrow();
            m.setQuantity(m.getQuantity() - item.getQuantity());
            savedItems.add(new SaleItem(m.getId(), m.getName(), item.getQuantity(), m.getPrice()));
        }
        medicineService.saveAll(medicines);
        List<Sale> sales = getAllSales();
        int nextId = sales.stream().mapToInt(Sale::getId).max().orElse(300) + 1;
        Sale sale = new Sale(nextId, LocalDateTime.now().toString(), pharmacistId, savedItems);
        sales.add(sale);
        JsonFileManager.writeToFile(DataPaths.SALES, sales);
        return sale;
    }
}
