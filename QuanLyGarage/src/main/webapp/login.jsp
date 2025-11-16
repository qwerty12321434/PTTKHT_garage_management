<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login Page</title>
    
    <style>
        /* 1. Thiết lập chung cho cả trang */
        body {
            font-family: Arial, sans-serif; /* Font chữ dễ đọc */
            background-color: #f0f2f5; /* Màu nền xám nhạt */
            display: flex; /* Dùng Flexbox để căn giữa */
            justify-content: center; /* Căn giữa theo chiều ngang */
            align-items: center; /* Căn giữa theo chiều dọc */
            height: 100vh; /* Cao bằng 100% chiều cao màn hình */
            margin: 0;
        }

        /* 2. Thiết kế "thẻ" đăng nhập */
        .login-container {
            background-color: #ffffff; /* Nền trắng */
            padding: 2rem; /* Tăng khoảng đệm bên trong */
            border-radius: 8px; /* Bo góc */
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1); /* Đổ bóng mờ */
            width: 350px; /* Giới hạn chiều rộng */
        }

        /* 3. Tiêu đề H1 */
        h1 {
            text-align: center;
            color: #333;
            margin-top: 0;
            margin-bottom: 1.5rem;
        }

        /* 4. Nhóm các trường (label + input) */
        .form-group {
            margin-bottom: 1.25rem; /* Khoảng cách giữa các trường */
        }

        .form-group label {
            display: block; /* Label nằm trên một hàng riêng */
            margin-bottom: 0.5rem;
            font-weight: bold;
            color: #555;
        }

        .form-group input {
            width: 100%; /* Input chiếm 100% chiều rộng của thẻ */
            padding: 0.75rem;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box; /* Giúp padding không làm vỡ layout */
        }

        /* 5. Nút Login */
        .btn-login {
            width: 100%;
            padding: 0.75rem;
            border: none;
            border-radius: 4px;
            background-color: #007bff; /* Màu xanh dương */
            color: white;
            font-size: 1rem;
            font-weight: bold;
            cursor: pointer;
            transition: background-color 0.3s ease; /* Hiệu ứng khi hover */
        }

        .btn-login:hover {
            background-color: #0056b3; /* Màu xanh đậm hơn khi hover */
        }

        /* 6. Link đăng ký */
        .register-link {
            text-align: center;
            margin-top: 1.5rem;
            font-size: 0.9rem;
            color: #666;
        }

        .register-link a {
            color: #007bff;
            text-decoration: none;
        }
        
        .register-link a:hover {
            text-decoration: underline;
        }
        
        /* 7. Các thông báo (lỗi hoặc thành công) */
        .message-success {
            text-align: center;
            color: green;
            font-weight: bold;
            margin-bottom: 1rem;
        }
        
        .message-error {
            text-align: center;
            color: red;
            font-weight: bold;
            margin-bottom: 1rem;
        }
        
    </style>
</head>
<body>
    <%-- 
      Bỏ div.container cũ. 
      Chúng ta dùng div.login-container mới.
      CSS trên body đã tự động căn giữa nó.
    --%>
    <div class="login-container">
        <h1>User Login</h1>

        <%-- Thông báo đăng ký thành công --%>
        <c:if test="${param.register == 'success'}">
            <p class="message-success">Đăng ký thành công! Vui lòng đăng nhập.</p>
        </c:if>
        
        <%-- Thông báo đăng nhập thất bại --%>
        <c:if test="${param.error == 'true'}">
            <p class="message-error">Tên đăng nhập hoặc mật khẩu không đúng.</p>
        </c:if>

        <form action="login" method="post">
            <%-- Bỏ <table>, dùng <div> cho từng nhóm --%>
            <div class="form-group">
                <label for="username">Username:</label>
                <input type="text" id="username" name="username" required />
            </div>
            
            <div class="form-group">
                <label for="password">Password:</label>
                <input type="password" id="password" name="password" required />
            </div>
            
            <%-- Dùng <button> thay cho <input type="submit"> --%>
            <button type="submit" class="btn-login">Login</button>
        </form>

        <%-- Link chuyển sang trang đăng ký --%>
        <p class="register-link">
            Chưa có tài khoản? <a href="register.jsp">Đăng ký tại đây</a>
        </p>
    </div>
</body>
</html>