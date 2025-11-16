package com.quang.quanlynguoidung.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.Date; // MỚI: Cần import java.sql.Date

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.quang.quanlynguoidung.dao.UserDAO;
import com.quang.quanlynguoidung.model.User;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDAO userDAO;

    public void init() {
        userDAO = new UserDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        
        // SỬA: Lấy các tham số mới, xóa name và country
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String dateOfBirthStr = request.getParameter("dateOfBirth"); // MỚI
        String address = request.getParameter("address"); // MỚI
        String phoneNumber = request.getParameter("phoneNumber"); // MỚI
        
        // Chuyển đổi String (từ form) sang java.sql.Date
        Date sqlDate = null;
        try {
            if (dateOfBirthStr != null && !dateOfBirthStr.isEmpty()) {
                sqlDate = Date.valueOf(dateOfBirthStr);
            }
        } catch (IllegalArgumentException e) {
            // Xử lý nếu định dạng ngày tháng không hợp lệ, ví dụ:
            // response.sendRedirect("register.jsp?error=dateformat");
            // return;
            throw new ServletException("Định dạng ngày tháng không hợp lệ. Vui lòng dùng YYYY-MM-DD.", e);
        }
        
        // SỬA: Dùng constructor mới của User
        User newUser = new User(username, password, email, sqlDate, address, phoneNumber);
        
        try {
            userDAO.insertUser(newUser);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        
        response.sendRedirect("login.jsp?register=success");
    }
}