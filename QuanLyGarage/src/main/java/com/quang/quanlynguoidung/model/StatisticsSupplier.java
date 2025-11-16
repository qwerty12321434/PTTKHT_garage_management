package com.quang.quanlynguoidung.model;

import java.sql.Date;

public class StatisticsSupplier {
    
    // Đối tượng Supplier được thống kê
    private Supplier supplier;
    
    // Số lượng hóa đơn nhập
    private int quantity; 
    
    // Tổng số tiền đã nhập
    private int totalAmount;

    // Các trường này chỉ dùng để DAO gửi về Servlet (tùy chọn)
    private Date dateStarted;
    private Date dateFinished;

    public StatisticsSupplier() {
    }

    // Getters and Setters
    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(int totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Date getDateStarted() {
        return dateStarted;
    }

    public void setDateStarted(Date dateStarted) {
        this.dateStarted = dateStarted;
    }

    public Date getDateFinished() {
        return dateFinished;
    }

    public void setDateFinished(Date dateFinished) {
        this.dateFinished = dateFinished;
    }
}