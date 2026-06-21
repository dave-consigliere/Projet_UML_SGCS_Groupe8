package cliniquesuuka.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;

public final class Theme {
    public static final Color PRIMAIRE       = new Color(0, 121, 107);
    public static final Color PRIMAIRE_FONCE = new Color(0, 77, 64);
    public static final Color PRIMAIRE_HOVER = new Color(0, 150, 136);
    public static final Color ACCENT         = new Color(255, 171, 64);
    public static final Color FOND           = new Color(245, 247, 246);
    public static final Color BLANC          = Color.WHITE;
    public static final Color TEXTE          = new Color(38, 50, 56);
    public static final Color TEXTE_CLAIR    = new Color(120, 134, 140);
    public static final Color SUCCES         = new Color(46, 125, 50);
    public static final Color ERREUR         = new Color(198, 40, 40);
    public static final Color LIGNE_PAIRE    = new Color(232, 240, 238);

    public static final Font TITRE      = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font SOUS_TITRE = new Font("Segoe UI", Font.BOLD, 15);
    public static final Font NORMAL     = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font GRAS       = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font PETIT      = new Font("Segoe UI", Font.PLAIN, 11);

    private Theme() {}

    /** Bouton primaire - rendu personnalise qui fonctionne sur TOUS les OS */
    public static JButton boutonPrimaire(String texte) {
        JButton btn = new JButton(texte) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = getModel().isRollover() ? PRIMAIRE_HOVER : PRIMAIRE;
                if (getModel().isPressed()) bg = PRIMAIRE_FONCE;
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setForeground(BLANC);
        btn.setFont(GRAS);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setOpaque(false);
        btn.setBorder(new EmptyBorder(10, 22, 10, 22));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    /** Bouton secondaire (contour) */
    public static JButton boutonSecondaire(String texte) {
        JButton btn = new JButton(texte) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = getModel().isRollover() ? new Color(224, 242, 241) : BLANC;
                if (getModel().isPressed()) bg = new Color(178, 223, 219);
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(PRIMAIRE);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setForeground(PRIMAIRE);
        btn.setFont(GRAS);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setOpaque(false);
        btn.setBorder(new EmptyBorder(10, 22, 10, 22));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    /** Bouton danger (rouge) */
    public static JButton boutonDanger(String texte) {
        JButton btn = new JButton(texte) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = getModel().isRollover() ? new Color(229, 57, 53) : ERREUR;
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setForeground(BLANC);
        btn.setFont(GRAS);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setOpaque(false);
        btn.setBorder(new EmptyBorder(10, 22, 10, 22));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static void styliserTable(JTable table) {
        table.setFont(NORMAL);
        table.setRowHeight(32);
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(224, 224, 224));
        table.setSelectionBackground(new Color(178, 223, 219));
        table.setSelectionForeground(TEXTE);
        table.setFillsViewportHeight(true);
        table.setIntercellSpacing(new Dimension(0, 1));

        JTableHeader header = table.getTableHeader();
        header.setBackground(PRIMAIRE);
        header.setForeground(BLANC);
        header.setFont(GRAS);
        header.setPreferredSize(new Dimension(header.getWidth(), 38));
        header.setReorderingAllowed(false);
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean sel, boolean foc, int row, int col) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(t, value, sel, foc, row, col);
                l.setBackground(PRIMAIRE);
                l.setForeground(BLANC);
                l.setFont(GRAS);
                l.setBorder(new EmptyBorder(0, 10, 0, 10));
                l.setHorizontalAlignment(SwingConstants.LEFT);
                return l;
            }
        });

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean sel, boolean foc, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, value, sel, foc, row, col);
                if (!sel) c.setBackground(row % 2 == 0 ? BLANC : LIGNE_PAIRE);
                setBorder(new EmptyBorder(0, 10, 0, 10));
                return c;
            }
        });
    }

    public static JTextField champTexte() {
        JTextField champ = new JTextField();
        champ.setFont(NORMAL);
        champ.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 195, 192), 1, true),
                new EmptyBorder(8, 10, 8, 10)));
        return champ;
    }

    public static JLabel labelFormulaire(String texte) {
        JLabel label = new JLabel(texte);
        label.setFont(GRAS);
        label.setForeground(TEXTE);
        return label;
    }

    public static JPanel enTete(String titre, String description) {
        JPanel panel = new JPanel(new BorderLayout(0, 4));
        panel.setBackground(FOND);
        panel.setBorder(new EmptyBorder(20, 25, 10, 25));
        JLabel lblT = new JLabel(titre);
        lblT.setFont(TITRE);
        lblT.setForeground(PRIMAIRE_FONCE);
        JLabel lblD = new JLabel(description);
        lblD.setFont(NORMAL);
        lblD.setForeground(TEXTE_CLAIR);
        panel.add(lblT, BorderLayout.NORTH);
        panel.add(lblD, BorderLayout.SOUTH);
        return panel;
    }
}
