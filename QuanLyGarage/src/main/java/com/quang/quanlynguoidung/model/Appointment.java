package com.quang.quanlynguoidung.model;

import java.sql.Date;
import java.sql.Time;

public class Appointment {
    private int id;
    private Date appointmentDate;
    private Time appointmentTime;
    private String reason;
    private String status;
    private int tblUserId; // Lưu ID của user đặt lịch

    // Constructors
    public Appointment() {
    }

    public Appointment(int id, Date appointmentDate, Time appointmentTime, String reason, String status, int tblUserId) {
        this.id = id;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.reason = reason;
        this.status = status;
        this.tblUserId = tblUserId;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(Date appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public Time getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(Time appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getTblUserId() {
        return tblUserId;
    }

    public void setTblUserId(int tblUserId) {
        this.tblUserId = tblUserId;
    }
}