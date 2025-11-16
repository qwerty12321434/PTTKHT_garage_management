<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ page import="java.time.LocalDate" %>

<%--
    LocalDate now = LocalDate.now();
    LocalDate maxDate = now.plusMonths(3);
    pageContext.setAttribute("minDate", now.toString());
    pageContext.setAttribute("maxDate", maxDate.toString());
--%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Đặt lịch hẹn</title>
    <style>
        /* 1. Thiết lập chung */
        body {
            font-family: Arial, sans-serif;
            background-color: #f0f2f5;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
            color: #333;
        }

        /* 2. Thẻ "card" chứa form */
        .card-container {
            background-color: #ffffff;
            padding: 2.5rem;
            border-radius: 8px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
            width: 400px; /* Rộng hơn một chút cho form */
        }

        /* 3. Tiêu đề */
        h1 {
            text-align: center;
            margin-top: 0;
            margin-bottom: 1.5rem;
        }

        /* 4. Nhóm (label + input) */
        .form-group {
            margin-bottom: 1.25rem;
        }

        .form-group label {
            display: block;
            margin-bottom: 0.5rem;
            font-weight: bold;
        }

        .form-group input {
            width: 100%;
            padding: 0.75rem;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box; /* Quan trọng */
        }
        
        /* 5. Nút bấm chính */
        .btn-primary {
            width: 100%;
            padding: 0.75rem;
            border: none;
            border-radius: 4px;
            background-color: #007bff;
            color: white;
            font-size: 1rem;
            font-weight: bold;
            cursor: pointer;
            transition: background-color 0.3s ease;
        }
        .btn-primary:hover {
            background-color: #0056b3;
        }

        /* 6. Link quay về */
        .back-link {
            display: block;
            text-align: center;
            margin-top: 1.5rem;
            color: #007bff;
            text-decoration: none;
        }
        .back-link:hover {
            text-decoration: underline;
        }
        
        /* 7. Thông báo lỗi (từ Servlet) */
        .message-error {
            text-align: center;
            color: red;
            background-color: #ffebee;
            border: 1px solid #ffcdd2;
            padding: 0.75rem;
            border-radius: 4px;
            margin-bottom: 1rem;
        }
    </style>
</head>
<body>

    <div class="card-container">
        <h1>Schedule Appointment</h1>
        
        <%-- Hiển thị thông báo lỗi (nếu có) --%>
        <c:if test="${requestScope.errorMessage != null}">
            <p class="message-error">${requestScope.errorMessage}</p>
        </c:if>

        <form action="appointment" method="post">
            <input type="hidden" name="action" value="showConfirm" />
            <input type="hidden" name="customerId" value="${sessionScope.user.id}" />

            <div class="form-group">
                <label for="appointmentDate">Select Date:</label>
                <input type="date" id="appointmentDate" name="appointmentDate" required
                       value="${requestScope.selectedDate}"
                />
            </div>

            <div class="form-group">
                <label for="appointmentTime">Select Time:</label>
                <input type="time" id="appointmentTime" name="appointmentTime" required
                       value="${requestScope.selectedTime}"
                />
            </div>
            
            <button type="submit" class="btn-primary">Next</button>

        </form>
        
        <a href="HomeView.jsp" class="back-link">Back to Home Page</a>
    </div>

</body>
</html>