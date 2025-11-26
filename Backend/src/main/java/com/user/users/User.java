package com.user.users;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "USERSDETAIL")
public class User {

    @Id
    private long id;
    private String name;
    private String password;

    // Default constructor
    public User() {
    }

    // Parameterized constructor
    public User(long id, String name, String password) {
        super();
        this.id = id;
        this.name = name;
        this.password = password;
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}