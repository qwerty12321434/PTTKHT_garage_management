package com.quang.quanlynguoidung.model;

public class ImportInvoicePart {

    private int id;
    private int quantity;
    private int price; // Đây là giá tại thời điểm nhập
    private int tblImportInvoiceId; // Khóa ngoại đến tblImportInvoice
    private int tblSparePartId;     // Khóa ngoại đến tblSparePart

    // Constructor rỗng
    public ImportInvoicePart() {
    }

    // Constructor đầy đủ
    public ImportInvoicePart(int id, int quantity, int price, int tblImportInvoiceId, int tblSparePartId) {
        this.id = id;
        this.quantity = quantity;
        this.price = price;
        this.tblImportInvoiceId = tblImportInvoiceId;
        this.tblSparePartId = tblSparePartId;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getTblImportInvoiceId() {
        return tblImportInvoiceId;
    }

    public void setTblImportInvoiceId(int tblImportInvoiceId) {
        this.tblImportInvoiceId = tblImportInvoiceId;
    }

    public int getTblSparePartId() {
        return tblSparePartId;
    }

    public void setTblSparePartId(int tblSparePartId) {
        this.tblSparePartId = tblSparePartId;
    }
}
