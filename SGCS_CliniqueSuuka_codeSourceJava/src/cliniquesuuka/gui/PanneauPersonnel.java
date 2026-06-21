package cliniquesuuka.gui;

import cliniquesuuka.model.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class PanneauPersonnel extends JPanel {
    private final GestionnaireDonnees donnees;
    private final DefaultTableModel modele;
    private final JTable table;

    public PanneauPersonnel(GestionnaireDonnees donnees) {
        this.donnees = donnees;
        setLayout(new BorderLayout());
        setBackground(Theme.FOND);
        add(Theme.enTete("Gestion du personnel médical",
                "CU-05 : Ajouter, modifier et supprimer les médecins"), BorderLayout.NORTH);

        String[] col = {"Nom", "Prénom", "Spécialité", "Téléphone", "Email", "Disponibilités"};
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
        JButton btnAdd = Theme.boutonPrimaire("+ Ajouter un médecin");
        btnAdd.addActionListener(e -> ajouterMedecin());
        JButton btnDel = Theme.boutonDanger("Supprimer");
        btnDel.addActionListener(e -> supprimerMedecin());
        barre.add(btnAdd); barre.add(btnDel);
        add(barre, BorderLayout.SOUTH);
    }

    private void ajouterMedecin() {
        JTextField nom=Theme.champTexte(), prenom=Theme.champTexte(), spec=Theme.champTexte(),
                  tel=Theme.champTexte(), email=Theme.champTexte(),
                  jour=Theme.champTexte(), hd=Theme.champTexte(), hf=Theme.champTexte();
        JPanel f = new JPanel(new GridLayout(0, 1, 3, 3));
        f.setPreferredSize(new Dimension(340, 420));
        f.add(Theme.labelFormulaire("Nom *")); f.add(nom);
        f.add(Theme.labelFormulaire("Prénom *")); f.add(prenom);
        f.add(Theme.labelFormulaire("Specialité *")); f.add(spec);
        f.add(Theme.labelFormulaire("Téléphone *")); f.add(tel);
        f.add(Theme.labelFormulaire("Email")); f.add(email);
        f.add(Theme.labelFormulaire("Jour disponibilité (ex: Lundi)")); f.add(jour);
        f.add(Theme.labelFormulaire("Heure début (HH:MM)")); f.add(hd);
        f.add(Theme.labelFormulaire("Heure fin (HH:MM)")); f.add(hf);

        if (JOptionPane.showConfirmDialog(this, f, "Ajouter un médecin",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION) {
            if (nom.getText().trim().isEmpty() || prenom.getText().trim().isEmpty()
                    || spec.getText().trim().isEmpty() || tel.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nom, Prénom, Spécialité et Téléphone obligatoires.",
                        "Champs manquants", JOptionPane.ERROR_MESSAGE); return;
            }
            Medecin m = new Medecin(nom.getText().trim(), prenom.getText().trim(), spec.getText().trim(),
                    tel.getText().trim(), email.getText().trim());
            if (!jour.getText().trim().isEmpty() && !hd.getText().trim().isEmpty() && !hf.getText().trim().isEmpty()) {
                try {
                    m.ajouterCreneau(new CreneauHoraire(jour.getText().trim(),
                            LocalTime.parse(hd.getText().trim()), LocalTime.parse(hf.getText().trim())));
                } catch (DateTimeParseException ex) {
                    JOptionPane.showMessageDialog(this, "Format heure invalide. Médecin créé sans créneau.",
                            "Avertissement", JOptionPane.WARNING_MESSAGE);
                }
            }
            donnees.ajouterMedecin(m);
            rafraichir();
            JOptionPane.showMessageDialog(this, "Dr. " + m.getNom() + " enregistré.", "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void supprimerMedecin() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Sélectionnez un médecin."); return; }
        Medecin m = donnees.getMedecins().get(row);
        for (RendezVous r : donnees.getRendezVous()) {
            if (r.getMedecin() == m && "planifie".equals(r.getStatut()) && !r.getDate().isBefore(LocalDate.now())) {
                JOptionPane.showMessageDialog(this, "Suppression impossible : rendez-vous futurs planifiés.",
                        "Refusé", JOptionPane.ERROR_MESSAGE); return;
            }
        }
        if (JOptionPane.showConfirmDialog(this, "Supprimer Dr. " + m.getNom() + " ?",
                "Confirmation", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            donnees.getMedecins().remove(row);
            donnees.sauvegarder();
            rafraichir();
        }
    }

    public void rafraichir() {
        modele.setRowCount(0);
        for (Medecin m : donnees.getMedecins()) {
            StringBuilder d = new StringBuilder();
            for (CreneauHoraire c : m.getDisponibilites()) {
                if (d.length() > 0) d.append(" | ");
                d.append(c);
            }
            modele.addRow(new Object[]{m.getNom(), m.getPrenom(), m.getSpecialite(),
                    m.getTelephone(), m.getEmail(), d.length() > 0 ? d.toString() : "---"});
        }
    }
}
