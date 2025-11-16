package com.quang.quanlynguoidung.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import com.quang.quanlynguoidung.model.ImportInvoice;

public class ImportInvoiceDAO extends DAO {

    private static final String SELECT_INVOICES_BY_SUPPLIER_DATE = 
        "SELECT * FROM tblImportInvoice WHERE tblSupplierId = ? AND invoiceDate BETWEEN ? AND ? ORDER BY invoiceDate DESC";

    public List<ImportInvoice> getInvoicesBySupplierAndDate(int supplierId, Date dateStarted, Date dateFinished) {
        List<ImportInvoice> invoiceList = new ArrayList<>();
        
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_INVOICES_BY_SUPPLIER_DATE)) {
            
            preparedStatement.setInt(1, supplierId);
            preparedStatement.setDate(2, dateStarted);
            preparedStatement.setDate(3, dateFinished);

            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                Date invoiceDate = rs.getDate("invoiceDate");
                int totalAmount = rs.getInt("totalAmount");
                int tblStaffId = rs.getInt("tblStaffId");
                
                invoiceList.add(new ImportInvoice(id, invoiceDate, totalAmount, supplierId, tblStaffId));
            }
        } catch (SQLException e) {
            printSQLException(e);
        }
        return invoiceList;
    }
}
