package cliniquesuuka.gui;

import cliniquesuuka.model.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class PanneauRendezVous extends JPanel {
    private final GestionnaireDonnees donnees;
    private final DefaultTableModel modele;
    private final JTable table;

    public PanneauRendezVous(GestionnaireDonnees donnees) {
        this.donnees = donnees;
        setLayout(new BorderLayout());
        setBackground(Theme.FOND);
        add(Theme.enTete("Planification des rendez-vous",
                "CU-02 : Programmer et annuler les rendez-vous"), BorderLayout.NORTH);

        String[] col = {"Date", "Heure", "Patient", "Médecin", "Motif", "Statut"};
        modele = new DefaultTableModel(col, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        table = new JTable(modele);
        Theme.styliserTable(table);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new EmptyBorder(10, 25, 10, 25));
        scroll.getViewport().setBackground(Theme.BLANC);
        add(scroll, BorderLayout.CENTER);

        JPanel barre = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        barre.setBackground(Theme.FOND);
        barre.setBorder(new EmptyBorder(0, 18, 15, 18));
        JButton btnNew = Theme.boutonPrimaire("+ Nouveau rendez-vous");
        btnNew.addActionListener(e -> planifier());
        JButton btnAnn = Theme.boutonDanger("Annuler le RDV");
        btnAnn.addActionListener(e -> annuler());
        barre.add(btnNew); barre.add(btnAnn);
        add(barre, BorderLayout.SOUTH);
    }

    private void planifier() {
        if (donnees.getMedecins().isEmpty() || donnees.getPatients().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez d'abord créer des patients et des médecins.",
                    "Précondition", JOptionPane.WARNING_MESSAGE); return;
        }
        JComboBox<String> cbPat = new JComboBox<>(), cbMed = new JComboBox<>();
        cbPat.setFont(Theme.NORMAL); cbMed.setFont(Theme.NORMAL);
        for (Patient p : donnees.getPatients()) cbPat.addItem("[" + p.getNumDossier() + "] " + p.getNom() + " " + p.getPrenom());
        for (Medecin m : donnees.getMedecins()) cbMed.addItem("Dr. " + m.getNom() + " (" + m.getSpecialite() + ")");

        JTextField date = Theme.champTexte(), heure = Theme.champTexte(), motif = Theme.champTexte();
        JPanel f = new JPanel(new GridLayout(0, 1, 4, 4));
        f.setPreferredSize(new Dimension(340, 300));
        f.add(Theme.labelFormulaire("Patient *")); f.add(cbPat);
        f.add(Theme.labelFormulaire("Médecin *")); f.add(cbMed);
        f.add(Theme.labelFormulaire("Date (AAAA-MM-JJ) *")); f.add(date);
        f.add(Theme.labelFormulaire("Heure (HH:MM) *")); f.add(heure);
        f.add(Theme.labelFormulaire("Motif *")); f.add(motif);

        if (JOptionPane.showConfirmDialog(this, f, "Nouveau rendez-vous",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION) {
            if (date.getText().trim().isEmpty() || heure.getText().trim().isEmpty() || motif.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Tous les champs sont obligatoires.",
                        "Champs manquants", JOptionPane.ERROR_MESSAGE); return;
            }
            LocalDate d; LocalTime h;
            try { d = LocalDate.parse(date.getText().trim()); h = LocalTime.parse(heure.getText().trim()); }
            catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Format invalide. Date: AAAA-MM-JJ, Heure: HH:MM",
                        "Erreur", JOptionPane.ERROR_MESSAGE); return;
            }
            if (d.isBefore(LocalDate.now())) {
                JOptionPane.showMessageDialog(this, "La date doit être future.",
                        "Date invalide", JOptionPane.ERROR_MESSAGE); return;
            }
            Patient pat = donnees.getPatients().get(cbPat.getSelectedIndex());
            Medecin med = donnees.getMedecins().get(cbMed.getSelectedIndex());
            for (RendezVous r : donnees.getRendezVous()) {
                if (r.getMedecin() == med && r.getDate().equals(d) && r.getHeure().equals(h) && "planifie".equals(r.getStatut())) {
                    JOptionPane.showMessageDialog(this, "Créneau déja occupé.", "Indisponible", JOptionPane.ERROR_MESSAGE); return;
                }
            }
            RendezVous rdv = new RendezVous(d, h, motif.getText().trim(), pat, med);
            donnees.ajouterRendezVous(rdv);
            rafraichir();
            JOptionPane.showMessageDialog(this, "RDV planifié le " + d + " a " + h, "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void annuler() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Sélectionnez un RDV."); return; }
        RendezVous r = donnees.getRendezVous().get(row);
        if (!"planifie".equals(r.getStatut())) {
            JOptionPane.showMessageDialog(this, "Seuls les RDV planifiés peuvent être annulés."); return;
        }
        if (JOptionPane.showConfirmDialog(this, "Annuler le RDV du " + r.getDate() + " ?",
                "Confirmation", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            r.annuler(); donnees.sauvegarder(); rafraichir();
        }
    }

    public void rafraichir() {
        modele.setRowCount(0);
        for (RendezVous r : donnees.getRendezVous())
            modele.addRow(new Object[]{r.getDate(), r.getHeure(), r.getPatient().getNom() + " " + r.getPatient().getPrenom(),
                    "Dr. " + r.getMedecin().getNom(), r.getMotif(), r.getStatut()});
    }
}
