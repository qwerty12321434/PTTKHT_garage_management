<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Chi tiết Hóa đơn nhập</title>
    <style>
        /* (Sao chép toàn bộ CSS từ file supplierInvoice.jsp) */
        body {
            font-family: Arial, sans-serif; background-color: #f0f2f5;
            display: flex; justify-content: center; align-items: center;
            min-height: 100vh; margin: 0; color: #333; padding: 2rem 0;
        }
        .card-container {
            background-color: #ffffff; padding: 2.5rem; border-radius: 8px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1); width: 700px; /* Rộng hơn */
        }
        h1 { text-align: center; margin-top: 0; margin-bottom: 1.5rem; }
        .back-link {
            display: block; text-align: center; margin-top: 1.5rem;
            color: #007bff; text-decoration: none;
        }
        .back-link:hover { text-decoration: underline; }
        .styled-table {
            width: 100%; border-collapse: collapse; margin-top: 1.5rem; font-size: 0.95rem;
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
        <h1>Import Invoice Details</h1>
        
        <%-- Hiển thị thông tin hóa đơn (lbInvoiceDate, lbTotalAmount...) --%>
        <div class="confirmation-details">
            <div class="detail-row">
                <strong>Invoice ID:</strong>
                <%-- <span>${requestScope.invoice.id}</span> --%>
                <span>HD-001 (Demo)</span>
            </div>
            <div class="detail-row">
                <strong>Supplier:</strong>
                <%-- <span>${requestScope.supplier.name}</span> --%>
                <span>Supplier A (Demo)</span>
            </div>
            <div class="detail-row">
                <strong>Date Created:</strong>
                <%-- <span>${requestScope.invoice.invoiceDate}</span> --%>
                <span>2025-01-15 (Demo)</span>
            </div>
            <div class="detail-row">
                <strong>Total Amount:</strong>
                <%-- <span>${requestScope.invoice.totalAmount} VNĐ</span> --%>
                <span>20,000,000 VNĐ (Demo)</span>
            </div>
        </div>

        <h2 style="text-align: center; margin-top: 2rem;">Spare Part Details</h2>
        
        <%-- Bảng chi tiết phụ tùng (tbImportInvoicePart - suy luận từ diagram) --%>
        <table class="styled-table">
            <thead>
                <tr>
                    <th>Part Name</th>
                    <th>Description</th>
                    <th>Quantity</th>
                    <th>Unit Price</th>
                    <th>Subtotal</th>
                </tr>
            </thead>
            <tbody>
                <%-- Dữ liệu giả (placeholder) --%>
                <%-- Khi có backend, lặp qua ${requestScope.listImportInvoicePart} --%>
                <tr>
                    <td>Michelin Tire</td>
                    <td>High-performance tire</td>
                    <td>4</td>
                    <td>3,000,000 VNĐ</td>
                    <td>12,000,000 VNĐ</td>
                </tr>
                <tr>
                    <td>Castrol Oil</td>
                    <td>Synthetic Oil 5W-30</td>
                    <td>8</td>
                    <td>1,000,000 VNĐ</td>
                    <td>8,000,000 VNĐ</td>
                </tr>
            </tbody>
        </table>
        
        <%-- Nút Back (btnBack) --%>
        <a href="supplierInvoice.jsp" class="back-link">Back (btnBack)</a>
    </div>
</body>
</html>