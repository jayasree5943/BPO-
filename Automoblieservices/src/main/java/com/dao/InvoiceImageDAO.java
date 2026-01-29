package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.db.Dbconnection;
import com.model.InvoiceImageModel;

public class InvoiceImageDAO {

    // =============================
    // SAVE IMAGE (UPLOAD)
    public boolean saveImage(InvoiceImageModel image) {

        String sql =
            "INSERT INTO invoice_images (image_path, status) VALUES (?, ?)";

        try (Connection con = Dbconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, image.getImagePath());
            ps.setString(2, image.getStatus());
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // =============================
    // QC → GET NEXT COMPLETED IMAGE (WITH VC DATA)
    public InvoiceImageModel getNextCompletedImageForQC(String qcUser) {

        InvoiceImageModel model = null;

        String sql =
            "SELECT ii.image_id, ii.image_path " +
            "FROM invoice_images ii " +
            "JOIN invoice_details id ON ii.image_id = id.image_id " +
            "WHERE ii.status='completed' " +
            "AND (ii.assigned_to_qc IS NULL OR ii.assigned_to_qc=?) " +
            "ORDER BY ii.image_id ASC LIMIT 1";

        try (Connection con = Dbconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, qcUser);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                model = new InvoiceImageModel();
                model.setImageId(rs.getInt("image_id"));
                model.setImagePath(rs.getString("image_path"));

                PreparedStatement ps2 = con.prepareStatement(
                    "UPDATE invoice_images SET assigned_to_qc=? WHERE image_id=?"
                );
                ps2.setString(1, qcUser);
                ps2.setInt(2, model.getImageId());
                ps2.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return model;
    }

    // =============================
    // QC → UPDATE IMAGE STATUS
    public void updateStatus(int imageId, String status, String qcUser) {

        String sql =
            "UPDATE invoice_images SET status=?, qc_checked_by=? WHERE image_id=?";

        try (Connection con = Dbconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, qcUser);
            ps.setInt(3, imageId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
