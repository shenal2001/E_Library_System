package com.elibrary.model;

import java.io.Serializable;

/**
 * JavaBean class for the 'roles' table.
 * Implements Serializable to allow the object to be written to a session.
 */
public class Role implements Serializable {

    // Private fields corresponding to the columns in the 'roles' table
    private int roleId;
    private String roleName;

    // Public no-argument constructor (a JavaBean requirement)
    public Role() {
    }

    // Public getter for roleId
    public int getRoleId() {
        return roleId;
    }

    // Public setter for roleId
    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    // Public getter for roleName
    public String getRoleName() {
        return roleName;
    }

    // Public setter for roleName
    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
}