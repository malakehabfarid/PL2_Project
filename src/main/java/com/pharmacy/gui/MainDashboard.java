package com.pharmacy.gui;

import com.pharmacy.model.Role;
import com.pharmacy.model.User;
import com.pharmacy.gui.user.UserPanel;
import com.pharmacy.gui.medicine.MedicinePanel;
import com.pharmacy.gui.supplier.SupplierPanel;
import com.pharmacy.gui.sales.SalesPanel;
import com.pharmacy.gui.inventory.InventoryPanel;
import com.pharmacy.gui.reports.ReportsPanel;
import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {

    private final User user;
    private final JPanel content = new JPanel(new BorderLayout());

    public MainDashboard(User user) {
        this.user = user;
        setTitle("Pharmacy Management System - " + user.getRole());
        setSize(1050, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        JLabel welcome = new JLabel("  Welcome, " + user.getName() + "  |  Role: " + user.getRole());
        welcome.setFont(new Font("SansSerif", Font.BOLD, 16));
        welcome.setBorder(BorderFactory.createEmptyBorder(12, 8, 12, 8));
        add(welcome, BorderLayout.NORTH);
        JPanel nav = new JPanel(new GridLayout(0, 1, 5, 5));
        nav.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        nav.setPreferredSize(new Dimension(190, 0));
        if (user.getRole() == Role.ADMIN) {
            addButton(nav, "Users", () -> show(new UserPanel()));
            addButton(nav, "Medicines", () -> show(new MedicinePanel()));
            addButton(nav, "Suppliers", () -> show(new SupplierPanel()));
            addButton(nav, "Reports", () -> show(new ReportsPanel()));
        } else if (user.getRole() == Role.PHARMACIST) {
            addButton(nav, "New Sale", () -> show(new SalesPanel(user)));
            addButton(nav, "Medicines / Stock", () -> show(new InventoryPanel(false)));
        } else if (user.getRole() == Role.EMPLOYEE) {
            addButton(nav, "Inventory", () -> show(new InventoryPanel(true)));
        }
        JButton logout = new JButton("Logout");
        logout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        nav.add(logout);
        add(nav, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);
        show(new JPanel());
    }

    private void addButton(JPanel p, String text, Runnable action) {
        JButton b = new JButton(text);
        b.addActionListener(e -> action.run());
        p.add(b);
    }

    private void show(JPanel panel) {
        content.removeAll();
        content.add(panel, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }
}
