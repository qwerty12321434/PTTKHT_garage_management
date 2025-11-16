<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Thống kê nhà cung cấp</title>
    <style>
        body {
            font-family: Arial, sans-serif; background-color: #f0f2f5;
            display: flex; justify-content: center; align-items: center;
            min-height: 100vh; margin: 0; color: #333; padding: 2rem 0;
        }
        .card-container {
            background-color: #ffffff; padding: 2.5rem; border-radius: 8px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1); width: 600px; /* Rộng hơn để chứa bảng */
        }
        h1 { text-align: center; margin-top: 0; margin-bottom: 1.5rem; }
        .form-group { margin-bottom: 1.25rem; }
        .form-group label { display: block; margin-bottom: 0.5rem; font-weight: bold; }
        .form-group input {
            width: 100%; padding: 0.75rem; border: 1px solid #ddd;
            border-radius: 4px; box-sizing: border-box;
        }
        .btn-primary {
            width: 100%; padding: 0.75rem; border: none; border-radius: 4px;
            background-color: #007bff; color: white; font-size: 1rem;
            font-weight: bold; cursor: pointer; transition: background-color 0.3s ease;
        }
        .btn-primary:hover { background-color: #0056b3; }
        .back-link {
            display: block; text-align: center; margin-top: 1.5rem;
            color: #007bff; text-decoration: none;
        }
        .back-link:hover { text-decoration: underline; }
        
        /* MỚI: CSS cho bảng */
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
    </style>
</head>
<body>

    <div class="card-container">
        <h1>Supplier Statistics</h1>
        
        <form action="statisticsReport" method="post">
            <div class="form-group">
                <label for="dateStarted">From Date:</label>
                <%-- CẬP NHẬT: Thêm "value" để giữ lại ngày đã tìm kiếm --%>
                <input type="date" id="dateStarted" name="dateStarted" 
                       value="${requestScope.dateStarted}" required />
            </div>
            <div class="form-group">
                <label for="dateFinished">To Date:</label>
                <%-- CẬP NHẬT: Thêm "value" để giữ lại ngày đã tìm kiếm --%>
                <input type="date" id="dateFinished" name="dateFinished" 
                       value="${requestScope.dateFinished}" required />
            </div>
            <button type="submit" class="btn-primary">View Statistics (btnSearch)</button>
        </form>

        <hr style="border: 0; border-top: 1px solid #eee; margin: 2rem 0;">
        
        <h2 style="text-align: center;">Statistical Results</h2>
        
        <table class="styled-table">
            <thead>
                <tr>
                    <th>Supplier</th>
                    <th>Order Count</th>
                    <th>Total Amount</th>
                    <th>Details</th>
                </tr>
            </thead>
            <tbody>
                <%-- CẬP NHẬT: Dùng JSTL để lặp qua kết quả từ Servlet --%>
                <c:forEach var="stat" items="${requestScope.statisticsList}">
                    <tr>
                        <td>${stat.supplier.supplierName}</td>
                        <td>${stat.quantity}</td>
                        <td>
                            <%-- TODO: Bạn nên thêm hàm format tiền tệ (NumberFormat) --%>
                            ${stat.totalAmount} VNĐ
                        </td>
                        <td>
                            <%-- CẬP NHẬT: Tạo link động cho bước tiếp theo --%>
                            <a href="importInvoice?supplierId=${stat.supplier.id}&dateStarted=${requestScope.dateStarted}&dateFinished=${requestScope.dateFinished}" 
                               class="action-link-table">View Orders</a>
                        </td>
                    </tr>
                </c:forEach>
                
                <%-- Báo nếu không tìm thấy kết quả --%>
                <c:if test="${empty requestScope.statisticsList}">
                    <tr>
                        <td colspan="4" style="text-align: center;">No data found for this time period.</td>
                    </tr>
                </c:if>
            </tbody>
        </table>

        <a href="home.jsp" class="back-link">Back to Home Page</a>
    </div>

</body>
</html>