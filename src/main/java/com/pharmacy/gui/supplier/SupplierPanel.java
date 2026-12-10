package com.pharmacy.gui.supplier;

import com.pharmacy.gui.Ui;
import com.pharmacy.model.Supplier;
import com.pharmacy.service.SupplierService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class SupplierPanel extends JPanel {

    private final SupplierService service = new SupplierService();
    private final DefaultTableModel model = Ui.model("ID", "Name", "Phone", "Email", "Address", "Medicine IDs");
    private final JTable table = new JTable(model);

    public SupplierPanel() {
        setLayout(new BorderLayout(8, 8));
        add(Ui.heading("Supplier Management"), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel b = new JPanel();
        b.setBackground(Ui.LIGHT);
        JButton a = Ui.button("Add"), u = Ui.button("Update"), d = Ui.button("Delete"), r = Ui.button("Refresh");
        for (JButton x : new JButton[]{a, u, d, r}) {
            b.add(x);
        }
        add(b, BorderLayout.SOUTH);
        a.addActionListener(e -> addSupplier());
        u.addActionListener(e -> update());
        d.addActionListener(e -> delete());
        r.addActionListener(e -> load());
        load();
        table.setRowHeight(27);
        table.getTableHeader().setBackground(Ui.NAVY);
        table.getTableHeader().setForeground(Ui.NAVY);
    }

    private void load() {
        model.setRowCount(0);
        for (Supplier s : service.getAllSuppliers()) {
            model.addRow(new Object[]{s.getId(), s.getName(), s.getPhone(), s.getEmail(), s.getAddress(), s.getMedicineIds()});
        }
    }

    private JTextField f(String s) {
        return new JTextField(s, 18);
    }

    private void addSupplier() {
        try {
            JTextField n = f(""), p = f(""), e = f(""), a = f("");
            if (!Ui.form(this, "Add Supplier", "Add", new JComponent[]{n, p, e, a}, new String[]{"Name", "Phone", "Email", "Address"})) {
                return;
            }
            service.addSupplier(new Supplier(0, n.getText().trim(), p.getText().trim(), e.getText().trim(), a.getText().trim(), new ArrayList<>()));
            load();
        } catch (Exception ex) {
            Ui.error(this, ex);
        }
    }

    private Supplier selected() {
        int r = table.getSelectedRow();
        if (r < 0) {
            throw new IllegalArgumentException("Select a supplier.");
        }
        int id = (int) model.getValueAt(r, 0);
        return service.getAllSuppliers().stream().filter(s -> s.getId() == id).findFirst().orElseThrow();
    }

    private void update() {
        try {
            Supplier s = selected();
            JTextField n = f(s.getName()), p = f(s.getPhone()), e = f(s.getEmail()), a = f(s.getAddress());
            if (!Ui.form(this, "Update Supplier", "Update", new JComponent[]{n, p, e, a}, new String[]{"Name", "Phone", "Email", "Address"})) {
                return;
            }
            s.setName(n.getText().trim());
            s.setPhone(p.getText().trim());
            s.setEmail(e.getText().trim());
            s.setAddress(a.getText().trim());
            service.updateSupplier(s);
            load();
        } catch (Exception ex) {
            Ui.error(this, ex);
        }
    }

    private void delete() {
        try {
            Supplier s = selected();
            if (JOptionPane.showConfirmDialog(this, "Delete " + s.getName() + "?") == JOptionPane.YES_OPTION) {
                service.deleteSupplier(s.getId());
                load();
            }
        } catch (Exception ex) {
            Ui.error(this, ex);
        }
    }
}
