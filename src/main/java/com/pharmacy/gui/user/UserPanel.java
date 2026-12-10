package com.pharmacy.gui.user;

import com.pharmacy.gui.Ui;
import com.pharmacy.model.*;
import com.pharmacy.service.UserService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UserPanel extends JPanel {

    private final UserService service = new UserService();
    private final DefaultTableModel model = Ui.model("ID", "Name", "Username", "Role", "Phone", "Email", "Active");
    private final JTable table = new JTable(model);

    public UserPanel() {
        setLayout(new BorderLayout(8, 8));
        add(Ui.heading("User Management"), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel b = new JPanel();
        b.setBackground(Ui.LIGHT);
        JButton a = Ui.button("Add"), u = Ui.button("Update"), d = Ui.button("Delete"), r = Ui.button("Refresh");
        for (JButton x : new JButton[]{a, u, d, r}) {
            b.add(x);
        }
        add(b, BorderLayout.SOUTH);
        a.addActionListener(e -> addUser());
        u.addActionListener(e -> editUser());
        d.addActionListener(e -> deleteUser());
        r.addActionListener(e -> load());
        load();
        table.setRowHeight(27);
        table.getTableHeader().setBackground(Ui.NAVY);
        table.getTableHeader().setForeground(Ui.NAVY);
    }

    private void load() {
        model.setRowCount(0);
        for (User u : service.getAllUsers()) {
            model.addRow(new Object[]{u.getId(), u.getName(), u.getUsername(), u.getRole(), u.getPhone(), u.getEmail(), u.isActive()});
        }
    }

    private JTextField f(String s) {
        return new JTextField(s, 18);
    }

    private void addUser() {
        try {
            JTextField n = f(""), un = f(""), pw = f(""), ph = f(""), em = f("");
            JComboBox<Role> role = new JComboBox<>(Role.values());
            JCheckBox active = new JCheckBox("Active", true);
            if (!Ui.form(this, "Add User", "Add", new JComponent[]{n, un, pw, role, ph, em, active}, new String[]{"Full Name", "Username", "Password", "Role", "Phone", "Email", "Account Status"})) {
                return;
            }
            service.addUser(new User(0, n.getText().trim(), un.getText().trim(), pw.getText(), (Role) role.getSelectedItem(), ph.getText().trim(), em.getText().trim(), active.isSelected()));
            load();
        } catch (Exception ex) {
            Ui.error(this, ex);
        }
    }

    private User selected() {
        int r = table.getSelectedRow();
        if (r < 0) {
            throw new IllegalArgumentException("Select a user first.");
        }
        return service.findById((int) model.getValueAt(r, 0));
    }

    private void editUser() {
        try {
            User u = selected();
            JTextField n = f(u.getName()), un = f(u.getUsername()), pw = f(u.getPassword()), ph = f(u.getPhone()), em = f(u.getEmail());
            JComboBox<Role> role = new JComboBox<>(Role.values());
            role.setSelectedItem(u.getRole());
            JCheckBox active = new JCheckBox("Active", u.isActive());
            if (!Ui.form(this, "Update User", "Update", new JComponent[]{n, un, pw, role, ph, em, active}, new String[]{"Full Name", "Username", "Password", "Role", "Phone", "Email", "Account Status"})) {
                return;
            }
            u.setName(n.getText().trim());
            u.setUsername(un.getText().trim());
            u.setPassword(pw.getText());
            u.setRole((Role) role.getSelectedItem());
            u.setPhone(ph.getText().trim());
            u.setEmail(em.getText().trim());
            u.setActive(active.isSelected());
            service.updateUser(u);
            load();
        } catch (Exception ex) {
            Ui.error(this, ex);
        }
    }

    private void deleteUser() {
        try {
            User u = selected();
            if (JOptionPane.showConfirmDialog(this, "Delete " + u.getName() + "?") == JOptionPane.YES_OPTION) {
                service.deleteUser(u.getId());
                load();
            }
        } catch (Exception ex) {
            Ui.error(this, ex);
        }
    }
}
