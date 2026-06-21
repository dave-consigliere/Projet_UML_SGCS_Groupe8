package cliniquesuuka.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

public class Patient implements Serializable {
    private static final long serialVersionUID = 1L;
    private int numDossier;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String telephone;
    private static int compteurDossier = 1000;

    public Patient(String nom, String prenom, LocalDate dateNaissance, String telephone) {
        this.numDossier = ++compteurDossier;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.telephone = telephone;
    }

    public int getNumDossier() { return numDossier; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public LocalDate getDateNaissance() { return dateNaissance; }
    public String getTelephone() { return telephone; }
    public void setNumDossier(int n) { this.numDossier = n; }
    public void setNom(String n) { this.nom = n; }
    public void setPrenom(String p) { this.prenom = p; }
    public void setDateNaissance(LocalDate d) { this.dateNaissance = d; }
    public void setTelephone(String t) { this.telephone = t; }

    public static Patient rechercher(String nom, List<Patient> patients) {
        for (Patient p : patients) {
            if (p.getNom().equalsIgnoreCase(nom)) return p;
        }
        return null;
    }

    public static void ajusterCompteur(int max) {
        if (max > compteurDossier) compteurDossier = max;
    }

    @Override
    public String toString() {
        return "[" + numDossier + "] " + nom + " " + prenom;
    }
}
