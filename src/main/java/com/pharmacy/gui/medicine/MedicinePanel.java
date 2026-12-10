package com.pharmacy.gui.medicine;

import com.pharmacy.gui.Ui;
import com.pharmacy.model.Medicine;
import com.pharmacy.service.MedicineService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MedicinePanel extends JPanel {

    private final MedicineService service = new MedicineService();
    private final DefaultTableModel model = Ui.model("ID", "Code", "Name", "Category", "Price", "Quantity", "Min Stock", "Expiry", "Supplier ID");
    private final JTable table = new JTable(model);

    public MedicinePanel() {
        setLayout(new BorderLayout(8, 8));
        add(Ui.heading("Medicine Management"), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel b = new JPanel();
        b.setBackground(Ui.LIGHT);
        JButton a = Ui.button("Add"), u = Ui.button("Update"), d = Ui.button("Delete"), s = Ui.button("Search"), r = Ui.button("Refresh");
        for (JButton x : new JButton[]{a, u, d, s, r}) {
            b.add(x);
        }
        add(b, BorderLayout.SOUTH);
        a.addActionListener(e -> addMedicine());
        u.addActionListener(e -> update());
        d.addActionListener(e -> delete());
        s.addActionListener(e -> search());
        r.addActionListener(e -> load(service.getAllMedicines()));
        load(service.getAllMedicines());
        styleTable();
    }

    private void styleTable() {
        table.setRowHeight(27);
        table.getTableHeader().setBackground(Ui.NAVY);
        table.getTableHeader().setForeground(Ui.NAVY);
    }

    private void load(List<Medicine> list) {
        model.setRowCount(0);
        for (Medicine m : list) {
            model.addRow(new Object[]{m.getId(), m.getCode(), m.getName(), m.getCategory(), m.getPrice(), m.getQuantity(), m.getMinStock(), m.getExpirationDate(), m.getSupplierId()});
        }
    }

    private JTextField f(String v) {
        return new JTextField(v, 18);
    }

    private void addMedicine() {
        try {
            JTextField code = f(""), name = f(""), cat = f(""), price = f(""), qty = f(""), min = f(""), exp = f(""), sid = f("");
            if (!Ui.form(this, "Add Medicine", "Add", new JComponent[]{code, name, cat, price, qty, min, exp, sid}, new String[]{"Code", "Name", "Category", "Price", "Quantity", "Minimum Stock", "Expiry (YYYY-MM-DD)", "Supplier ID"})) {
                return;
            }
            service.addMedicine(new Medicine(0, code.getText().trim(), name.getText().trim(), cat.getText().trim(), Double.parseDouble(price.getText()), Integer.parseInt(qty.getText()), Integer.parseInt(min.getText()), exp.getText().trim(), Integer.parseInt(sid.getText())));
            load(service.getAllMedicines());
        } catch (Exception ex) {
            Ui.error(this, ex);
        }
    }

    private Medicine selected() {
        int r = table.getSelectedRow();
        if (r < 0) {
            throw new IllegalArgumentException("Select a medicine.");
        }
        return service.findById((int) model.getValueAt(r, 0));
    }

    private void update() {
        try {
            Medicine m = selected();
            JTextField code = f(m.getCode()), name = f(m.getName()), cat = f(m.getCategory()), price = f("" + m.getPrice()), qty = f("" + m.getQuantity()), min = f("" + m.getMinStock()), exp = f(m.getExpirationDate()), sid = f("" + m.getSupplierId());
            if (!Ui.form(this, "Update Medicine", "Update", new JComponent[]{code, name, cat, price, qty, min, exp, sid}, new String[]{"Code", "Name", "Category", "Price", "Quantity", "Minimum Stock", "Expiry (YYYY-MM-DD)", "Supplier ID"})) {
                return;
            }
            m.setCode(code.getText().trim());
            m.setName(name.getText().trim());
            m.setCategory(cat.getText().trim());
            m.setPrice(Double.parseDouble(price.getText()));
            m.setQuantity(Integer.parseInt(qty.getText()));
            m.setMinStock(Integer.parseInt(min.getText()));
            m.setExpirationDate(exp.getText().trim());
            m.setSupplierId(Integer.parseInt(sid.getText()));
            service.updateMedicine(m);
            load(service.getAllMedicines());
        } catch (Exception ex) {
            Ui.error(this, ex);
        }
    }

    private void delete() {
        try {
            Medicine m = selected();
            if (JOptionPane.showConfirmDialog(this, "Delete " + m.getName() + "?") == JOptionPane.YES_OPTION) {
                service.deleteMedicine(m.getId());
                load(service.getAllMedicines());
            }
        } catch (Exception ex) {
            Ui.error(this, ex);
        }
    }

    private void search() {
        String k = Ui.ask(this, "Search by medicine name or code:");
        if (k != null) {
            load(service.search(k));
        }
    }
}
