package cliniquesuuka.gui;

import cliniquesuuka.model.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PanneauConsultations extends JPanel {
    private final GestionnaireDonnees donnees;
    private final DefaultTableModel modele;

    public PanneauConsultations(GestionnaireDonnees donnees) {
        this.donnees = donnees;
        setLayout(new BorderLayout());
        setBackground(Theme.FOND);
        add(Theme.enTete("Enregistrement des consultations",
                "CU-03 : Saisir le compte-rendu d'un rendez-vous (include CU-04)"), BorderLayout.NORTH);

        String[] col = {"Date", "Heure", "Patient", "Médecin", "Motif", "Statut"};
        modele = new DefaultTableModel(col, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        JTable table = new JTable(modele);
        Theme.styliserTable(table);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new EmptyBorder(10, 25, 10, 25));
        scroll.getViewport().setBackground(Theme.BLANC);
        add(scroll, BorderLayout.CENTER);

        JPanel barre = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        barre.setBackground(Theme.FOND);
        barre.setBorder(new EmptyBorder(0, 18, 15, 18));
        JLabel info = new JLabel("Sélectionnez un RDV planifié puis :");
        info.setFont(Theme.NORMAL); info.setForeground(Theme.TEXTE_CLAIR);
        JButton btn = Theme.boutonPrimaire("Enregistrer la consultation");
        btn.addActionListener(e -> enregistrer());
        barre.add(info); barre.add(btn);
        add(barre, BorderLayout.SOUTH);
    }

    private void enregistrer() {
        List<RendezVous> planifies = getPlanifies();
        if (planifies.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Aucun rendez-vous planifié."); return;
        }

        // Selection du RDV
        String[] options = new String[planifies.size()];
        for (int i = 0; i < planifies.size(); i++) {
            RendezVous r = planifies.get(i);
            options[i] = r.getDate() + " " + r.getHeure() + " - " + r.getPatient().getNom()
                    + " " + r.getPatient().getPrenom() + " (Dr. " + r.getMedecin().getNom() + ")";
        }
        String choix = (String) JOptionPane.showInputDialog(this, "Choisissez le rendez-vous :",
                "Sélection du RDV", JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
        if (choix == null) return;

        int idx = 0;
        for (int i = 0; i < options.length; i++) { if (options[i].equals(choix)) { idx = i; break; } }
        RendezVous rdv = planifies.get(idx);

        // === INCLUDE CU-04 : historique automatique ===
        StringBuilder hist = new StringBuilder();
        int nb = 0;
        for (Consultation c : donnees.getConsultations()) {
            if (c.getRendezVous().getPatient() == rdv.getPatient()) {
                nb++;
                hist.append("- ").append(c.getDate()).append(" : ").append(c.getDiagnostic());
                if (c.getPrescription() != null) hist.append("\n  Prescription: ").append(c.getPrescription().getMedicaments());
                hist.append("\n");
            }
        }
        JTextArea zone = new JTextArea(nb == 0 ? "Aucune consultation antérieure." : hist.toString(), 5, 35);
        zone.setEditable(false); zone.setFont(Theme.NORMAL); zone.setBackground(Theme.LIGNE_PAIRE);
        JOptionPane.showMessageDialog(this, new JScrollPane(zone),
                "Historique de " + rdv.getPatient().getNom() + " " + rdv.getPatient().getPrenom() + " (include CU-04)",
                JOptionPane.INFORMATION_MESSAGE);

        // === Saisie consultation ===
        JTextArea obs = new JTextArea(3, 30); obs.setFont(Theme.NORMAL); obs.setLineWrap(true);
        JTextArea diag = new JTextArea(2, 30); diag.setFont(Theme.NORMAL); diag.setLineWrap(true);
        JTextField med = Theme.champTexte(), pos = Theme.champTexte(), dur = Theme.champTexte();

        JPanel f = new JPanel();
        f.setLayout(new BoxLayout(f, BoxLayout.Y_AXIS));
        f.add(Theme.labelFormulaire("Observations cliniques *")); f.add(new JScrollPane(obs));
        f.add(Box.createVerticalStrut(6));
        f.add(Theme.labelFormulaire("Diagnostic *")); f.add(new JScrollPane(diag));
        f.add(Box.createVerticalStrut(6));
        f.add(Theme.labelFormulaire("Prescription (facultative) - Médicaments")); f.add(med);
        f.add(Theme.labelFormulaire("Posologie")); f.add(pos);
        f.add(Theme.labelFormulaire("Durée")); f.add(dur);

        if (JOptionPane.showConfirmDialog(this, f, "Consultation - " + rdv.getPatient().getNom(),
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION) {
            if (obs.getText().trim().isEmpty() || diag.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Observations et diagnostic obligatoires.",
                        "Champs manquants", JOptionPane.ERROR_MESSAGE); return;
            }
            Consultation c = new Consultation(LocalDate.now(), obs.getText().trim(), diag.getText().trim(), rdv);
            if (!med.getText().trim().isEmpty())
                c.setPrescription(new Prescription(med.getText().trim(), pos.getText().trim(), dur.getText().trim()));
            c.enregistrer();
            donnees.ajouterConsultation(c);
            rafraichir();
            JOptionPane.showMessageDialog(this, "Consultation enregistrée. RDV marqué 'effectué'.",
                    "Succes", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private List<RendezVous> getPlanifies() {
        List<RendezVous> list = new ArrayList<>();
        for (RendezVous r : donnees.getRendezVous()) if ("planifie".equals(r.getStatut())) list.add(r);
        return list;
    }

    public void rafraichir() {
        modele.setRowCount(0);
        for (RendezVous r : getPlanifies())
            modele.addRow(new Object[]{r.getDate(), r.getHeure(), r.getPatient().getNom() + " " + r.getPatient().getPrenom(),
                    "Dr. " + r.getMedecin().getNom(), r.getMotif(), r.getStatut()});
    }
}
