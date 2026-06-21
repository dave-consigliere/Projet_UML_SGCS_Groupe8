package cliniquesuuka.model;

import java.io.Serializable;
import java.time.LocalTime;

public class CreneauHoraire implements Serializable {
    private static final long serialVersionUID = 1L;
    private String jour;
    private LocalTime heureDebut;
    private LocalTime heureFin;

    public CreneauHoraire(String jour, LocalTime heureDebut, LocalTime heureFin) {
        this.jour = jour;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
    }

    public String getJour() { return jour; }
    public LocalTime getHeureDebut() { return heureDebut; }
    public LocalTime getHeureFin() { return heureFin; }
    public void setJour(String j) { this.jour = j; }
    public void setHeureDebut(LocalTime h) { this.heureDebut = h; }
    public void setHeureFin(LocalTime h) { this.heureFin = h; }

    public boolean estDisponible(LocalTime heure) {
        return !heure.isBefore(heureDebut) && heure.isBefore(heureFin);
    }

    @Override
    public String toString() { return jour + " : " + heureDebut + " - " + heureFin; }
}
