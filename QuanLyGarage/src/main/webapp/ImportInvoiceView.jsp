<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Hóa đơn nhà cung cấp</title>
    <style>
        /* (Sao chép toàn bộ CSS từ file statisticsReport.jsp) */
        body {
            font-family: Arial, sans-serif; background-color: #f0f2f5;
            display: flex; justify-content: center; align-items: center;
            min-height: 100vh; margin: 0; color: #333; padding: 2rem 0;
        }
        .card-container {
            background-color: #ffffff; padding: 2.5rem; border-radius: 8px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1); width: 600px;
        }
        h1 { text-align: center; margin-top: 0; margin-bottom: 1.5rem; }
        .back-link {
            display: block; text-align: center; margin-top: 1.5rem;
            color: #007bff; text-decoration: none;
        }
        .back-link:hover { text-decoration: underline; }
        .styled-table {
            width: 100%; border-collapse: collapse; margin-top: 2rem; font-size: 0.95rem;
        }
        .styled-table thead tr {
            background-color: #007bff; color: #ffffff; text-align: left;
        }
        .styled-table th, .styled-table td {
            padding: 12px 15px; border: 1px solid #ddd;
        }
        .styled-table tbody tr { border-bottom: 1px solid #f0f0f0; }
        .styled-table tbody tr:nth-of-type(even) { background-color: #f9f9f9; }
        .styled-table tbody tr:hover { background-color: #f1f1f1; }
        .action-link-table {
            color: #007bff; text-decoration: none; font-weight: bold;
        }
        .action-link-table:hover { text-decoration: underline; }
        
        /* MỚI: CSS cho hộp thông tin (lấy từ confirmAppointment.jsp) */
        .confirmation-details {
            background-color: #f9f9f9; border: 1px solid #eee;
            border-radius: 5px; padding: 1.5rem; margin-bottom: 1.5rem;
        }
        .detail-row {
            display: flex; justify-content: space-between;
            padding: 0.6rem 0; border-bottom: 1px solid #eee;
        }
        .detail-row:last-child { border-bottom: none; }
        .detail-row strong { color: #555; }
        .detail-row span { font-weight: bold; color: #0056b3; }
    </style>
</head>
<body>
    <div class="card-container">
        <h1>Invoices</h1>
        
        <%-- CẬP NHẬT: Hiển thị thông tin thật từ ${requestScope} --%>
        <div class="confirmation-details">
            <div class="detail-row">
                <strong>Supplier:</strong>
                <span>${requestScope.supplier.supplierName}</span>
            </div>
            <div class="detail-row">
                <strong>From Date:</strong>
                <span>${requestScope.dateStarted}</span>
            </div>
            <div class="detail-row">
                <strong>To Date:</strong>
                <span>${requestScope.dateFinished}</span>
            </div>
        </div>

        <table class="styled-table">
            <thead>
                <tr>
                    <th>Invoice ID</th>
                    <th>Date Created</th>
                    <th>Total Amount</th>
                    <th>Details</th>
                </tr>
            </thead>
            <tbody>
                <%-- Dùng c:forEach để lặp qua danh sách hóa đơn --%>
                <c:forEach var="invoice" items="${requestScope.invoiceList}">
                    <tr>
                        <td>HD-${invoice.id}</td>
                        <td>${invoice.invoiceDate}</td>
                        <td>${invoice.totalAmount} VNĐ</td>
                        <td>
                            <%-- Link động cho bước tiếp theo --%>
                            <a href="detailInvoice?invoiceId=${invoice.id}&dateStarted=${requestScope.dateStarted}&dateFinished=${requestScope.dateFinished}" class="action-link-table">View</a>
                        </td>
                    </tr>
                </c:forEach>
                
                <%-- Báo nếu không tìm thấy kết quả --%>
                <c:if test="${empty requestScope.invoiceList}">
                    <tr>
                        <td colspan="4" style="text-align: center;">No invoices found for this time period.</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
        
        <a href="SupplierStatisticsView.jsp" class="back-link">Back (btnBack)</a>
    </div>
</body>
</html>