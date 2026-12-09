package com.pharmacy.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public final class Ui {

    private Ui() {
    }

    public static JPanel page(String title) {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel h = new JLabel(title);
        h.setFont(new Font("SansSerif", Font.BOLD, 22));
        p.add(h, BorderLayout.NORTH);
        return p;
    }

    public static DefaultTableModel model(String... cols) {
        return new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
    }

    public static void error(Component parent, Exception e) {
        JOptionPane.showMessageDialog(parent, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static String ask(Component p, String label) {
        return JOptionPane.showInputDialog(p, label);
    }

    public static String ask(Component p, String label, String initial) {
        return (String) JOptionPane.showInputDialog(p, label, "Input", JOptionPane.QUESTION_MESSAGE, null, null, initial);
    }

    public static int askInt(Component p, String label) {
        return Integer.parseInt(ask(p, label).trim());
    }

    public static int askInt(Component p, String label, String initial) {
        return Integer.parseInt(ask(p, label, initial).trim());
    }

    public static double askDouble(Component p, String label) {
        return Double.parseDouble(ask(p, label).trim());
    }

    public static double askDouble(Component p, String label, String initial) {
        return Double.parseDouble(ask(p, label, initial).trim());
    }
}
