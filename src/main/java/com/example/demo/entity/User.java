package com.example.demo.entity;

public class User {
    private String username;
    private String password;

    // 无参构造（Spring必须）
    public User() {}

    // 全参构造（对应Dao的new User）
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // getter/setter
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}