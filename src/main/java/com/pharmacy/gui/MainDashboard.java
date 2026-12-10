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
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainDashboard extends JFrame {

    private final User user;
    private final JPanel content = new JPanel(new BorderLayout());

    public MainDashboard(User user) {
        Ui.installTheme();
        this.user = user;
        setTitle("Pharmacy Management System");
        setSize(1100, 700);
        setMinimumSize(new Dimension(850, 560));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Ui.WHITE);
        header.setBorder(new EmptyBorder(12, 22, 12, 18));
        JLabel brand = Ui.heading("PHARMACY  |  Management System");
        brand.setFont(new Font("Times New Roman", Font.BOLD, 22));
        JLabel account = new JLabel(user.getName() + "  •  " + user.getRole());
        account.setForeground(Ui.TEXT);
        header.add(brand, BorderLayout.WEST);
        header.add(account, BorderLayout.EAST);

        JPanel navItems = new JPanel(new FlowLayout(FlowLayout.LEFT, 7, 7));
        navItems.setOpaque(false);
        JPanel nav = new JPanel(new BorderLayout());
        nav.setBackground(Ui.NAVY);
        nav.setBorder(new EmptyBorder(2, 12, 2, 12));
        if (user.getRole() == Role.ADMIN) {
            addNav(navItems, "Dashboard", this::showHome);
            addNav(navItems, "Users", () -> show(new UserPanel()));
            addNav(navItems, "Medicines", () -> show(new MedicinePanel()));
            addNav(navItems, "Suppliers", () -> show(new SupplierPanel()));
            addNav(navItems, "Reports", () -> show(new ReportsPanel()));
        } else if (user.getRole() == Role.PHARMACIST) {
            addNav(navItems, "Dashboard", this::showHome);
            addNav(navItems, "Medicines", () -> show(new InventoryPanel(false)));
            addNav(navItems, "New Sale", () -> show(new SalesPanel(user)));
        } else {
            addNav(navItems, "Dashboard", this::showHome);
            addNav(navItems, "Inventory", () -> show(new InventoryPanel(true)));
            addNav(navItems, "Reports", () -> show(new ReportsPanel()));
        }
        JButton logout = navButton("Logout");
        logout.setBackground(Ui.BEIGE);
        logout.setForeground(Ui.NAVY);
        logout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        nav.add(navItems, BorderLayout.WEST);
        nav.add(logout, BorderLayout.EAST);
        JPanel top = new JPanel(new BorderLayout());
        top.add(header, BorderLayout.NORTH);
        top.add(nav, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);
        content.setBackground(Ui.LIGHT);
        content.setBorder(new EmptyBorder(18, 20, 18, 20));
        add(content, BorderLayout.CENTER);
        showHome();
    }

    private JButton navButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Arial", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(9, 15, 9, 15));
        b.setBackground(Ui.NAVY);
        b.setForeground(Ui.NAVY);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                b.setBackground(Ui.BEIGE);
                b.setForeground(Ui.NAVY);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                if (!text.equals("Logout")) {
                    b.setBackground(Ui.NAVY);
                    b.setForeground(Ui.NAVY);
                }
            }
        });
        return b;
    }

    private void addNav(JPanel p, String text, Runnable action) {
        JButton b = navButton(text);
        b.addActionListener(e -> action.run());
        p.add(b);
    }

    private void showHome() {
        JPanel home = new JPanel(new GridBagLayout());
        home.setBackground(Ui.LIGHT);
        JPanel welcome = new JPanel(new GridLayout(2, 1, 5, 8));
        welcome.setBackground(Ui.WHITE);
        welcome.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Ui.BEIGE), new EmptyBorder(28, 35, 28, 35)));
        JLabel title = new JLabel("Welcome, " + user.getName() + "!", SwingConstants.CENTER);
        title.setFont(new Font("Times New Roman", Font.BOLD, 28));
        title.setForeground(Ui.NAVY);
        JLabel subtitle = new JLabel("Choose a section from the navigation bar to get started.", SwingConstants.CENTER);
        subtitle.setForeground(Ui.TEXT);
        welcome.add(title);
        welcome.add(subtitle);
        home.add(welcome);
        content.removeAll();
        content.add(home, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }

    private void show(JPanel panel) {
        content.removeAll();
        content.add(panel, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }
}
