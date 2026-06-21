package cliniquesuuka.gui;

import cliniquesuuka.model.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestionnaire central des donnees avec sauvegarde automatique sur fichier.
 * Les donnees sont serialisees dans clinique_suuka.dat et rechargees au demarrage.
 */
public class GestionnaireDonnees implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String FICHIER = "clinique_suuka.dat";

    private final List<Patient> patients = new ArrayList<>();
    private final List<Medecin> medecins = new ArrayList<>();
    private final List<RendezVous> rendezVous = new ArrayList<>();
    private final List<Consultation> consultations = new ArrayList<>();

    public List<Patient> getPatients() { return patients; }
    public List<Medecin> getMedecins() { return medecins; }
    public List<RendezVous> getRendezVous() { return rendezVous; }
    public List<Consultation> getConsultations() { return consultations; }

    public void ajouterPatient(Patient p) { patients.add(p); sauvegarder(); }
    public void ajouterMedecin(Medecin m) { medecins.add(m); sauvegarder(); }
    public void ajouterRendezVous(RendezVous r) { rendezVous.add(r); sauvegarder(); }
    public void ajouterConsultation(Consultation c) { consultations.add(c); sauvegarder(); }

    /** Sauvegarde automatique dans un fichier binaire */
    public void sauvegarder() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FICHIER))) {
            oos.writeObject(this);
        } catch (IOException e) {
            System.err.println("Erreur de sauvegarde : " + e.getMessage());
        }
    }

    /** Charge les donnees depuis le fichier s'il existe */
    public static GestionnaireDonnees charger() {
        File fichier = new File(FICHIER);
        if (fichier.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichier))) {
                GestionnaireDonnees donnees = (GestionnaireDonnees) ois.readObject();
                // Ajuster le compteur de dossier patient
                int maxDossier = 0;
                for (Patient p : donnees.patients) {
                    if (p.getNumDossier() > maxDossier) maxDossier = p.getNumDossier();
                }
                Patient.ajusterCompteur(maxDossier);
                System.out.println("Données chargées depuis " + FICHIER
                        + " (" + donnees.patients.size() + " patients, "
                        + donnees.medecins.size() + " medecins)");
                return donnees;
            } catch (Exception e) {
                System.err.println("Erreur de chargement, démarrage à vide : " + e.getMessage());
            }
        }
        return new GestionnaireDonnees();
    }
}
