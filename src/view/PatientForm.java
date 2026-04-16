/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;
import model.MedicalAlert;
import dao.PatientDAO;
import dao.MedicalAlertDAO;
import model.Patient;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.util.List;

/**
 *
 * @author Regis Mugisha
 */
public class PatientForm extends javax.swing.JFrame {
    
   private final PatientDAO patientDAO = new PatientDAO();
   
     private static final String[] COLUMNS = {
        "Patient ID", "Full Name", "Age", "Gender",
        "Diagnosis", "Fee Paid (Rwf)", "Discount Applied", "Registered"
    };
 

    /**
     * Creates new form PatientForm
     */
    public PatientForm() {
        initComponents();
        setTitle("PMIS — Patient Management");
        setLocationRelativeTo(null);
        loadAllPatients();   // fill table on startup
    }
    
    
     private String validate(String id, String name, String ageStr,
                            String gender, String diagnosis, String feeStr,
                            boolean checkIdUnique) {
 
        // a. Patient ID format: PAT-#### (exactly PAT- followed by 4 digits)
        if (!id.matches("PAT-\\d{4}")) {
            return "Patient ID must follow the format PAT-#### (e.g. PAT-0001).";
        }
 
        // a. Unique ID check (only on CREATE, not UPDATE)
        if (checkIdUnique && patientDAO.patientIdExists(id)) {
            return "Patient ID \"" + id + "\" already exists. Choose a different ID.";
        }
 
        // b. Full Name: at least 5 characters
        if (name.length() < 5) {
            return "Full Name must be at least 5 characters long.";
        }
 
        // c. Age: integer between 0 and 120
        int age;
        try {
            age = Integer.parseInt(ageStr);
        } catch (NumberFormatException e) {
            return "Age must be a whole number (e.g. 25).";
        }
        if (age < 0 || age > 120) {
            return "Age must be between 0 and 120.";
        }
 
        // e. Gender must not be empty
        if (gender.isEmpty()) {
            return "Gender cannot be empty.";
        }
 
        // d. Diagnosis: at least 5 characters
        if (diagnosis.length() < 5) {
            return "Diagnosis must be at least 5 characters long.";
        }
 
        // e. Consultation Fee: numeric, between 5000 and 50000 Rwf
        double fee;
        try {
            fee = Double.parseDouble(feeStr);
        } catch (NumberFormatException e) {
            return "Consultation Fee must be a number (e.g. 15000).";
        }
        if (fee < 5000 || fee > 50000) {
            return "Consultation Fee must be between 5,000 Rwf and 50,000 Rwf.";
        }
 
        return null; // all good
    }
     
