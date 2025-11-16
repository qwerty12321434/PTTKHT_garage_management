package com.quang.quanlynguoidung.controller;

import java.io.IOException;

import org.mindrot.jbcrypt.BCrypt;

import com.quang.quanlynguoidung.dao.UserDAO;
import com.quang.quanlynguoidung.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDAO userDAO;

    public void init() {
        userDAO = new UserDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String plainTextPassword = request.getParameter("password"); 

        User user = userDAO.getUserByUsername(username);

        if (user != null && BCrypt.checkpw(plainTextPassword, user.getPassword())) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            response.sendRedirect("HomeView.jsp"); 
        } else {
            response.sendRedirect("login.jsp?error=true");
        }
    }
}