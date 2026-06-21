package cliniquesuuka;

import cliniquesuuka.model.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Programme principal (version console) - Clinique Suuka
 * Illustre un scenario complet : CU-01 a CU-05
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== CLINIQUE SUUKA - Scenario complet ===\n");
        List<Patient> patients = new ArrayList<>();
        List<Consultation> historique = new ArrayList<>();

        // CU-01
        System.out.println("--- CU-01 : Creation des dossiers patients ---");
        Patient p1 = new Patient("Ouedraogo", "Aminata", LocalDate.of(1990, 3, 15), "70123456");
        Patient p2 = new Patient("Kabore", "Ibrahim", LocalDate.of(1985, 7, 22), "76543210");
        patients.add(p1); patients.add(p2);
        System.out.println("  Patient cree : " + p1);
        System.out.println("  Patient cree : " + p2);

        // CU-05
        System.out.println("\n--- CU-05 : Enregistrement du personnel ---");
        Medecin m1 = new Medecin("Traore", "Moussa", "Medecine generale", "65112233", "m.traore@cliniquesuuka.bf");
        m1.ajouterCreneau(new CreneauHoraire("Lundi", LocalTime.of(8, 0), LocalTime.of(12, 0)));
        System.out.println("  Medecin : " + m1);

        // CU-02
        System.out.println("\n--- CU-02 : Planification des RDV ---");
        RendezVous rdv1 = new RendezVous(LocalDate.of(2026, 6, 20), LocalTime.of(9, 0), "Consultation generale", p1, m1);
        System.out.println("  RDV planifie : " + rdv1);

        // CU-03 + CU-04
        System.out.println("\n--- CU-03 : Consultation (include CU-04) ---");
        System.out.println("  [CU-04] Historique : aucune consultation anterieure.");
        Consultation c1 = new Consultation(LocalDate.now(), "Maux de tete frequents", "Cephalees de tension", rdv1);
        c1.setPrescription(new Prescription("Paracetamol 500mg", "2 comprimes matin et soir", "5 jours"));
        c1.enregistrer();
        historique.add(c1);
        System.out.println("  Consultation enregistree. Statut RDV : " + rdv1.getStatut());
        System.out.println("  Prescription : " + c1.getPrescription());

        // CU-04
        System.out.println("\n--- CU-04 : Historique de " + p1.getNom() + " ---");
        for (Consultation c : historique)
            if (c.getRendezVous().getPatient() == p1) System.out.println("  " + c);

        System.out.println("\n=== FIN DU SCENARIO ===");
    }
}
