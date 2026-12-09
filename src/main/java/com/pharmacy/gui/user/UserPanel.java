package com.pharmacy.gui.user;

import com.pharmacy.gui.Ui;
import com.pharmacy.model.*;
import com.pharmacy.service.UserService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UserPanel extends JPanel {

    private final UserService service = new UserService();
    private final DefaultTableModel model = Ui.model("ID", "Name", "Username", "Role", "Phone", "Email", "Active");
    private final JTable table = new JTable(model);

    public UserPanel() {
        setLayout(new BorderLayout(8, 8));
        add(new JLabel("User Management"), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel buttons = new JPanel();
        JButton add = new JButton("Add"), edit = new JButton("Update"), del = new JButton("Delete"), refresh = new JButton("Refresh");
        buttons.add(add);
        buttons.add(edit);
        buttons.add(del);
        buttons.add(refresh);
        add(buttons, BorderLayout.SOUTH);
        add.addActionListener(e -> addUser());
        edit.addActionListener(e -> editUser());
        del.addActionListener(e -> deleteUser());
        refresh.addActionListener(e -> load());
        load();
    }

    private void load() {
        model.setRowCount(0);
        for (User u : service.getAllUsers()) {
            model.addRow(new Object[]{u.getId(), u.getName(), u.getUsername(), u.getRole(), u.getPhone(), u.getEmail(), u.isActive()});
        }
    }

    private void addUser() {
        try {
            String name = Ui.ask(this, "Name:");
            if (name == null) {
                return;
            }
            String username = Ui.ask(this, "Username:");
            if (username == null) {
                return;
            }
            String password = Ui.ask(this, "Password:");
            if (password == null) {
                return;
            }
            Role role = (Role) JOptionPane.showInputDialog(this, "Role:", "User Role", JOptionPane.QUESTION_MESSAGE, null, Role.values(), Role.EMPLOYEE);
            if (role == null) {
                return;
            }
            String phone = Ui.ask(this, "Phone:");
            String email = Ui.ask(this, "Email:");
            service.addUser(new User(0, name, username, password, role, phone, email, true));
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
            String n = Ui.ask(this, "Name:", u.getName());
            if (n == null) {
                return;
            }
            u.setName(n);
            String phone = Ui.ask(this, "Phone:", u.getPhone());
            if (phone == null) {
                return;
            }
            u.setPhone(phone);
            String email = Ui.ask(this, "Email:", u.getEmail());
            if (email == null) {
                return;
            }
            u.setEmail(email);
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
