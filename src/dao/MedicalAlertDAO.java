package dao;

import model.MedicalAlert;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO for MedicalAlert — Group J unique feature: Manage Patient's Medical Alerts.
 * Handles ALL database operations for medical_alert table.
 * @author Group J
 */
public class MedicalAlertDAO {

    // ─── ADD ALERT ────────────────────────────────────────────────
    /**
    */
    
    public boolean addAlert(MedicalAlert alert) {
        String sql = "INSERT INTO medical_alert (patientid, alerttype, description, severity, alertdate) " +
                     "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, alert.getPatientId());
            ps.setString(2, alert.getAlertType());
            ps.setString(3, alert.getDescription());
            ps.setString(4, alert.getSeverity().toUpperCase());
            ps.setDate  (5, Date.valueOf(LocalDate.now()));
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("addAlert error: " + e.getMessage());
            return false;
        }
    }

    // ─── GET ALERTS FOR A PATIENT ─────────────────────────────────
    /**
     * Returns all alerts for a specific patient, newest first.
     */
    public List<MedicalAlert> getAlertsByPatient(String patientId) {
        List<MedicalAlert> list = new ArrayList<>();
        String sql = "SELECT * FROM medical_alert WHERE patientid = ? ORDER BY alertdate DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, patientId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }

        } catch (SQLException e) {
            System.err.println("getAlertsByPatient error: " + e.getMessage());
        }
        return list;
    }

    // ─── GET ALL ALERTS ───────────────────────────────────────────
    /**
     * Returns all alerts from all patients, newest first.
     */
    public List<MedicalAlert> getAllAlerts() {
        List<MedicalAlert> list = new ArrayList<>();
        String sql = "SELECT * FROM medical_alert ORDER BY alertdate DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement  st   = conn.createStatement();
             ResultSet  rs   = st.executeQuery(sql)) {

            while (rs.next()) list.add(mapRow(rs));

        } catch (SQLException e) {
            System.err.println("getAllAlerts error: " + e.getMessage());
        }
        return list;
    }

    // ─── UPDATE ALERT ─────────────────────────────────────────────
    
     
    public boolean updateAlert(MedicalAlert alert) {
        String sql = "UPDATE medical_alert SET alerttype=?, description=?, severity=? WHERE alertid=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, alert.getAlertType());
            ps.setString(2, alert.getDescription());
            ps.setString(3, alert.getSeverity().toUpperCase());
            ps.setInt   (4, alert.getAlertId());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("updateAlert error: " + e.getMessage());
            return false;
        }
    }

    // ─── DELETE ALERT ─────────────────────────────────────────────
    /**
     * Deletes a single alert by its alertid.
     */
    public boolean deleteAlert(int alertId) {
        String sql = "DELETE FROM medical_alert WHERE alertid = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, alertId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("deleteAlert error: " + e.getMessage());
            return false;
        }
    }

    // ─── Helper: Map ResultSet row → MedicalAlert object ─────────
    private MedicalAlert mapRow(ResultSet rs) throws SQLException {
        return new MedicalAlert(
            rs.getInt   ("alertid"),
            rs.getString("patientid"),
            rs.getString("alerttype"),
            rs.getString("description"),
            rs.getString("severity"),
            rs.getDate  ("alertdate").toLocalDate()
        );
    }
}