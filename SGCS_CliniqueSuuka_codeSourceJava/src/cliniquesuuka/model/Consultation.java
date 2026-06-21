package cliniquesuuka.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Consultation implements Serializable {
    private static final long serialVersionUID = 1L;
    private LocalDate date;
    private String observations, diagnostic;
    private RendezVous rendezVous;
    private Prescription prescription;

    public Consultation(LocalDate date, String observations, String diagnostic, RendezVous rendezVous) {
        this.date = date; this.observations = observations;
        this.diagnostic = diagnostic; this.rendezVous = rendezVous;
        this.prescription = null;
    }

    public LocalDate getDate() { return date; }
    public String getObservations() { return observations; }
    public String getDiagnostic() { return diagnostic; }
    public RendezVous getRendezVous() { return rendezVous; }
    public Prescription getPrescription() { return prescription; }
    public void setDate(LocalDate d) { this.date = d; }
    public void setObservations(String o) { this.observations = o; }
    public void setDiagnostic(String d) { this.diagnostic = d; }
    public void setRendezVous(RendezVous r) { this.rendezVous = r; }
    public void setPrescription(Prescription p) { this.prescription = p; }

    public void enregistrer() {
        if (observations != null && !observations.isEmpty()
                && diagnostic != null && !diagnostic.isEmpty()) {
            this.rendezVous.setStatut("effectue");
        }
    }
}
