<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>User Registration</title>
    
    <%-- CSS giữ nguyên, không thay đổi --%>
    <style>
        .container {
            text-align: center;
        }
        .register-table {
            margin-left: auto;
            margin-right: auto;
            border: 1px solid black;
            border-collapse: collapse;
        }
        .register-table th, .register-table td {
            border: 1px solid black;
            padding: 5px;
            text-align: left;
        }
        .align-center {
            text-align: center;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>User Registration</h1>
        <form action="register" method="post">
            <%-- Cập nhật lại các trường trong bảng --%>
            <table class="register-table">
                <tr>
                    <th>Username:</th>
                    <td><input type="text" name="username" size="45" required /></td>
                </tr>
                 <tr>
                    <th>Password:</th>
                    <td><input type="password" name="password" size="45" required /></td>
                </tr>
                <tr>
                    <th>Email:</th>
                    <td><input type="email" name="email" size="45" required /></td>
                </tr>
                
                <%-- THÊM MỚI: Các trường cho tblUser --%>
                <tr>
                    <th>Date of Birth:</th>
                    <%-- Dùng type="date" để khớp với java.sql.Date trong Servlet --%>
                    <td><input type="date" name="dateOfBirth" /></td>
                </tr>
                <tr>
                    <th>Address:</th>
                    <td><input type="text" name="address" size="45" /></td>
                </tr>
                <tr>
                    <th>Phone Number:</th>
                    <td><input type="text" name="phoneNumber" size="45" /></td>
                </tr>

                <%-- XÓA: Đã bỏ trường Name và Country --%>
                
                <tr>
                    <td colspan="2" class="align-center">
                        <input type="submit" value="Register" />
                    </td>
                </tr>
            </table>
        </form>
        
        <p>Đã có tài khoản? <a href="login.jsp">Đăng nhập tại đây</a></p>
    </div>
</body>
</html>