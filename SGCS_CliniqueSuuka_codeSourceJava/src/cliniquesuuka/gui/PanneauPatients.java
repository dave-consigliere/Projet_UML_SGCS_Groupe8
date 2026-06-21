package cliniquesuuka.gui;

import cliniquesuuka.model.Patient;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class PanneauPatients extends JPanel {
    private final GestionnaireDonnees donnees;
    private final DefaultTableModel modele;
    private final JTextField champRecherche;

    public PanneauPatients(GestionnaireDonnees donnees) {
        this.donnees = donnees;
        setLayout(new BorderLayout());
        setBackground(Theme.FOND);
        add(Theme.enTete("Gestion des dossiers patients",
                "CU-01 : Créer, rechercher et consulter les dossiers patients"), BorderLayout.NORTH);

        String[] col = {"N Dossier", "Nom", "Prénom", "Date naissance", "Téléphone"};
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
        JButton btnNew = Theme.boutonPrimaire("+ Nouveau patient");
        btnNew.addActionListener(e -> creerPatient());
        champRecherche = Theme.champTexte();
        champRecherche.setPreferredSize(new Dimension(200, 36));
        JButton btnRech = Theme.boutonSecondaire("Rechercher");
        btnRech.addActionListener(e -> rechercher());
        JButton btnTout = Theme.boutonSecondaire("Tout afficher");
        btnTout.addActionListener(e -> rafraichir());
        barre.add(btnNew); barre.add(Box.createHorizontalStrut(15));
        barre.add(champRecherche); barre.add(btnRech); barre.add(btnTout);
        add(barre, BorderLayout.SOUTH);
    }

    private void creerPatient() {
        JTextField nom = Theme.champTexte(), prenom = Theme.champTexte(),
                  date = Theme.champTexte(), tel = Theme.champTexte();
        date.setToolTipText("AAAA-MM-JJ");
        JPanel f = new JPanel(new GridLayout(0, 1, 4, 4));
        f.setPreferredSize(new Dimension(320, 260));
        f.add(Theme.labelFormulaire("Nom *")); f.add(nom);
        f.add(Theme.labelFormulaire("Prénom *")); f.add(prenom);
        f.add(Theme.labelFormulaire("Date de naissance (AAAA-MM-JJ) *")); f.add(date);
        f.add(Theme.labelFormulaire("Téléphone *")); f.add(tel);

        if (JOptionPane.showConfirmDialog(this, f, "Nouveau patient",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION) {
            if (nom.getText().trim().isEmpty() || prenom.getText().trim().isEmpty()
                    || date.getText().trim().isEmpty() || tel.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Tous les champs * sont obligatoires.",
                        "Champs manquants", JOptionPane.ERROR_MESSAGE); return;
            }
            LocalDate dn;
            try { dn = LocalDate.parse(date.getText().trim()); }
            catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Format de date invalide (AAAA-MM-JJ).",
                        "Erreur", JOptionPane.ERROR_MESSAGE); return;
            }
            for (Patient p : donnees.getPatients()) {
                if (p.getNom().equalsIgnoreCase(nom.getText().trim())
                        && p.getPrenom().equalsIgnoreCase(prenom.getText().trim())
                        && p.getDateNaissance().equals(dn)) {
                    if (JOptionPane.showConfirmDialog(this,
                            "Un patient identique existe (dossier n" + p.getNumDossier() + ").\nCréer quand même ?",
                            "Doublon detecté", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
                    break;
                }
            }
            Patient p = new Patient(nom.getText().trim(), prenom.getText().trim(), dn, tel.getText().trim());
            donnees.ajouterPatient(p);
            rafraichir();
            JOptionPane.showMessageDialog(this, "Dossier créé - N" + p.getNumDossier(),
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void rechercher() {
        String q = champRecherche.getText().trim().toLowerCase();
        if (q.isEmpty()) { rafraichir(); return; }
        modele.setRowCount(0);
        boolean ok = false;
        for (Patient p : donnees.getPatients()) {
            if (p.getNom().toLowerCase().contains(q) || p.getPrenom().toLowerCase().contains(q)
                    || String.valueOf(p.getNumDossier()).equals(q)) {
                ajouterLigne(p); ok = true;
            }
        }
        if (!ok) { JOptionPane.showMessageDialog(this, "Aucun patient trouvé."); rafraichir(); }
    }

    public void rafraichir() {
        modele.setRowCount(0);
        for (Patient p : donnees.getPatients()) ajouterLigne(p);
    }

    private void ajouterLigne(Patient p) {
        modele.addRow(new Object[]{p.getNumDossier(), p.getNom(), p.getPrenom(), p.getDateNaissance(), p.getTelephone()});
    }
}
