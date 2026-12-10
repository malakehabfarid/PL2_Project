package com.pharmacy.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public final class Ui {
    public static final Color NAVY = Color.decode("#1E3A5F");
    public static final Color BEIGE = Color.decode("#CFC8BE");
    public static final Color WHITE = Color.decode("#FFFFFF");
    public static final Color LIGHT = Color.decode("#E5E7EB");
    public static final Color TEXT = Color.decode("#374151");
    public static final Font HEADING = new Font("Times New Roman", Font.BOLD, 24);
    private Ui() {}

    public static void installTheme() {
        UIManager.put("Panel.background", LIGHT);
        UIManager.put("OptionPane.background", WHITE);
        UIManager.put("OptionPane.messageForeground", TEXT);
        UIManager.put("Button.background", BEIGE);
        UIManager.put("Button.foreground", NAVY);
        UIManager.put("Button.font", new Font("Arial", Font.BOLD, 13));
        UIManager.put("TextField.background", WHITE);
        UIManager.put("TextField.foreground", TEXT);
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("Table.background", WHITE);
        UIManager.put("Table.foreground", TEXT);
        UIManager.put("Table.selectionBackground", NAVY);
        UIManager.put("Table.selectionForeground", WHITE);
    }

    public static JLabel heading(String title) {
        JLabel h = new JLabel(title);
        h.setFont(HEADING);
        h.setForeground(NAVY);
        return h;
    }
    public static JPanel page(String title) {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBackground(LIGHT);
        p.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        p.add(heading(title), BorderLayout.NORTH);
        return p;
    }
    public static JButton button(String text) {
        JButton b = new JButton(text);
        b.setBackground(BEIGE); b.setForeground(NAVY); b.setFocusPainted(false);
        b.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(NAVY), BorderFactory.createEmptyBorder(8, 14, 8, 14)));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { b.setBackground(NAVY); b.setForeground(WHITE); }
            public void mouseExited(java.awt.event.MouseEvent e) { b.setBackground(BEIGE); b.setForeground(NAVY); }
        });
        return b;
    }
    public static DefaultTableModel model(String... cols) {
        return new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
    }
    public static void error(Component parent, Exception e) { JOptionPane.showMessageDialog(parent, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); }
    public static String ask(Component p, String label) { return JOptionPane.showInputDialog(p, label); }
    public static String ask(Component p, String label, String initial) { return (String) JOptionPane.showInputDialog(p, label, "Input", JOptionPane.QUESTION_MESSAGE, null, null, initial); }
    public static int askInt(Component p, String label) { return Integer.parseInt(ask(p, label).trim()); }
    public static int askInt(Component p, String label, String initial) { return Integer.parseInt(ask(p, label, initial).trim()); }
    public static double askDouble(Component p, String label) { return Double.parseDouble(ask(p, label).trim()); }
    public static double askDouble(Component p, String label, String initial) { return Double.parseDouble(ask(p, label, initial).trim()); }

    public static boolean form(Component parent, String title, String submitText, JComponent[] fields, String[] labels) {
        JPanel form = new JPanel(new GridBagLayout()); form.setBackground(WHITE);
        GridBagConstraints c = new GridBagConstraints(); c.insets = new Insets(7, 9, 7, 9); c.fill = GridBagConstraints.HORIZONTAL;
        for (int i=0;i<fields.length;i++) {
            c.gridx=0; c.gridy=i; c.weightx=0; form.add(new JLabel(labels[i]),c);
            c.gridx=1; c.weightx=1; form.add(fields[i],c);
        }
        Object[] options = {submitText, "Cancel"};
        int result = JOptionPane.showOptionDialog(parent, form, title, JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
        return result == 0;
    }
}
