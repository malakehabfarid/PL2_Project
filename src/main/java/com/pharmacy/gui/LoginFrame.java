package com.pharmacy.gui;

import com.pharmacy.model.User;
import com.pharmacy.service.AuthService;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final JTextField username = new JTextField(18);
    private final JPasswordField password = new JPasswordField(18);

    public LoginFrame() {
        Ui.installTheme();
        setTitle("Pharmacy Management System - Login");
        setSize(660, 440);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel card = new JPanel(new BorderLayout(12, 18));
        card.setBackground(Ui.WHITE);
        card.setBorder(new EmptyBorder(25, 32, 25, 32));
        JLabel title = new JLabel("Pharmacy System", SwingConstants.CENTER);
        title.setFont(new Font("Times New Roman", Font.BOLD, 28));
        title.setForeground(Ui.NAVY);
        JLabel subtitle = new JLabel("Sign in to continue", SwingConstants.CENTER);
        subtitle.setForeground(Ui.TEXT);
        JPanel heading = new JPanel(new GridLayout(2, 1, 3, 3));
        heading.setBackground(Ui.WHITE);
        heading.add(title);
        heading.add(subtitle);
        JPanel form = new JPanel(new GridLayout(2, 2, 10, 13));
        form.setBackground(Ui.WHITE);
        form.add(new JLabel("Username"));
        form.add(username);
        form.add(new JLabel("Password"));
        form.add(password);
        JButton login = Ui.button("Login"), exit = Ui.button("Exit");
        JPanel actions = new JPanel(new GridLayout(1, 2, 10, 0));
        actions.setBackground(Ui.WHITE);
        actions.add(login);
        actions.add(exit);
        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setBackground(Ui.WHITE);
        center.add(form, BorderLayout.CENTER);
        center.add(actions, BorderLayout.SOUTH);
        card.add(heading, BorderLayout.NORTH);
        card.add(center, BorderLayout.CENTER);
        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(Ui.LIGHT);
        outer.setBorder(new EmptyBorder(20, 20, 20, 20));
        outer.add(card);
        add(outer);
        login.addActionListener(e -> doLogin());
        exit.addActionListener(e -> System.exit(0));
        getRootPane().setDefaultButton(login);
        // image 
//        ImageIcon icon = new ImageIcon("images/pharmacy_1.webp");
//        Image image = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
//        JLabel imageLabel = new JLabel(new ImageIcon(image));
//        imageLabel.setHorizontalAlignment(JLabel.CENTER);
//        add(imageLabel);
    }

    private void doLogin() {
        User user = new AuthService().login(username.getText().trim(), new String(password.getPassword()));
        if (user == null) {
            JOptionPane.showMessageDialog(this, "Invalid login or inactive account.");
            return;
        }
        new MainDashboard(user).setVisible(true);
        dispose();
    }
}
