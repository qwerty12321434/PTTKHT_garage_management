package com.quang.quanlynguoidung.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import com.quang.quanlynguoidung.model.StatisticsSupplier;
import com.quang.quanlynguoidung.model.Supplier;

public class StatisticsSupplierDAO extends DAO{

    private static final String SELECT_STATISTICS_SQL = 
        "SELECT " +
        "    s.id, s.supplierName, s.contactPerson, s.phoneNumber, s.email, s.address, " +
        "    COUNT(i.id) AS invoiceCount, " +
        "    SUM(i.totalAmount) AS totalSum " +
        "FROM " +
        "    tblSupplier s " +
        "JOIN " +
        "    tblImportInvoice i ON s.id = i.tblSupplierId " +
        "WHERE " +
        "    i.invoiceDate BETWEEN ? AND ? " +
        "GROUP BY " +
        "    s.id, s.supplierName, s.contactPerson, s.phoneNumber, s.email, s.address " +
        "ORDER BY " +
        "    totalSum DESC;"; // Sắp xếp theo tổng tiền giảm dần

    
    public List<StatisticsSupplier> getStatisticsByDate(Date dateStarted, Date dateFinished) {
        List<StatisticsSupplier> statsList = new ArrayList<>();

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_STATISTICS_SQL)) {
            
            preparedStatement.setDate(1, dateStarted);
            preparedStatement.setDate(2, dateFinished);

            System.out.println(preparedStatement);
            ResultSet rs = preparedStatement.executeQuery();

            // Lặp qua từng dòng kết quả (mỗi dòng là một nhà cung cấp)
            while (rs.next()) {
                Supplier supplier = new Supplier();
                supplier.setId(rs.getInt("id"));
                supplier.setSupplierName(rs.getString("supplierName"));
                supplier.setContactPerson(rs.getString("contactPerson"));
                supplier.setPhoneNumber(rs.getString("phoneNumber"));
                supplier.setEmail(rs.getString("email"));
                supplier.setAddress(rs.getString("address"));

                int invoiceCount = rs.getInt("invoiceCount");
                int totalSum = rs.getInt("totalSum");

                StatisticsSupplier stats = new StatisticsSupplier();
                stats.setSupplier(supplier);
                stats.setQuantity(invoiceCount);
                stats.setTotalAmount(totalSum);
                
                statsList.add(stats);
            }
        } catch (SQLException e) {
            printSQLException(e);
        }
        return statsList;
    }

}