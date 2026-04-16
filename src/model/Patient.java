package model;

import java.time.LocalDate;

/**
 * Model class representing a Patient.
 * Group J — Patient Management Information System (PMIS)
 * @author Group J
 */
public class Patient {

    private String    patientId;
    private String    fullName;
    private int       age;
    private String    gender;
    private String    diagnosis;
    private double    consultationFee;
    private LocalDate registrationDate;

    // ─── Constructors ────────────────────────────────────────────

    public Patient() {}

    public Patient(String patientId, String fullName, int age, String gender,
                   String diagnosis, double consultationFee, LocalDate registrationDate) {
        this.patientId        = patientId;
        this.fullName         = fullName;
        this.age              = age;
        this.gender           = gender;
        this.diagnosis        = diagnosis;
        this.consultationFee  = consultationFee;
        this.registrationDate = registrationDate;
    }

    // ─── Business Logic: age-based discount ────────────────────
    /**
     * Returns the FINAL consultation fee after discount rules:
     *  - Under 12 years old  → 50% discount  (pays 50%)
     *  - Over  60 years old  → 30% discount  (pays 70%)
     *  - Otherwise           → no discount
     */
    public double getDiscountedFee() {
        if (age < 12) {
            return consultationFee * 0.50;
        } else if (age > 60) {
            return consultationFee * 0.70;
        } else {
            return consultationFee;
        }
    }

    /** Returns a human-readable description of the discount applied. */
    public String getDiscountLabel() {
        if (age < 12)       return "50% discount (Under 12)";
        else if (age > 60)  return "30% discount (Over 60)";
        else                return "No discount";
    }

    // ─── Getters & Setters ──────────────────────────────-

    public String    getPatientId()               { return patientId; }
    public void      setPatientId(String id)       { this.patientId = id; }

    public String    getFullName()                 { return fullName; }
    public void      setFullName(String fullName)  { this.fullName = fullName; }

    public int       getAge()                      { return age; }
    public void      setAge(int age)               { this.age = age; }

    public String    getGender()                   { return gender; }
    public void      setGender(String gender)      { this.gender = gender; }

    public String    getDiagnosis()                { return diagnosis; }
    public void      setDiagnosis(String d)        { this.diagnosis = d; }

    public double    getConsultationFee()          { return consultationFee; }
    public void      setConsultationFee(double f)  { this.consultationFee = f; }

    public LocalDate getRegistrationDate()              { return registrationDate; }
    public void      setRegistrationDate(LocalDate d)   { this.registrationDate = d; }

    @Override
    public String toString() {
        return patientId + " - " + fullName;
    }
}