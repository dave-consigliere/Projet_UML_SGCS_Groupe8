package cliniquesuuka.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.InputStream;
import javax.imageio.ImageIO;

public class LoginDialog extends JDialog {
    private boolean authentifie = false;
    private String roleConnecte = "";
    private String nomConnecte = "";

    private static final String[][] UTILISATEURS = {
            {"admin",      "admin123",  "Administrateur",    "Administrateur Système"},
            {"secretaire", "sec123",    "Sécrétaire",        "Sécrétaire Médical(e)"},
            {"medecin",    "med123",    "Médecin",           "Personnel Médical"},
    };

    public LoginDialog(Frame parent) {
        super(parent, "Clinique Suuka - Connexion", true);
        setSize(420, 580);
        setLocationRelativeTo(parent);
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Theme.FOND);
        setLayout(new BorderLayout());

        // Icone de fenetre
        setIcone(this);

        // ===== Bandeau avec logo =====
        JPanel bandeau = new JPanel();
        bandeau.setLayout(new BoxLayout(bandeau, BoxLayout.Y_AXIS));
        bandeau.setBackground(Theme.PRIMAIRE_FONCE);
        bandeau.setBorder(new EmptyBorder(25, 40, 20, 40));

        // Logo image
        try {
            InputStream is = getClass().getResourceAsStream("/cliniquesuuka/gui/logo_grand.png");
            if (is != null) {
                Image img = ImageIO.read(is);
                JLabel logoLabel = new JLabel(new ImageIcon(img));
                logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                bandeau.add(logoLabel);
                bandeau.add(Box.createVerticalStrut(12));
            }
        } catch (Exception e) {
            // Logo non trouve, on continue sans
        }

        JLabel titre = new JLabel("CLINIQUE SUUKA");
        titre.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titre.setForeground(Color.WHITE);
        titre.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sousTitre = new JLabel("Système de Gestion");
        sousTitre.setFont(Theme.NORMAL);
        sousTitre.setForeground(new Color(178, 223, 219));
        sousTitre.setAlignmentX(Component.CENTER_ALIGNMENT);

        bandeau.add(titre);
        bandeau.add(Box.createVerticalStrut(4));
        bandeau.add(sousTitre);

        // ===== Formulaire =====
        JPanel formulaire = new JPanel();
        formulaire.setLayout(new BoxLayout(formulaire, BoxLayout.Y_AXIS));
        formulaire.setBackground(Theme.FOND);
        formulaire.setBorder(new EmptyBorder(28, 40, 15, 40));

        JLabel lblUser = Theme.labelFormulaire("Nom d'utilisateur");
        lblUser.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField champUser = Theme.champTexte();
        champUser.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        champUser.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblPass = Theme.labelFormulaire("Mot de passe");
        lblPass.setAlignmentX(Component.LEFT_ALIGNMENT);
        JPasswordField champPass = new JPasswordField();
        champPass.setFont(Theme.NORMAL);
        champPass.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 195, 192), 1, true),
                new EmptyBorder(8, 10, 8, 10)));
        champPass.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        champPass.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnLogin = Theme.boutonPrimaire("Se connecter");
        btnLogin.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnLogin.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));

        JLabel lblErreur = new JLabel(" ");
        lblErreur.setFont(Theme.NORMAL);
        lblErreur.setForeground(Theme.ERREUR);
        lblErreur.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnLogin.addActionListener(e -> {
            String user = champUser.getText().trim().toLowerCase();
            String pass = new String(champPass.getPassword());
            for (String[] u : UTILISATEURS) {
                if (u[0].equals(user) && u[1].equals(pass)) {
                    authentifie = true;
                    roleConnecte = u[2];
                    nomConnecte = u[3];
                    dispose();
                    return;
                }
            }
            lblErreur.setText("Identifiants incorrects.");
            champPass.setText("");
            champPass.requestFocus();
        });

        champPass.addActionListener(e -> btnLogin.doClick());
        champUser.addActionListener(e -> champPass.requestFocus());

        formulaire.add(lblUser); formulaire.add(Box.createVerticalStrut(6));
        formulaire.add(champUser); formulaire.add(Box.createVerticalStrut(16));
        formulaire.add(lblPass); formulaire.add(Box.createVerticalStrut(6));
        formulaire.add(champPass); formulaire.add(Box.createVerticalStrut(20));
        formulaire.add(btnLogin); formulaire.add(Box.createVerticalStrut(10));
        formulaire.add(lblErreur);

        // ===== Aide =====
        JPanel aide = new JPanel();
        aide.setBackground(Theme.FOND);
        aide.setBorder(new EmptyBorder(0, 40, 18, 40));
        JLabel lblAide = new JLabel("<html><center><span style='color:#78868c; font-size:10px;'>"
                + "Comptes : <b>admin</b>/admin123 | <b>secretaire</b>/sec123 | <b>medecin</b>/med123"
                + "</span></center></html>");
        aide.add(lblAide);

        add(bandeau, BorderLayout.NORTH);
        add(formulaire, BorderLayout.CENTER);
        add(aide, BorderLayout.SOUTH);
    }

    /** Charge l'icone de fenetre depuis les ressources */
    public static void setIcone(Window fenetre) {
        try {
            InputStream is = LoginDialog.class.getResourceAsStream("/cliniquesuuka/gui/logo_icone.png");
            if (is != null) {
                fenetre.setIconImage(ImageIO.read(is));
            }
        } catch (Exception e) { /* ignore */ }
    }

    public boolean estAuthentifie() { return authentifie; }
    public String getRoleConnecte() { return roleConnecte; }
    public String getNomConnecte() { return nomConnecte; }
}
