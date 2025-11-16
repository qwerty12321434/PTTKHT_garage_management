<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Xác nhận lịch hẹn</title>
    <style>
        /* 1. Thiết lập chung (Giống file trước) */
        body {
            font-family: Arial, sans-serif;
            background-color: #f0f2f5;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh; /* Dùng min-height để nội dung dài vẫn ổn */
            padding: 2rem 0; /* Thêm padding trên/dưới */
            margin: 0;
            color: #333;
        }

        /* 2. Thẻ "card" chứa form */
        .card-container {
            background-color: #ffffff;
            padding: 2.5rem;
            border-radius: 8px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
            width: 450px;
        }

        /* 3. Tiêu đề */
        h1 {
            text-align: center;
            margin-top: 0;
            margin-bottom: 1.5rem;
        }

        /* 4. Khu vực hiển thị thông tin xác nhận */
        .confirmation-details {
            background-color: #f9f9f9;
            border: 1px solid #eee;
            border-radius: 5px;
            padding: 1.5rem;
            margin-bottom: 1.5rem;
        }

        .detail-row {
            display: flex; /* Dùng flexbox để căn chỉnh */
            justify-content: space-between; /* Đẩy label và value ra 2 bên */
            padding: 0.6rem 0;
            border-bottom: 1px solid #eee;
        }
        .detail-row:last-child {
            border-bottom: none;
        }
        
        .detail-row strong {
            color: #555;
        }
        .detail-row span {
            font-weight: bold;
            color: #0056b3; /* Màu nhấn */
        }

        /* 5. Nhóm (label + input/textarea) */
        .form-group {
            margin-bottom: 1.25rem;
        }

        .form-group label {
            display: block;
            margin-bottom: 0.5rem;
            font-weight: bold;
        }

        .form-group textarea {
            width: 100%;
            padding: 0.75rem;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
            min-height: 100px;
            font-family: Arial, sans-serif; /* Đảm bảo font nhất quán */
        }
        
        /* 6. Nút bấm chính (Giống file trước) */
        .btn-primary {
            width: 100%; padding: 0.75rem; border: none; border-radius: 4px;
            background-color: #007bff; color: white; font-size: 1rem;
            font-weight: bold; cursor: pointer; transition: background-color 0.3s ease;
        }
        .btn-primary:hover { background-color: #0056b3; }

        /* 7. Link quay lại (Giống file trước) */
        .back-link {
            display: block; text-align: center; margin-top: 1.5rem;
            color: #007bff; text-decoration: none;
        }
        .back-link:hover { text-decoration: underline; }
        
    </style>
</head>
<body>

    <div class="card-container">
        <h1>Confirm Information</h1>
        
        <form action="appointment" method="post">
            <input type="hidden" name="action" value="save" />
            <input type="hidden" name="customerId" value="${sessionScope.user.id}" />
            <input type="hidden" name="appointmentDate" value="${requestScope.selectedDate}" />
            <input type="hidden" name="appointmentTime" value="${requestScope.selectedTime}" />

            <div class="confirmation-details">
                <div class="detail-row">
                    <strong>Customer:</strong>
                    <span>${sessionScope.user.username}</span>
                </div>
                <div class="detail-row">
                    <strong>Email:</strong>
                    <span>${sessionScope.user.email}</span>
                </div>
                
                <div class="detail-row">
                    <strong>Date of Birth:</strong>
                    <span>${sessionScope.user.dateOfBirth}</span>
                </div>
                
                <div class="detail-row">
                    <strong>Phone Number:</strong>
                    <span>${sessionScope.user.phoneNumber}</span>
                </div>
                
                <hr style="border: 0; border-top: 1px dashed #ccc; margin: 10px 0;">
                
                <div class="detail-row">
                    <strong>Appointment Date:</strong>
                    <span>${requestScope.selectedDate}</span>
                </div>
                <div class="detail-row">
                    <strong>Appointment Time:</strong>
                    <span>${requestScope.selectedTime}</span>
                </div>
            </div>

            <div class="form-group">
                <label for="reason">Enter reason/vehicle issue:</label>
                <textarea id="reason" name="reason" rows="5" required></textarea>
            </div>
            
            <button type="submit" class="btn-primary">Confirm Booking</button>
            
        </form>
        
        <a href="ScheduleAppointmentView.jsp" class="back-link">Back</a>
    </div>

</body>
</html>