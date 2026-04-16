package model;

import java.time.LocalDate;

/**
 * Model class representing a Medical Alert.
 * Group J unique feature: Manage Patient's Medical Alerts.
 * @author Group J
 */
public class MedicalAlert {

    private int       alertId;
    private String    patientId;
    private String    alertType;
    private String    description;
    private String    severity;    // Must be: LOW, MEDIUM, HIGH, CRITICAL
    private LocalDate alertDate;

    // ─── Constructors ─────────────────────────────────────────────

    public MedicalAlert() {}

    /** Constructor without alertId (used when inserting — DB auto-generates it). */
    public MedicalAlert(String patientId, String alertType,
                        String description, String severity, LocalDate alertDate) {
        this.patientId   = patientId;
        this.alertType   = alertType;
        this.description = description;
        this.severity    = severity;
        this.alertDate   = alertDate;
    }

    /** Full constructor (used when reading from DB). */
    public MedicalAlert(int alertId, String patientId, String alertType,
                        String description, String severity, LocalDate alertDate) {
        this.alertId     = alertId;
        this.patientId   = patientId;
        this.alertType   = alertType;
        this.description = description;
        this.severity    = severity;
        this.alertDate   = alertDate;
    }

    // ─── Getters & Setters ────────────────────────────────────────

    public int       getAlertId()                    { return alertId; }
    public void      setAlertId(int alertId)          { this.alertId = alertId; }

    public String    getPatientId()                   { return patientId; }
    public void      setPatientId(String id)          { this.patientId = id; }

    public String    getAlertType()                   { return alertType; }
    public void      setAlertType(String type)        { this.alertType = type; }

    public String    getDescription()                 { return description; }
    public void      setDescription(String desc)      { this.description = desc; }

    public String    getSeverity()                    { return severity; }
    public void      setSeverity(String severity)     { this.severity = severity; }

    public LocalDate getAlertDate()                   { return alertDate; }
    public void      setAlertDate(LocalDate d)        { this.alertDate = d; }

    @Override
    public String toString() {
        return "[" + severity + "] " + alertType + " — " + patientId;
    }
}