package com.quang.quanlynguoidung.model;

public class SparePart {

    private int id;
    private String partName;
    private String description;
    private int unitPrice;
    private int quantityInStock;

    // Constructor rỗng
    public SparePart() {
    }

    // Constructor đầy đủ
    public SparePart(int id, String partName, String description, int unitPrice, int quantityInStock) {
        this.id = id;
        this.partName = partName;
        this.description = description;
        this.unitPrice = unitPrice;
        this.quantityInStock = quantityInStock;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPartName() {
        return partName;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(int unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }

    public void setQuantityInStock(int quantityInStock) {
        this.quantityInStock = quantityInStock;
    }
}
