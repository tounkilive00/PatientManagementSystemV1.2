package dao;

import model.Patient;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class PatientDAO {


    public boolean addPatient(Patient p) {
        String sql = "INSERT INTO patient (patientid, fullname, age, gender, diagnosis, " +
                     "consultationfee, registrationdate) VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getPatientId());
            ps.setString(2, p.getFullName());
            ps.setInt   (3, p.getAge());
            ps.setString(4, p.getGender());
            ps.setString(5, p.getDiagnosis());
            ps.setDouble(6, p.getDiscountedFee()); // store the DISCOUNTED fee
            ps.setDate  (7, Date.valueOf(LocalDate.now()));
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("addPatient error: " + e.getMessage());
            return false;
        }
    }


    public List<Patient> getAllPatients() {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT * FROM patient ORDER BY patientid";
        try (Connection conn = DBConnection.getConnection();
             Statement  st   = conn.createStatement();
             ResultSet  rs   = st.executeQuery(sql)) {

            while (rs.next()) list.add(mapRow(rs));

        } catch (SQLException e) {
            System.err.println("getAllPatients error: " + e.getMessage());
        }
        return list;
    }

    public Patient getPatientById(String patientId) {
        String sql = "SELECT * FROM patient WHERE patientid = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, patientId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }

        } catch (SQLException e) {
            System.err.println("getPatientById error: " + e.getMessage());
        }
        return null;
    }


    public List<Patient> searchByName(String name) {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT * FROM patient WHERE LOWER(fullname) LIKE LOWER(?) ORDER BY patientid";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }

        } catch (SQLException e) {
            System.err.println("searchByName error: " + e.getMessage());
        }
        return list;
    }


    public boolean updatePatient(Patient p) {
        String sql = "UPDATE patient SET fullname=?, age=?, gender=?, diagnosis=?, " +
                     "consultationfee=? WHERE patientid=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getFullName());
            ps.setInt   (2, p.getAge());
            ps.setString(3, p.getGender());
            ps.setString(4, p.getDiagnosis());
            ps.setDouble(5, p.getDiscountedFee()); // store the DISCOUNTED fee
            ps.setString(6, p.getPatientId());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("updatePatient error: " + e.getMessage());
            return false;
        }
    }


    public boolean deletePatient(String patientId) {
        String sql = "DELETE FROM patient WHERE patientid = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, patientId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("deletePatient error: " + e.getMessage());
            return false;
        }
    }


    public boolean patientIdExists(String patientId) {
        String sql = "SELECT 1 FROM patient WHERE patientid = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, patientId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.err.println("patientIdExists error: " + e.getMessage());
            return false;
        }
    }
  private Patient mapRow(ResultSet rs) throws SQLException {
        Patient p = new Patient();
        p.setPatientId      (rs.getString("patientid"));
        p.setFullName       (rs.getString("fullname"));
        p.setAge            (rs.getInt   ("age"));
        p.setGender         (rs.getString("gender"));
        p.setDiagnosis      (rs.getString("diagnosis"));
        p.setConsultationFee(rs.getDouble("consultationfee"));
        Date d = rs.getDate("registrationdate");
        p.setRegistrationDate(d != null ? d.toLocalDate() : LocalDate.now());
        return p;
    }
}