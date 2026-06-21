package cliniquesuuka.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Medecin implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nom, prenom, specialite, telephone, email;
    private List<CreneauHoraire> disponibilites;

    public Medecin(String nom, String prenom, String specialite, String telephone, String email) {
        this.nom = nom; this.prenom = prenom; this.specialite = specialite;
        this.telephone = telephone; this.email = email;
        this.disponibilites = new ArrayList<>();
    }

    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getSpecialite() { return specialite; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public List<CreneauHoraire> getDisponibilites() { return disponibilites; }
    public void setNom(String n) { this.nom = n; }
    public void setPrenom(String p) { this.prenom = p; }
    public void setSpecialite(String s) { this.specialite = s; }
    public void setTelephone(String t) { this.telephone = t; }
    public void setEmail(String e) { this.email = e; }
    public void setDisponibilites(List<CreneauHoraire> d) { this.disponibilites = d; }
    public void ajouterCreneau(CreneauHoraire c) { this.disponibilites.add(c); }

    @Override
    public String toString() { return "Dr. " + nom + " " + prenom + " (" + specialite + ")"; }
}
