package com.quang.quanlynguoidung.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

import com.quang.quanlynguoidung.model.Appointment;

public class AppointmentDAO extends DAO {

    private static final String INSERT_APPOINTMENT_SQL = 
        "INSERT INTO tblAppointment (appointmentDate, appointmentTime, reason, status, tblUserId) VALUES (?, ?, ?, ?, ?);";

    public AppointmentDAO() {}

    
    public String getAvailableAppointments(LocalDate appDate, LocalTime appTime) {
        
        LocalDateTime selectedDateTime = LocalDateTime.of(appDate, appTime);

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime maxLimit = now.plusMonths(6);

        if (selectedDateTime.isBefore(now)) {
            return "Cannot schedule an appointment in the past. Please select a future date and time.";
        } else if (selectedDateTime.isAfter(maxLimit)) {
            return "Appointments can only be scheduled up to 6 months in advance.";
        }
        return null;
    }
    
    public void saveAppointment(Appointment appointment) throws SQLException {
        System.out.println(INSERT_APPOINTMENT_SQL);
        
        try (Connection connection = getConnection(); 
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_APPOINTMENT_SQL)) {
            
            preparedStatement.setDate(1, appointment.getAppointmentDate());
            preparedStatement.setTime(2, appointment.getAppointmentTime());
            preparedStatement.setString(3, appointment.getReason());
            preparedStatement.setString(4, "Pending");
            preparedStatement.setInt(5, appointment.getTblUserId());
            
            System.out.println(preparedStatement);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            printSQLException(e);
            throw e;
        }
    }
}