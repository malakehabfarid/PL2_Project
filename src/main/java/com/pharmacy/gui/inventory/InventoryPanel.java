package com.pharmacy.gui.inventory;

import com.pharmacy.gui.Ui;
import com.pharmacy.model.Medicine;
import com.pharmacy.service.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class InventoryPanel extends JPanel {

    private final boolean employeeMode;
    private final MedicineService medicineService = new MedicineService();
    private final InventoryService inventoryService = new InventoryService();
    private final DefaultTableModel model = Ui.model("ID", "Code", "Medicine", "Quantity", "Minimum", "Expiry", "Status");
    private final JTable table = new JTable(model);

    public InventoryPanel(boolean employeeMode) {
        this.employeeMode = employeeMode;
        setLayout(new BorderLayout(8, 8));
        add(Ui.heading("Inventory & Expiration Monitoring"), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        table.setRowHeight(27);
        table.getTableHeader().setBackground(Ui.NAVY);
        table.getTableHeader().setForeground(Ui.NAVY);
        JPanel b = new JPanel();
        b.setBackground(Ui.LIGHT);
        JButton refresh = Ui.button("Refresh"), low = Ui.button("Low Stock"), expired = Ui.button("Expired"), soon = Ui.button("Soon to Expire");
        b.add(refresh);
        b.add(low);
        b.add(expired);
        b.add(soon);
        if (employeeMode) {
            JButton stock = Ui.button("Add Stock");
            b.add(stock);
            stock.addActionListener(e -> addStock());
        }
        add(b, BorderLayout.SOUTH);
        refresh.addActionListener(e -> load(medicineService.getAllMedicines()));
        low.addActionListener(e -> load(inventoryService.getLowStockMedicines()));
        expired.addActionListener(e -> load(inventoryService.getExpiredMedicines()));
        soon.addActionListener(e -> load(inventoryService.getSoonToExpireMedicines()));
        load(medicineService.getAllMedicines());
    }

    private void load(List<Medicine> list) {
        model.setRowCount(0);
        for (Medicine m : list) {
            String status = m.isExpired() ? "EXPIRED" : m.isSoonToExpire() ? "SOON TO EXPIRE" : m.isLowStock() ? "LOW STOCK" : "OK";
            model.addRow(new Object[]{m.getId(), m.getCode(), m.getName(), m.getQuantity(), m.getMinStock(), m.getExpirationDate(), status});
        }
    }

    private void addStock() {
        try {
            int id = Ui.askInt(this, "Medicine ID:");
            int qty = Ui.askInt(this, "Received quantity:");
            inventoryService.addStock(id, qty);
            load(medicineService.getAllMedicines());
            JOptionPane.showMessageDialog(this, "Stock updated successfully.");
        } catch (Exception ex) {
            Ui.error(this, ex);
        }
    }
}
