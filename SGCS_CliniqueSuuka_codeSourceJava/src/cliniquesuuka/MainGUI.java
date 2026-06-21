package cliniquesuuka;

import cliniquesuuka.gui.*;
import javax.swing.*;

public class MainGUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> lancerApplication());
    }

    public static void lancerApplication() {
        // === Ecran de connexion ===
        LoginDialog login = new LoginDialog(null);
        login.setVisible(true);

        if (!login.estAuthentifie()) {
            System.exit(0);
        }

        // === Chargement des donnees ===
        GestionnaireDonnees donnees = GestionnaireDonnees.charger();

        // === Fenetre principale ===
        FenetrePrincipale fenetre = new FenetrePrincipale(
                donnees, login.getRoleConnecte(), login.getNomConnecte());
        fenetre.setVisible(true);
    }
}
