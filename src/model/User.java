package model;

import java.io.Serializable;

public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    private int userId;
    private String name;
    private String email;
    private String password;
    private String role;


    public User(int userId, String name, String email, String password, String role) {

        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;

    }


    public int getUserId() {
        return userId;
    }


    public String getName() {
        return name;
    }


    public String getEmail() {
        return email;
    }


    public String getPassword() {
        return password;
    }


    public String getRole() {
        return role;
    }


    public void setPassword(String password) {
        this.password = password;
    }


    @Override
    public String toString() {

        return userId + "," +
                name + "," +
                email + "," +
                password + "," +
                role;
    }
}