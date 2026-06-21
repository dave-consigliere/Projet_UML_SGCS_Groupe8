package cliniquesuuka.gui;

import cliniquesuuka.model.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PanneauHistorique extends JPanel {
    private final GestionnaireDonnees donnees;
    private final DefaultTableModel modele;
    private final JComboBox<String> combo;
    private final JTextArea detail;
    private final JTable table;

    public PanneauHistorique(GestionnaireDonnees donnees) {
        this.donnees = donnees;
        setLayout(new BorderLayout());
        setBackground(Theme.FOND);
        add(Theme.enTete("Historique medical",
                "CU-04 : Consulter les consultations passées d'un patient"), BorderLayout.NORTH);

        JPanel sel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        sel.setBackground(Theme.FOND);
        sel.setBorder(new EmptyBorder(0, 25, 0, 25));
        combo = new JComboBox<>(); combo.setFont(Theme.NORMAL);
        combo.setPreferredSize(new Dimension(280, 34));
        JButton btn = Theme.boutonPrimaire("Afficher l'historique");
        btn.addActionListener(e -> afficher());
        sel.add(Theme.labelFormulaire("Patient :")); sel.add(combo); sel.add(btn);

        String[] col = {"Date", "Diagnostic", "Médecin", "Prescription"};
        modele = new DefaultTableModel(col, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        table = new JTable(modele);
        Theme.styliserTable(table);
        table.getSelectionModel().addListSelectionListener(e -> { if (!e.getValueIsAdjusting()) voirDetail(); });
        JScrollPane scrollT = new JScrollPane(table);
        scrollT.setBorder(new EmptyBorder(10, 25, 5, 25));
        scrollT.getViewport().setBackground(Theme.BLANC);

        detail = new JTextArea(5, 40);
        detail.setEditable(false); detail.setFont(Theme.NORMAL);
        detail.setBackground(Theme.LIGNE_PAIRE);
        detail.setBorder(new EmptyBorder(10, 12, 10, 12));
        detail.setText("Sélectionnez une consultation pour voir le détail.");
        JScrollPane scrollD = new JScrollPane(detail);
        scrollD.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(0, 25, 15, 25),
                BorderFactory.createTitledBorder("Détail de la consultation")));

        JPanel centre = new JPanel(new BorderLayout());
        centre.setBackground(Theme.FOND);
        centre.add(sel, BorderLayout.NORTH);
        centre.add(scrollT, BorderLayout.CENTER);
        centre.add(scrollD, BorderLayout.SOUTH);
        add(centre, BorderLayout.CENTER);
    }

    private List<Consultation> getConsultationsPatient() {
        int idx = combo.getSelectedIndex();
        if (idx < 0 || donnees.getPatients().isEmpty()) return new ArrayList<>();
        Patient p = donnees.getPatients().get(idx);
        List<Consultation> list = new ArrayList<>();
        for (Consultation c : donnees.getConsultations())
            if (c.getRendezVous().getPatient() == p) list.add(c);
        list.sort((a, b) -> b.getDate().compareTo(a.getDate())); // RG2 : decroissant
        return list;
    }

    private void afficher() {
        modele.setRowCount(0);
        detail.setText("Selectionnez une consultation pour voir le detail.");
        List<Consultation> list = getConsultationsPatient();
        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Aucune consultation pour ce patient.",
                    "Historique vide", JOptionPane.INFORMATION_MESSAGE); return;
        }
        for (Consultation c : list)
            modele.addRow(new Object[]{c.getDate(), c.getDiagnostic(), "Dr. " + c.getRendezVous().getMedecin().getNom(),
                    c.getPrescription() != null ? c.getPrescription().getMedicaments() : "Aucune"});
    }

    private void voirDetail() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        List<Consultation> list = getConsultationsPatient();
        if (row >= list.size()) return;
        Consultation c = list.get(row);
        detail.setText("Date : " + c.getDate()
                + "\nMédecin : " + c.getRendezVous().getMedecin()
                + "\n\nObservations :\n" + c.getObservations()
                + "\n\nDiagnostic :\n" + c.getDiagnostic()
                + "\n\nPrescription : " + (c.getPrescription() != null ? c.getPrescription() : "Aucune"));
        detail.setCaretPosition(0);
    }

    public void rafraichirPatients() {
        combo.removeAllItems();
        for (Patient p : donnees.getPatients())
            combo.addItem("[" + p.getNumDossier() + "] " + p.getNom() + " " + p.getPrenom());
        modele.setRowCount(0);
    }
}
