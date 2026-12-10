package com.pharmacy.gui.sales;

import com.pharmacy.gui.Ui;
import com.pharmacy.model.*;
import com.pharmacy.service.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SalesPanel extends JPanel {

    private final User pharmacist;
    private final MedicineService medicineService = new MedicineService();
    private final SalesService salesService = new SalesService();
    private final List<SaleItem> cart = new ArrayList<>();
    private final DefaultTableModel model = Ui.model("Medicine ID", "Medicine", "Quantity", "Unit Price", "Subtotal");
    private final JTable table = new JTable(model);

    public SalesPanel(User pharmacist) {
        this.pharmacist = pharmacist;
        setLayout(new BorderLayout(8, 8));
        add(Ui.heading("Sales & Billing"), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        table.setRowHeight(27);
        table.getTableHeader().setBackground(Ui.NAVY);
        table.getTableHeader().setForeground(Ui.NAVY);
        JPanel b = new JPanel();
        b.setBackground(Ui.LIGHT);
        JButton add = Ui.button("Add Medicine"), remove = Ui.button("Remove Selected"), complete = Ui.button("Complete Sale");
        b.add(add);
        b.add(remove);
        b.add(complete);
        add(b, BorderLayout.SOUTH);
        add.addActionListener(e -> addMedicine());
        remove.addActionListener(e -> remove());
        complete.addActionListener(e -> complete());
    }

    private void addMedicine() {
        try {
            List<Medicine> meds = medicineService.getAllMedicines();
            String[] choices = meds.stream().map(m -> m.getId() + " - " + m.getName() + " (stock " + m.getQuantity() + ")").toArray(String[]::new);
            if (choices.length == 0) {
                throw new IllegalArgumentException("No medicines available.");
            }
            String choice = (String) JOptionPane.showInputDialog(this, "Choose medicine:", "Medicine", JOptionPane.PLAIN_MESSAGE, null, choices, choices[0]);
            if (choice == null) {
                return;
            }
            int id = Integer.parseInt(choice.split(" - ")[0]);
            Medicine m = medicineService.findById(id);
            int qty = Ui.askInt(this, "Quantity:");
            if (qty <= 0 || qty > m.getQuantity()) {
                throw new IllegalArgumentException("Invalid quantity or insufficient stock.");
            }
            cart.add(new SaleItem(m.getId(), m.getName(), qty, m.getPrice()));
            refresh();
        } catch (Exception ex) {
            Ui.error(this, ex);
        }
    }

    private void remove() {
        int r = table.getSelectedRow();
        if (r >= 0) {
            cart.remove(r);
            refresh();
        }
    }

    private void refresh() {
        model.setRowCount(0);
        for (SaleItem i : cart) {
            model.addRow(new Object[]{i.getMedicineId(), i.getMedicineName(), i.getQuantity(), i.getUnitPrice(), i.getSubtotal()});
        }
    }

    private void complete() {
        try {
            Sale sale = salesService.completeSale(pharmacist.getId(), cart);
            StringBuilder receipt = new StringBuilder("PHARMACY RECEIPT\nSale #" + sale.getId() + "\n" + sale.getSaleDate() + "\n--------------------\n");
            for (SaleItem i : sale.getItems()) {
                receipt.append(i.getMedicineName()).append(" x ").append(i.getQuantity()).append(" = ").append(i.getSubtotal()).append("\n");
            }
            receipt.append("--------------------\nTOTAL: ").append(String.format("%.2f", sale.getTotalAmount()));
            JTextArea area = new JTextArea(receipt.toString(), 18, 35);
            area.setEditable(false);
            JOptionPane.showMessageDialog(this, new JScrollPane(area), "Receipt", JOptionPane.INFORMATION_MESSAGE);
            cart.clear();
            refresh();
        } catch (Exception ex) {
            Ui.error(this, ex);
        }
    }
}
