package cliniquesuuka.gui;

import cliniquesuuka.model.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class FenetrePrincipale extends JFrame {
    private final GestionnaireDonnees donnees;
    private PanneauPatients panPatients;
    private boolean deconnexionEnCours = false;
    private PanneauPersonnel panPersonnel;
    private PanneauRendezVous panRDV;
    private PanneauConsultations panConsult;
    private PanneauHistorique panHist;

    public FenetrePrincipale(GestionnaireDonnees donnees, String role, String nom) {
        super("Clinique Suuka - Système de Gestion");
        this.donnees = donnees;
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                // Si fermee par le X (pas par deconnexion), quitter l'application
                if (!deconnexionEnCours) System.exit(0);
            }
        });
        setSize(1100, 720);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);

        // Icone de fenetre (remplace le logo Java)
        LoginDialog.setIcone(this);

        if (donnees.getPatients().isEmpty()) chargerDemo();

        // ===== Bandeau superieur =====
        JPanel bandeau = new JPanel(new BorderLayout());
        bandeau.setBackground(Theme.PRIMAIRE_FONCE);
        bandeau.setBorder(new EmptyBorder(14, 25, 14, 25));

        // Logo + titre a gauche
        JPanel gauche = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        gauche.setOpaque(false);
        try {
            java.io.InputStream is = getClass().getResourceAsStream("/cliniquesuuka/gui/logo_petit.png");
            if (is != null) {
                Image img = javax.imageio.ImageIO.read(is);
                gauche.add(new JLabel(new ImageIcon(img)));
            }
        } catch (Exception e) { /* ignore */ }

        JPanel titres = new JPanel(new GridLayout(2, 1));
        titres.setOpaque(false);
        JLabel t1 = new JLabel("CLINIQUE SUUKA");
        t1.setFont(new Font("Segoe UI", Font.BOLD, 22)); t1.setForeground(Color.WHITE);
        JLabel t2 = new JLabel("Système de Gestion - Ouagadougou");
        t2.setFont(Theme.NORMAL); t2.setForeground(new Color(178, 223, 219));
        titres.add(t1); titres.add(t2);
        gauche.add(titres);

        // Info utilisateur + bouton deconnexion a droite
        JPanel droite = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        droite.setOpaque(false);

        JPanel userInfo = new JPanel(new GridLayout(2, 1));
        userInfo.setOpaque(false);
        JLabel u1 = new JLabel(nom, SwingConstants.RIGHT);
        u1.setFont(Theme.GRAS); u1.setForeground(Color.WHITE);
        JLabel u2 = new JLabel(role, SwingConstants.RIGHT);
        u2.setFont(Theme.PETIT); u2.setForeground(Theme.ACCENT);
        userInfo.add(u1); userInfo.add(u2);

        JButton btnDeconnexion = new JButton("Déconnexion") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = getModel().isRollover() ? new Color(255, 255, 255, 60) : new Color(255, 255, 255, 30);
                if (getModel().isPressed()) bg = new Color(255, 255, 255, 90);
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(new Color(255, 255, 255, 180));
                g2.setStroke(new BasicStroke(1.2f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnDeconnexion.setForeground(Color.WHITE);
        btnDeconnexion.setFont(Theme.GRAS);
        btnDeconnexion.setFocusPainted(false);
        btnDeconnexion.setContentAreaFilled(false);
        btnDeconnexion.setBorderPainted(false);
        btnDeconnexion.setOpaque(false);
        btnDeconnexion.setBorder(new EmptyBorder(8, 18, 8, 18));
        btnDeconnexion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnDeconnexion.addActionListener(e -> {
            deconnexionEnCours = true;
            dispose();
            cliniquesuuka.MainGUI.lancerApplication();
        });

        droite.add(userInfo);
        droite.add(btnDeconnexion);

        bandeau.add(gauche, BorderLayout.WEST);
        bandeau.add(droite, BorderLayout.EAST);

        // ===== Onglets selon le role =====
        JTabbedPane onglets = new JTabbedPane(JTabbedPane.LEFT);
        onglets.setFont(Theme.GRAS);
        onglets.setBackground(Theme.FOND);

        panPatients = new PanneauPatients(donnees);
        panPersonnel = new PanneauPersonnel(donnees);
        panRDV = new PanneauRendezVous(donnees);
        panConsult = new PanneauConsultations(donnees);
        panHist = new PanneauHistorique(donnees);

        // Controle d'acces : chaque acteur UML n'accede qu'a ses CU
        switch (role) {
            case "Secretaire":
                // Secretaire medical : CU-01 (Patients) + CU-02 (Rendez-vous)
                onglets.addTab("  Patients        ", panPatients);
                onglets.addTab("  Rendez-vous     ", panRDV);
                break;
            case "Medecin":
                // Medecin : CU-03 (Consultations) + CU-04 (Historique)
                onglets.addTab("  Consultations   ", panConsult);
                onglets.addTab("  Historique      ", panHist);
                break;
            case "Administrateur":
            default:
                // Administrateur : acces a tous les modules
                onglets.addTab("  Patients        ", panPatients);
                onglets.addTab("  Rendez-vous     ", panRDV);
                onglets.addTab("  Consultations   ", panConsult);
                onglets.addTab("  Historique      ", panHist);
                onglets.addTab("  Personnel       ", panPersonnel);
                break;
        }

        onglets.addChangeListener(e -> rafraichirTout());

        // ===== Pied de page =====
        JLabel pied = new JLabel("ISGE - Devoir UML 2024-2025 | Données sauvegardées automatiquement | Profil : " + role,
                SwingConstants.CENTER);
        pied.setFont(Theme.PETIT); pied.setForeground(Theme.TEXTE_CLAIR);
        pied.setBorder(new EmptyBorder(8, 0, 8, 0));

        setLayout(new BorderLayout());
        add(bandeau, BorderLayout.NORTH);
        add(onglets, BorderLayout.CENTER);
        add(pied, BorderLayout.SOUTH);
        rafraichirTout();
    }

    private void rafraichirTout() {
        if (panPatients != null) panPatients.rafraichir();
        if (panRDV != null) panRDV.rafraichir();
        if (panConsult != null) panConsult.rafraichir();
        if (panHist != null) panHist.rafraichirPatients();
        if (panPersonnel != null) panPersonnel.rafraichir();
    }

    private void chargerDemo() {
        Patient p1 = new Patient("Ouedraogo", "Aminata", LocalDate.of(1990, 3, 15), "70123456");
        Patient p2 = new Patient("Kabore", "Ibrahim", LocalDate.of(1985, 7, 22), "76543210");
        donnees.getPatients().add(p1);
        donnees.getPatients().add(p2);

        Medecin m1 = new Medecin("Traore", "Moussa", "Médécine générale", "65112233", "m.traore@cliniquesuuka.bf");
        m1.ajouterCreneau(new CreneauHoraire("Lundi", LocalTime.of(8, 0), LocalTime.of(12, 0)));
        m1.ajouterCreneau(new CreneauHoraire("Mercredi", LocalTime.of(8, 0), LocalTime.of(12, 0)));
        Medecin m2 = new Medecin("Sanou", "Fatimata", "Pédiatrie", "65445566", "f.sanou@cliniquesuuka.bf");
        m2.ajouterCreneau(new CreneauHoraire("Mardi", LocalTime.of(14, 0), LocalTime.of(18, 0)));
        donnees.getMedecins().add(m1);
        donnees.getMedecins().add(m2);

        RendezVous rdv = new RendezVous(LocalDate.now().plusDays(2), LocalTime.of(9, 0),
                "Consultation générale", p1, m1);
        donnees.getRendezVous().add(rdv);
        donnees.sauvegarder();
    }
}
