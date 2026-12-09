package com.pharmacy.model;

public class User {
    private int id;
    private String name;
    private String username;
    private String password;
    private Role role;
    private String phone;
    private String email;
    private boolean active;

    public User() {}

    public User(int id, String name, String username, String password, Role role,
                String phone, String email, boolean active) {
        this.id = id; this.name = name; this.username = username; this.password = password;
        this.role = role; this.phone = phone; this.email = email; this.active = active;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override public String toString() { return name + " (" + role + ")"; }
}
