package cliniquesuuka.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class RendezVous implements Serializable {
    private static final long serialVersionUID = 1L;
    private LocalDate date;
    private LocalTime heure;
    private String motif, statut;
    private Patient patient;
    private Medecin medecin;

    public RendezVous(LocalDate date, LocalTime heure, String motif, Patient patient, Medecin medecin) {
        this.date = date; this.heure = heure; this.motif = motif;
        this.statut = "planifie"; this.patient = patient; this.medecin = medecin;
    }

    public LocalDate getDate() { return date; }
    public LocalTime getHeure() { return heure; }
    public String getMotif() { return motif; }
    public String getStatut() { return statut; }
    public Patient getPatient() { return patient; }
    public Medecin getMedecin() { return medecin; }
    public void setDate(LocalDate d) { this.date = d; }
    public void setHeure(LocalTime h) { this.heure = h; }
    public void setMotif(String m) { this.motif = m; }
    public void setStatut(String s) { this.statut = s; }
    public void setPatient(Patient p) { this.patient = p; }
    public void setMedecin(Medecin m) { this.medecin = m; }
    public void planifier() { this.statut = "planifie"; }
    public void annuler() { this.statut = "annule"; }

    @Override
    public String toString() {
        return date + " " + heure + " | " + patient.getNom() + " avec Dr. " + medecin.getNom() + " [" + statut + "]";
    }
}
