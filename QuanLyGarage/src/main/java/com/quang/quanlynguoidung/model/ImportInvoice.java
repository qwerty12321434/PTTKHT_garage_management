package com.quang.quanlynguoidung.model;

import java.sql.Date; // Cần import java.sql.Date

public class ImportInvoice {

    private int id;
    private Date invoiceDate;
    private int totalAmount;
    private int tblSupplierId; // Khóa ngoại đến tblSupplier
    private int tblStaffId;    // Khóa ngoại đến tblStaff

    // Constructor rỗng
    public ImportInvoice() {
    }

    // Constructor đầy đủ
    public ImportInvoice(int id, Date invoiceDate, int totalAmount, int tblSupplierId, int tblStaffId) {
        this.id = id;
        this.invoiceDate = invoiceDate;
        this.totalAmount = totalAmount;
        this.tblSupplierId = tblSupplierId;
        this.tblStaffId = tblStaffId;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(Date invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(int totalAmount) {
        this.totalAmount = totalAmount;
    }

    public int getTblSupplierId() {
        return tblSupplierId;
    }

    public void setTblSupplierId(int tblSupplierId) {
        this.tblSupplierId = tblSupplierId;
    }

    public int getTblStaffId() {
        return tblStaffId;
    }

    public void setTblStaffId(int tblStaffId) {
        this.tblStaffId = tblStaffId;
    }
}
