package com.quang.quanlynguoidung.controller;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import com.quang.quanlynguoidung.dao.StatisticsSupplierDAO;
import com.quang.quanlynguoidung.model.StatisticsSupplier;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/statisticsReport")
public class StatisticsSupplierServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private StatisticsSupplierDAO statisticsSupplierDAO;

    public void init() {
        statisticsSupplierDAO = new StatisticsSupplierDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Lấy ngày bắt đầu và ngày kết thúc từ form
        String dateStartedStr = request.getParameter("dateStarted");
        String dateFinishedStr = request.getParameter("dateFinished");
        
        // 2. Chuyển đổi String sang java.sql.Date
        Date dateStarted = null;
        Date dateFinished = null;
        
        try {
            dateStarted = Date.valueOf(dateStartedStr);
            dateFinished = Date.valueOf(dateFinishedStr);
        } catch (IllegalArgumentException e) {
            // Xử lý lỗi nếu ngày tháng không hợp lệ
            // (Bạn có thể thêm thông báo lỗi)
            response.sendRedirect("statisticsReport.jsp?error=dateformat");
            return;
        }

        // 3. Gọi DAO để lấy danh sách thống kê
        List<StatisticsSupplier> statsList = statisticsSupplierDAO.getStatisticsByDate(dateStarted, dateFinished);

        // 4. Gửi danh sách này (và ngày đã chọn) về lại trang JSP
        request.setAttribute("statisticsList", statsList);
        request.setAttribute("dateStarted", dateStartedStr); // Gửi lại để hiển thị
        request.setAttribute("dateFinished", dateFinishedStr); // Gửi lại để hiển thị

        // 5. Forward về trang JSP
        RequestDispatcher dispatcher = request.getRequestDispatcher("SupplierStatisticsView.jsp");
        dispatcher.forward(request, response);
    }
}