     private void loadAllPatients() {
        DefaultTableModel model = new DefaultTableModel(COLUMNS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        for (Patient p : patientDAO.getAllPatients()) {
            model.addRow(new Object[]{
                p.getPatientId(),
                p.getFullName(),
                p.getAge(),
                p.getGender(),
                p.getDiagnosis(),
                String.format("%.2f", p.getDiscountedFee()),
                p.getDiscountLabel(),
                p.getRegistrationDate()
            });
        }
        jTable2.setModel(model);
    }
 
    /** Clears all input fields. */
    private void clearFields() {
        patientidTxt.setText("");
        fullnameTxt.setText("");
        ageTxt.setText("");
        genderTxt.setText("");
        diagnosisTxt.setText("");
        consultationfeeTxt.setText("");
        registrationdateTxt.setText("Auto-set by system");
        searchbyidTxt.setText("");
    }
 
    /** Reads raw text from all form fields. */
    private String getInputId()          { return patientidTxt.getText().trim(); }
private String getInputName()        { return fullnameTxt.getText().trim(); }
private String getInputAgeStr()      { return ageTxt.getText().trim(); }
private String getInputGender()      { return genderTxt.getText().trim(); }
private String getInputDiagnosis()   { return diagnosisTxt.getText().trim(); }
private String getInputFeeStr()      { return consultationfeeTxt.getText().trim(); }
 
    /** Builds a Patient from form fields (no validation — call validate() first). */
    private Patient buildPatientFromFields() {
    Patient p = new Patient();
    p.setPatientId      (getInputId());
    p.setFullName       (getInputName());
    p.setAge            (Integer.parseInt(getInputAgeStr()));
    p.setGender         (getInputGender());
    p.setDiagnosis      (getInputDiagnosis());
    p.setConsultationFee(Double.parseDouble(getInputFeeStr()));
    return p;
}
 
    /** Fills form fields from a Patient object (used after search). */
    private void fillFieldsFromPatient(Patient p) {
        patientidTxt.setText       (p.getPatientId());
        fullnameTxt.setText        (p.getFullName());
        ageTxt.setText             (String.valueOf(p.getAge()));
        genderTxt.setText          (p.getGender());
        diagnosisTxt.setText       (p.getDiagnosis());
        // Show original fee (before discount) so user can see what they entered
        consultationfeeTxt.setText (String.valueOf(p.getConsultationFee()));
        registrationdateTxt.setText(p.getRegistrationDate() != null
                                    ? p.getRegistrationDate().toString() : "");
    }
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel9 = new javax.swing.JLabel();
        jTextField8 = new javax.swing.JTextField();
        jButton4 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        patientidTxt = new javax.swing.JTextField();
        fullnameTxt = new javax.swing.JTextField();
        ageTxt = new javax.swing.JTextField();
        genderTxt = new javax.swing.JTextField();
        diagnosisTxt = new javax.swing.JTextField();
        consultationfeeTxt = new javax.swing.JTextField();
        registrationdateTxt = new javax.swing.JTextField();
        registerBtn = new javax.swing.JButton();
        updateBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        medicalalertsBtn = new javax.swing.JButton();
        searchBtn = new javax.swing.JButton();
        searchbyidTxt = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel10 = new javax.swing.JLabel();

        jLabel9.setText("jLabel9");

        jTextField8.setText("jTextField8");

        jButton4.setText("jButton4");

        jButton7.setText("jButton7");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(102, 255, 102));
        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setText("PATIENT MANAGEMENT SYSTEM");

        jLabel2.setText("PatientID :");

        jLabel3.setText("fullName :");

        jLabel4.setText("age :");

        jLabel5.setText("gender :");

        jLabel6.setText("diagnosis :");

        jLabel7.setText("consultationFee :");

        jLabel8.setText("registrationDate :");

