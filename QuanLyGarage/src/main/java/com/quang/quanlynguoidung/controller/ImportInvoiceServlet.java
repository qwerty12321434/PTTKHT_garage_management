package com.quang.quanlynguoidung.controller;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import com.quang.quanlynguoidung.dao.ImportInvoiceDAO;
import com.quang.quanlynguoidung.dao.SupplierDAO;
import com.quang.quanlynguoidung.model.ImportInvoice;
import com.quang.quanlynguoidung.model.Supplier;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/importInvoice")
public class ImportInvoiceServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private SupplierDAO supplierDAO;
    private ImportInvoiceDAO importInvoiceDAO;

    public void init() {
        supplierDAO = new SupplierDAO();
        importInvoiceDAO = new ImportInvoiceDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // 1. Lấy tham số từ URL
            int supplierId = Integer.parseInt(request.getParameter("supplierId"));
            String dateStartedStr = request.getParameter("dateStarted");
            String dateFinishedStr = request.getParameter("dateFinished");

            // 2. Chuyển đổi kiểu Date
            Date dateStarted = Date.valueOf(dateStartedStr);
            Date dateFinished = Date.valueOf(dateFinishedStr);

            // 3. Gọi các DAO để lấy dữ liệu
            Supplier supplier = supplierDAO.getSupplierById(supplierId);
            List<ImportInvoice> invoiceList = importInvoiceDAO.getInvoicesBySupplierAndDate(supplierId, dateStarted, dateFinished);

            // 4. Đặt thuộc tính (attribute) để gửi cho JSP
            request.setAttribute("supplier", supplier);
            request.setAttribute("invoiceList", invoiceList);
            request.setAttribute("dateStarted", dateStartedStr); // Gửi lại ngày để JSP hiển thị
            request.setAttribute("dateFinished", dateFinishedStr);

            // 5. Chuyển tiếp (forward) đến trang JSP
            RequestDispatcher dispatcher = request.getRequestDispatcher("ImportInvoiceView.jsp");
            dispatcher.forward(request, response);
            
        } catch (Exception e) {
            // Xử lý lỗi (ví dụ: supplierId không phải là số)
            throw new ServletException(e);
        }
    }
}