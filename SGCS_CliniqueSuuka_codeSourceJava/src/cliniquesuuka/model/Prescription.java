package cliniquesuuka.model;

import java.io.Serializable;

public class Prescription implements Serializable {
    private static final long serialVersionUID = 1L;
    private String medicaments, posologie, duree;

    public Prescription(String medicaments, String posologie, String duree) {
        this.medicaments = medicaments; this.posologie = posologie; this.duree = duree;
    }

    public String getMedicaments() { return medicaments; }
    public String getPosologie() { return posologie; }
    public String getDuree() { return duree; }
    public void setMedicaments(String m) { this.medicaments = m; }
    public void setPosologie(String p) { this.posologie = p; }
    public void setDuree(String d) { this.duree = d; }

    @Override
    public String toString() { return medicaments + " | " + posologie + " | " + duree; }
}