        registerBtn.setText("REGISTER");
        registerBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registerBtnActionPerformed(evt);
            }
        });

        updateBtn.setText("UPDATE");
        updateBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateBtnActionPerformed(evt);
            }
        });

        deleteBtn.setText("DELETE");
        deleteBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteBtnActionPerformed(evt);
            }
        });

        medicalalertsBtn.setText("MEDICAL ALERTS");
        medicalalertsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                medicalalertsBtnActionPerformed(evt);
            }
        });

        searchBtn.setText("SEARCH BY ID :");
        searchBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchBtnActionPerformed(evt);
            }
        });

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText("PATIENT SUMMARY");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(280, 280, 280)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(searchBtn)
                                .addGap(52, 52, 52)
                                .addComponent(searchbyidTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(registerBtn)
                                .addGap(32, 32, 32)
                                .addComponent(updateBtn)
                                .addGap(29, 29, 29)
                                .addComponent(deleteBtn)
                                .addGap(31, 31, 31)
                                .addComponent(medicalalertsBtn)))))
                .addContainerGap(459, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 123, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jLabel8)))
                .addGap(46, 46, 46)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(registrationdateTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(fullnameTxt, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
                        .addComponent(patientidTxt)
                        .addComponent(genderTxt)
                        .addComponent(diagnosisTxt)
                        .addComponent(consultationfeeTxt)
                        .addComponent(ageTxt)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2)
                .addGap(23, 23, 23))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel10)
                .addGap(287, 287, 287))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(patientidTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(25, 25, 25)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel3)
                            .addComponent(fullnameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel4)
                                    .addComponent(ageTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(39, 39, 39)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel5)
                                    .addComponent(genderTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(36, 36, 36)
                                .addComponent(jLabel6))
                            .addComponent(diagnosisTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(55, 55, 55)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(consultationfeeTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(48, 48, 48)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(registrationdateTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(58, 58, 58))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 431, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 53, Short.MAX_VALUE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(registerBtn)
                    .addComponent(updateBtn)
                    .addComponent(deleteBtn)
                    .addComponent(medicalalertsBtn))
                .addGap(37, 37, 37)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(searchBtn)
                    .addComponent(searchbyidTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void registerBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerBtnActionPerformed
        // TODO add your handling code here:
       String id = getInputId(), name = getInputName(), ageStr = getInputAgeStr();
String gender = getInputGender(), diagnosis = getInputDiagnosis(), feeStr = getInputFeeStr();
        // Check no field is empty first
        if (id.isEmpty() || name.isEmpty() || ageStr.isEmpty()
                || gender.isEmpty() || diagnosis.isEmpty() || feeStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "All fields are required. Please fill in every field.",
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
 
        // Run full validation (true = check unique ID)
        String error = validate(id, name, ageStr, gender, diagnosis, feeStr, true);
        if (error != null) {
            JOptionPane.showMessageDialog(this, error, "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
 
        // Build patient and show discount info to user before saving
        Patient p = buildPatientFromFields();
        String msg = "Discount applied: " + p.getDiscountLabel()
                   + "\nFee to be stored: " + String.format("%.2f Rwf", p.getDiscountedFee())
                   + "\n\nProceed with registration?";
        int confirm = JOptionPane.showConfirmDialog(this, msg, "Confirm Registration",
                                                    JOptionPane.YES_NO_OPTION,
                                                    JOptionPane.INFORMATION_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) return;
 
        if (patientDAO.addPatient(p)) {
            JOptionPane.showMessageDialog(this,
                "Patient \"" + p.getFullName() + "\" registered successfully!",
                "Success", JOptionPane.INFORMATION_MESSAGE);
            loadAllPatients();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this,
                "Registration failed. Please check your database connection.",
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_registerBtnActionPerformed

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        // TODO add your handling code here:
       String id = getInputId();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter or search the Patient ID you want to update.",
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
 
       String name = getInputName(), ageStr = getInputAgeStr();
String gender = getInputGender(), diagnosis = getInputDiagnosis(), feeStr = getInputFeeStr();
 
        if (name.isEmpty() || ageStr.isEmpty() || gender.isEmpty()
                || diagnosis.isEmpty() || feeStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "All fields are required for update.",
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
 
        // Run full validation (false = do NOT check ID uniqueness, it must already exist)
        String error = validate(id, name, ageStr, gender, diagnosis, feeStr, false);
        if (error != null) {
            JOptionPane.showMessageDialog(this, error, "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
 
        Patient p = buildPatientFromFields();
        if (patientDAO.updatePatient(p)) {
            JOptionPane.showMessageDialog(this,
                "Patient \"" + id + "\" updated successfully!",
                "Success", JOptionPane.INFORMATION_MESSAGE);
            loadAllPatients();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this,
                "Update failed. Patient ID \"" + id + "\" not found in database.",
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_updateBtnActionPerformed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        // TODO add your handling code here:
        String id = getInputId();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter or search the Patient ID you want to delete.",
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
 
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete patient \"" + id + "\"?\n"
            + "All their medical alerts will also be deleted (ON DELETE CASCADE).",
            "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
 
        if (confirm == JOptionPane.YES_OPTION) {
            if (patientDAO.deletePatient(id)) {
                JOptionPane.showMessageDialog(this,
                    "Patient \"" + id + "\" deleted successfully.",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                loadAllPatients();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Delete failed. Patient ID \"" + id + "\" not found.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        
    }//GEN-LAST:event_deleteBtnActionPerformed

    private void medicalalertsBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_medicalalertsBtnActionPerformed
        // TODO add your handling code here:
        // Open the Medical Alert form (Group J unique feature)
        new MedicalAlertForm().setVisible(true);
    }//GEN-LAST:event_medicalalertsBtnActionPerformed

    private void searchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchBtnActionPerformed
       String input = searchbyidTxt.getText().trim();
    
    if (input.isEmpty()) {
        loadAllPatients(); // empty search → show all
        return;
    }

    // Try exact ID match first
    Patient found = patientDAO.getPatientById(input);
    if (found != null) {
        fillFieldsFromPatient(found);
        DefaultTableModel model = new DefaultTableModel(COLUMNS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        model.addRow(new Object[]{
            found.getPatientId(), found.getFullName(), found.getAge(),
            found.getGender(), found.getDiagnosis(),
            String.format("%.2f", found.getDiscountedFee()),
            found.getDiscountLabel(), found.getRegistrationDate()
        });
        jTable2.setModel(model);
        JOptionPane.showMessageDialog(this,
            "Patient found! Fields filled. Click UPDATE to edit.",
            "Found", JOptionPane.INFORMATION_MESSAGE);
        checkAndShowAlertWarning(found.getPatientId()); // ← warning popup after found message
        return;
    }

    // Try name search (partial, case-insensitive)
    List<Patient> results = patientDAO.searchByName(input);
    if (results.isEmpty()) {
        JOptionPane.showMessageDialog(this,
            "No patient found with ID or name containing: \"" + input + "\"",
            "Not Found", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Show all name matches in the table
    DefaultTableModel model = new DefaultTableModel(COLUMNS, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    for (Patient p : results) {
        model.addRow(new Object[]{
            p.getPatientId(), p.getFullName(), p.getAge(),
            p.getGender(), p.getDiagnosis(),
            String.format("%.2f", p.getDiscountedFee()),
            p.getDiscountLabel(), p.getRegistrationDate()
        });
    }
    jTable2.setModel(model);
    JOptionPane.showMessageDialog(this,
        results.size() + " patient(s) found matching \"" + input + "\".",
        "Search Results", JOptionPane.INFORMATION_MESSAGE);
    
    // If only one name result found, also show alert warning for that patient
    if (results.size() == 1) {
        checkAndShowAlertWarning(results.get(0).getPatientId());
    }
    }//GEN-LAST:event_searchBtnActionPerformed

    private void checkAndShowAlertWarning(String patientId) {
    MedicalAlertDAO alertDAO = new MedicalAlertDAO();
    List<MedicalAlert> alerts = alertDAO.getAlertsByPatient(patientId);

    List<MedicalAlert> serious = new java.util.ArrayList<>();
    for (MedicalAlert a : alerts) {
        if (a.getSeverity().equals("HIGH") || a.getSeverity().equals("CRITICAL")) {
            serious.add(a);
        }
    }

    if (!serious.isEmpty()) {
        StringBuilder msg = new StringBuilder();
        msg.append("  MEDICAL ALERT WARNING\n");
        msg.append("This patient has ").append(serious.size()).append(" serious alert(s):\n\n");
        for (MedicalAlert a : serious) {
            msg.append("• [").append(a.getSeverity()).append("] ")
               .append(a.getAlertType()).append(": ")
               .append(a.getDescription()).append("\n");
        }
        msg.append("\nPlease handle with care.");

        JOptionPane.showMessageDialog(this, msg.toString(),
            " Patient Alert Warning", JOptionPane.WARNING_MESSAGE);
    }
}
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(PatientForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PatientForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PatientForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PatientForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PatientForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField ageTxt;
    private javax.swing.JTextField consultationfeeTxt;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JTextField diagnosisTxt;
    private javax.swing.JTextField fullnameTxt;
    private javax.swing.JTextField genderTxt;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton7;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField jTextField8;
    private javax.swing.JButton medicalalertsBtn;
    private javax.swing.JTextField patientidTxt;
    private javax.swing.JButton registerBtn;
    private javax.swing.JTextField registrationdateTxt;
    private javax.swing.JButton searchBtn;
    private javax.swing.JTextField searchbyidTxt;
    private javax.swing.JButton updateBtn;
    // End of variables declaration//GEN-END:variables
}
