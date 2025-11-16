package com.quang.quanlynguoidung.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Date;
import org.mindrot.jbcrypt.BCrypt;

import com.quang.quanlynguoidung.model.User;

public class UserDAO extends DAO{

    private static final String INSERT_USERS_SQL = "INSERT INTO tblUser" +
        "  (username, password, email, dateOfBirth, address, phoneNumber, role) VALUES " +
        " (?, ?, ?, ?, ?, ?, ?);";
        
    private static final String SELECT_USER_BY_USERNAME = "SELECT * FROM tblUser WHERE username = ?";

    public UserDAO() {}
    
    // Cập nhật logic để insert vào các cột mới
    public void insertUser(User user) throws SQLException {
        System.out.println(INSERT_USERS_SQL);
        try (Connection connection = getConnection(); 
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_USERS_SQL)) {
            
            String plainPassword = user.getPassword();
            String hashedPassword = BCrypt.hashpw(plainPassword, BCrypt.gensalt(12));

            preparedStatement.setString(1, user.getUsername());
            preparedStatement.setString(2, hashedPassword);
            preparedStatement.setString(3, user.getEmail());
            preparedStatement.setDate(4, user.getDateOfBirth());
            preparedStatement.setString(5, user.getAddress());
            preparedStatement.setString(6, user.getPhoneNumber());
            preparedStatement.setString(7, "user");
            
            System.out.println(preparedStatement);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            printSQLException(e);
        }
    }

    // Cập nhật logic để lấy dữ liệu từ các cột mới
    public User getUserByUsername(String username) {
        User user = null;
        
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_USER_BY_USERNAME)) {
            
            preparedStatement.setString(1, username);
            ResultSet rs = preparedStatement.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id");
                String password = rs.getString("password");
                String email = rs.getString("email");
                String role = rs.getString("role");
                
                // Lấy các trường mới
                Date dateOfBirth = rs.getDate("dateOfBirth");
                String address = rs.getString("address");
                String phoneNumber = rs.getString("phoneNumber");
                
                user = new User(id, username, password, dateOfBirth, address, email, phoneNumber, role);
            }
        } catch (SQLException e) {
            printSQLException(e);
        }
        return user;
    }
}