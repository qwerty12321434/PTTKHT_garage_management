package com.quang.quanlynguoidung.controller; 

import java.io.IOException;
import java.sql.Date; 
import java.sql.Time; 
import java.sql.SQLException; 

import java.time.LocalDate;
import java.time.LocalTime;

import com.quang.quanlynguoidung.dao.AppointmentDAO; 
import com.quang.quanlynguoidung.model.Appointment; 

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/appointment")
public class AppointmentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private AppointmentDAO appointmentDAO;

    public void init() {
        appointmentDAO = new AppointmentDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
    	String action = request.getParameter("action");

        if (action == null) {
            response.sendRedirect("HomeView.jsp");
            return;
        }

        try {
            if (action.equals("showConfirm")) {
                
                String dateStr = request.getParameter("appointmentDate");
                String timeStr = request.getParameter("appointmentTime");

                LocalDate selectedDate = LocalDate.parse(dateStr);
                LocalTime selectedTime = LocalTime.parse(timeStr);

                String errorMessage = appointmentDAO.getAvailableAppointments(selectedDate, selectedTime);
                
                if (errorMessage != null) {
                    request.setAttribute("errorMessage", errorMessage);
                    request.setAttribute("selectedDate", dateStr);
                    request.setAttribute("selectedTime", timeStr);
                    
                    RequestDispatcher dispatcher = request.getRequestDispatcher("ScheduleAppointmentView.jsp");
                    dispatcher.forward(request, response);
                    return;
                }
                
                request.setAttribute("selectedDate", dateStr);
                request.setAttribute("selectedTime", timeStr);
                RequestDispatcher dispatcher = request.getRequestDispatcher("ConfirmFormView.jsp");
                dispatcher.forward(request, response);
                
            } 
            else if (action.equals("save")) {
                String customerIdStr = request.getParameter("customerId");
                String dateStr = request.getParameter("appointmentDate");
                String timeStr = request.getParameter("appointmentTime");
                String reason = request.getParameter("reason");
                
                int customerId = Integer.parseInt(customerIdStr);
                Date sqlDate = Date.valueOf(dateStr);
                Time sqlTime = Time.valueOf(timeStr + ":00"); 
                
                Appointment newAppointment = new Appointment();
                newAppointment.setTblUserId(customerId);
                newAppointment.setAppointmentDate(sqlDate);
                newAppointment.setAppointmentTime(sqlTime);
                newAppointment.setReason(reason);
                
                appointmentDAO.saveAppointment(newAppointment);
                
                response.sendRedirect("HomeView.jsp?booking=success");
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("Lỗi xử lý dữ liệu hẹn lịch.", e);
        }
    }
}