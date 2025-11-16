package com.quang.quanlynguoidung.model;

import java.sql.Date; // Import java.sql.Date

public class User {
    
    // Đã cập nhật các trường để khớp với tblUser
    protected int id;
    protected String username;
    protected String password;
    protected Date dateOfBirth; // MỚI
    protected String address; // MỚI
    protected String email;
    protected String phoneNumber; // MỚI
    protected String role;

    public User() {}

    // Constructor dùng khi đăng ký (chưa có id, chưa có role)
    public User(String username, String password, String email, Date dateOfBirth, String address, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    // Constructor dùng khi lấy user từ database (đầy đủ)
    public User(int id, String username, String password, Date dateOfBirth, String address, String email, String phoneNumber, String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.role = role;
    }

    // --- Getters and Setters ---
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public Date getDateOfBirth() {
        return dateOfBirth;
    }
    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }

    // Xóa
    // getName, setName, getCountry, setCountry
}