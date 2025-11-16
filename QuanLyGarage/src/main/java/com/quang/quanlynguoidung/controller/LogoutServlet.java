package com.quang.quanlynguoidung.controller; // Đổi tên file thành LogoutServlet.java

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        // Lấy session hiện tại
        HttpSession session = request.getSession(false); // false = không tạo session mới nếu chưa có
        
        if (session != null) {
            session.invalidate();
        }
        response.sendRedirect("login.jsp");
    }
}