package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.db.Dbconnection;
import com.model.InvoiceDetailsModel;

public class InvoiceDetailsDAO {

    // =============================
    // VC INSERT (ALREADY USED)
    public void insertInvoiceDetails(InvoiceDetailsModel m) {

        String sql =
            "INSERT INTO invoice_details (" +
            "image_id, vendor_name, invoice_number, invoice_date, po_number, invoice_total, " +
            "item_no, item_name, price, quantity, cgst, sgst, item_total, sub_total, " +
            "verified_by, verified_time" +
            ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,NOW())";

        try (Connection con = Dbconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, m.getImageId());
            ps.setString(2, m.getVendorName());
            ps.setString(3, m.getInvoiceNumber());
            ps.setString(4, m.getInvoiceDate());
            ps.setString(5, m.getPoNumber());
            ps.setDouble(6, m.getInvoiceTotal());

            ps.setString(7, m.getItemNo());
            ps.setString(8, m.getItemName());
            ps.setDouble(9, m.getPrice());
            ps.setInt(10, m.getQuantity());
            ps.setDouble(11, m.getCgst());
            ps.setDouble(12, m.getSgst());
            ps.setDouble(13, m.getItemTotal());
            ps.setDouble(14, m.getSubTotal());

            ps.setString(15, m.getVerifiedBy());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =============================
    // ✅ QC → GET ITEMS BY IMAGE ID
    public List<InvoiceDetailsModel> getItemsByImageId(int imageId) {

        List<InvoiceDetailsModel> list = new ArrayList<>();

        String sql =
            "SELECT item_no, item_name, quantity, price, cgst, sgst, item_total " +
            "FROM invoice_details WHERE image_id=?";

        try (Connection con = Dbconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, imageId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                InvoiceDetailsModel m = new InvoiceDetailsModel();
                m.setItemNo(rs.getString("item_no"));
                m.setItemName(rs.getString("item_name"));
                m.setQuantity(rs.getInt("quantity"));
                m.setPrice(rs.getDouble("price"));
                m.setCgst(rs.getDouble("cgst"));
                m.setSgst(rs.getDouble("sgst"));
                m.setItemTotal(rs.getDouble("item_total"));
                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // =============================
    // ✅ QC → UPDATE HEADER ONLY
    public void updateHeaderByQC(
            int imageId,
            String vendorName,
            String invoiceNumber,
            String invoiceDate,
            String poNumber,
            String invoiceTotal,
            String qcUser) {

        String sql =
            "UPDATE invoice_details SET " +
            "vendor_name=?, invoice_number=?, invoice_date=?, po_number=?, invoice_total=?, " +
            "qc_checked_by=?, qc_checked_time=NOW() " +
            "WHERE image_id=?";

        try (Connection con = Dbconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, vendorName);
            ps.setString(2, invoiceNumber);
            ps.setString(3, invoiceDate);
            ps.setString(4, poNumber);
            ps.setDouble(5, Double.parseDouble(invoiceTotal));
            ps.setString(6, qcUser);
            ps.setInt(7, imageId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
