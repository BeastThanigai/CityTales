package com.example.citytales.models;

public class User {

    private String _id;
    private String name;
    private String email;
    private String password; // only used for login/register

    public User() {}

    // --- Getters ---
    public String getId() { return _id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }

    // --- Setters ---
    public void setId(String id) { this._id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
}
