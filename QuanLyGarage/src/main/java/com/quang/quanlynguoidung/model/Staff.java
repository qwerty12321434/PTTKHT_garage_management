package com.quang.quanlynguoidung.model;

public class Staff {

    private int tblStaffId; // Khớp với cột tblStaffId (vừa là PK, vừa là FK)
    private String position;

    // Constructor rỗng
    public Staff() {
    }

    // Constructor đầy đủ
    public Staff(int tblStaffId, String position) {
        this.tblStaffId = tblStaffId;
        this.position = position;
    }

    // Getters and Setters
    public int getTblStaffId() {
        return tblStaffId;
    }

    public void setTblStaffId(int tblStaffId) {
        this.tblStaffId = tblStaffId;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}
