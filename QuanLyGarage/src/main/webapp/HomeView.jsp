<%@ page language="java" contentType="text-html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Home Page</title>
    <style>
        /* (CSS giữ nguyên) */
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
        .home-container {
            background-color: #ffffff;
            padding: 2.5rem;
            border-radius: 8px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
            width: 450px;
            text-align: center;
        }
        h1 {
            margin-top: 0;
            color: #1a1a1a;
        }
        h2 {
            font-weight: 500;
            color: #0056b3;
            margin-bottom: 0.5rem;
        }
        p {
            font-size: 1.1rem;
            line-height: 1.6;
            color: #555;
            margin-top: 0.5rem;
        }
        .message-success {
            color: green;
            background-color: #e6ffed;
            border: 1px solid #b7ebc9;
            padding: 0.75rem;
            border-radius: 4px;
            margin-bottom: 1.5rem;
            font-weight: bold;
        }
        .action-link {
            display: block;
            padding: 0.85rem;
            margin: 1rem auto 0;
            border-radius: 5px;
            text-decoration: none;
            font-weight: bold;
            font-size: 1rem;
            transition: background-color 0.3s ease, transform 0.2s ease;
            width: 80%;
        }
        .action-link:hover {
            transform: translateY(-2px);
        }
        .link-primary {
            background-color: #007bff;
            color: white;
        }
        .link-primary:hover {
            background-color: #0056b3;
        }
        .link-secondary {
            background-color: #6c757d;
            color: white;
        }
        .link-secondary:hover {
            background-color: #5a6268;
        }
        .link-login {
            color: #007bff;
            font-weight: bold;
            text-decoration: none;
        }
        .link-login:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

    <div class="home-container">
        <h1>Garage Management System</h1>
        
        <%-- TRẠNG THÁI ĐÃ ĐĂNG NHẬP --%>
        <c:if test="${sessionScope.user != null}">
        
            <%-- Hiển thị thông báo đặt lịch thành công --%>
            <c:if test="${param.booking == 'success'}">
                <p class="message-success">Congratulations! Your appointment has been successfully booked.</p>
            </c:if>

            <h2>Welcome, ${sessionScope.user.username}!</h2>
            <p>Your role is: <strong>${sessionScope.user.role}</strong></p>
            
            <hr style="border: 0; border-top: 1px solid #eee; margin: 2rem 0;">
            
            <%-- Áp dụng class CSS cho các liên kết --%>
            <a href="ScheduleAppointmentView.jsp" class="action-link link-primary">Schedule Repair Appointment</a>
            <a href="SupplierStatisticsView.jsp" class="action-link link-primary">View Supplier Statistics</a>
            <a href="logout" class="action-link link-secondary">Logout</a>
        </c:if>
        
        <%-- TRẠNG THÁI CHƯA ĐĂNG NHẬP --%>
        <c:if test="${sessionScope.user == null}">
            <p>You are not logged in.</p>
            <p>Please <a href="login.jsp" class="link-login">login</a> to continue.</p>
        </c:if>
    </div>
    
</body>
</html>