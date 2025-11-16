package com.quang.quanlynguoidung.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.quang.quanlynguoidung.model.Supplier;

public class SupplierDAO extends DAO {
    
    private static final String SELECT_SUPPLIER_BY_ID = "SELECT * FROM tblSupplier WHERE id = ?";

    /**
     * Lấy thông tin nhà cung cấp bằng ID
     */
    public Supplier getSupplierById(int id) {
        Supplier supplier = null;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_SUPPLIER_BY_ID)) {
            
            preparedStatement.setInt(1, id);
            ResultSet rs = preparedStatement.executeQuery();

            if (rs.next()) {
                String supplierName = rs.getString("supplierName");
                String contactPerson = rs.getString("contactPerson");
                String phoneNumber = rs.getString("phoneNumber");
                String email = rs.getString("email");
                String address = rs.getString("address");
                
                supplier = new Supplier(id, supplierName, contactPerson, phoneNumber, email, address);
            }
        } catch (SQLException e) {
            printSQLException(e);
        }
        return supplier;
    }
}
