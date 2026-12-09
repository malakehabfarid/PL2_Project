package com.pharmacy.gui;

import com.pharmacy.model.User;
import com.pharmacy.service.AuthService;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final JTextField username = new JTextField(18);
    private final JPasswordField password = new JPasswordField(18);

    public LoginFrame() {
        setTitle("Pharmacy Management System - Login"); // عنوان الصفحه
        setSize(800, 500); // حجم الواجهه
        setLocationRelativeTo(null); //
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel form = new JPanel(new GridLayout(3, 2, 10, 12));
        form.setBorder(BorderFactory.createEmptyBorder(25, 25, 15, 25));
        form.add(new JLabel("Username:"));
        form.add(username);
        form.add(new JLabel("Password:"));
        form.add(password);
        JButton login = new JButton("Login");
        JButton exit = new JButton("Exit");
        form.add(exit);
        form.add(login);
        add(form);
        login.addActionListener(e -> doLogin());
        exit.addActionListener(e -> System.exit(0));
        getRootPane().setDefaultButton(login);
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
