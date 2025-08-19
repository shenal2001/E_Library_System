package com.elibrary.model;

import java.io.Serializable;

/**
 * JavaBean class for the 'users' table.
 * Represents both Librarian and Member.
 */
public class User implements Serializable {

    // Private fields corresponding to the columns in the 'users' table
    private int userId;
    private String name;
    private String phone;
    private String password;
    private String employeeId; // Will be null for members
    private String nic;        // Will be null for librarians
    private Role role;         // A User has a Role

    // Public no-argument constructor
    public User() {
    }
    
    // Getters and Setters for all fields

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getNic() {
        return nic;
    }

    public void setNic(String nic) {
        this.nic = nic;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}