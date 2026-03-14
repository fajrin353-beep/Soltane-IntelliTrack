import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;
    private DefaultTableModel modelChevaux, modelEntrainement, modelMedical;

    // Palette Dark Prestige (Celle qui t'a plu)
    private final Color SIDEBAR_COLOR = new Color(25, 15, 10);
    private final Color GOLD_ACCENT = new Color(212, 163, 115);
    private final Color DARK_GLASS = new Color(0, 0, 0, 200);
    private final Color ALERTE_RED = new Color(220, 50, 50);

    public MainFrame() {
        setTitle("Soltane IntelliTrack Pro - Version Stable");
        setSize(1350, 850);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- SIDEBAR ---
        JPanel sidebar = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 15));
        sidebar.setBackground(SIDEBAR_COLOR);
        sidebar.setPreferredSize(new Dimension(270, 0));

        JLabel logo = new JLabel("SOLTANE");
        logo.setFont(new Font("Serif", Font.BOLD, 42));
        logo.setForeground(GOLD_ACCENT);
        logo.setBorder(BorderFactory.createEmptyBorder(20, 0, 40, 0));
        sidebar.add(logo);

        String[][] nav = {{"Dashboard", "dash"}, {"Gestion", "gest"}, {"Entraînement", "entr"}, {"Médical", "med"}};
        for(String[] n : nav) sidebar.add(createNavBtn(n[0], n[1]));
        add(sidebar, BorderLayout.WEST);

        // --- CONTENT AREA ---
        cardLayout = new CardLayout();
        contentPanel = new BackgroundPanel("horse.png");
        contentPanel.setLayout(cardLayout);

        // Modèles de données
        modelChevaux = new DefaultTableModel(new String[]{"ID", "Nom", "Âge", "Race", "Statut"}, 0);
        modelEntrainement = new DefaultTableModel(new String[]{"Cheval", "Discipline", "Durée", "Intensité", "Date"}, 0);
        modelMedical = new DefaultTableModel(new String[]{"Cheval", "Acte", "Diagnostic", "Vétérinaire", "Rappel"}, 0);

        // Ajout des pages
        contentPanel.add(createDashboard(), "dash");
        contentPanel.add(createFunctionalPage("GESTION DES CHEVAUX", modelChevaux), "gest");
        contentPanel.add(createFunctionalPage("SUIVI ENTRAÎNEMENT", modelEntrainement), "entr");
        contentPanel.add(createFunctionalPage("DOSSIER MÉDICAL", modelMedical), "med");

        add(contentPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    // --- DASHBOARD (BIENVENUE + ALERTES) ---
    private JPanel createDashboard() {
        JPanel p = new JPanel(new BorderLayout(30, 30));
        p.setOpaque(false);
        p.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel welcome = new JLabel("BIENVENUE, ADMIN SOLTANE");
        welcome.setFont(new Font("Serif", Font.BOLD, 48));
        welcome.setForeground(Color.WHITE);
        p.add(welcome, BorderLayout.NORTH);

        JPanel statsGrid = new JPanel(new GridLayout(1, 3, 25, 0));
        statsGrid.setOpaque(false);
        statsGrid.add(createStatCard("EFFECTIF", "24", Color.WHITE));
        statsGrid.add(createStatCard("SANTÉ", "98%", new Color(100, 255, 100)));
        statsGrid.add(createStatCard("URGENCES", "03", ALERTE_RED));
        p.add(statsGrid, BorderLayout.CENTER);

        JPanel alerts = new JPanel(new BorderLayout());
        alerts.setBackground(DARK_GLASS);
        alerts.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(ALERTE_RED), " ⚠️ ALERTES ", 0, 0, null, ALERTE_RED));
        JLabel lblAlerts = new JLabel("<html><body style='color:white; padding:15px; font-size:14px;'>" +
                "🚩 Rappel vaccin : <b>Zahra</b> (Demain)<br>" +
                "🚩 Séance manquante : <b>Barack</b><br>" +
                "🚩 Stock Foin : <b>Bas (15%)</b></body></html>");
        alerts.add(lblAlerts);
        alerts.setPreferredSize(new Dimension(0, 180));
        p.add(alerts, BorderLayout.SOUTH);

        return p;
    }

    // --- PAGES AVEC BOUTONS OPÉRATIONNELS ---
    private JPanel createFunctionalPage(String title, DefaultTableModel model) {
        JPanel p = new JPanel(new BorderLayout(20, 20));
        p.setOpaque(false);
        p.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Barre de Recherche
        JTextField search = new JTextField();
        search.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(GOLD_ACCENT), "🔍 Recherche rapide..."));
        p.add(search, BorderLayout.NORTH);

        // Table
        JTable table = new JTable(model);
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        search.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + search.getText()));
            }
        });

        table.setRowHeight(35);
        table.setBackground(new Color(30, 30, 30));
        table.setForeground(Color.WHITE);
        table.setSelectionBackground(GOLD_ACCENT);
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(DARK_GLASS);
        p.add(scroll, BorderLayout.CENTER);

        // Boutons CRUD
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        actions.setOpaque(false);

        JButton btnAdd = createActionBtn("AJOUTER", new Color(40, 100, 40));
        JButton btnEdit = createActionBtn("MODIFIER", new Color(150, 100, 30));
        JButton btnDel = createActionBtn("SUPPRIMER", ALERTE_RED);

        // Logique des boutons
        btnAdd.addActionListener(e -> showForm(title, model, null, -1));

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if(row != -1) showForm(title, model, table, table.convertRowIndexToModel(row));
            else JOptionPane.showMessageDialog(this, "Sélectionnez une ligne !");
        });

        btnDel.addActionListener(e -> {
            int row = table.getSelectedRow();
            if(row != -1) {
                if(JOptionPane.showConfirmDialog(this, "Supprimer ?", "Confirm", 0) == 0)
                    model.removeRow(table.convertRowIndexToModel(row));
            }
        });

        actions.add(btnAdd); actions.add(btnEdit); actions.add(btnDel);
        p.add(actions, BorderLayout.SOUTH);

        return p;
    }

    // --- FORMULAIRE DE SAISIE ---
    private void showForm(String title, DefaultTableModel model, JTable table, int row) {
        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
        JTextField[] fields = new JTextField[model.getColumnCount()];
        for (int i = 0; i < model.getColumnCount(); i++) {
            form.add(new JLabel(model.getColumnName(i) + " :"));
            fields[i] = new JTextField(15);
            if (row != -1) fields[i].setText(model.getValueAt(row, i).toString());
            form.add(fields[i]);
        }
        if (JOptionPane.showConfirmDialog(this, form, title, 2) == 0) {
            Object[] data = new Object[model.getColumnCount()];
            for (int i = 0; i < fields.length; i++) data[i] = fields[i].getText();
            if (row == -1) model.addRow(data);
            else for (int i = 0; i < data.length; i++) model.setValueAt(data[i], row, i);
        }
    }

    // --- STYLES REUTILISABLES ---
    private JPanel createStatCard(String t, String v, Color c) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(DARK_GLASS); card.setBorder(BorderFactory.createLineBorder(GOLD_ACCENT));
        JLabel lblV = new JLabel(v, 0); lblV.setFont(new Font("Serif", Font.BOLD, 55)); lblV.setForeground(c);
        card.add(new JLabel("<html><font color='#D4A373'>"+t+"</font></html>", 0), BorderLayout.NORTH);
        card.add(lblV, BorderLayout.CENTER);
        return card;
    }

    private JButton createNavBtn(String text, String id) {
        JButton b = new JButton(text); b.setPreferredSize(new Dimension(230, 48));
        b.setBackground(new Color(50, 35, 25)); b.setForeground(Color.WHITE);
        b.setBorder(BorderFactory.createLineBorder(GOLD_ACCENT));
        b.addActionListener(e -> cardLayout.show(contentPanel, id));
        return b;
    }

    private JButton createActionBtn(String text, Color bg) {
        JButton b = new JButton(text); b.setPreferredSize(new Dimension(150, 40));
        b.setBackground(bg); b.setForeground(Color.WHITE); b.setFocusPainted(false);
        return b;
    }

    class BackgroundPanel extends JPanel {
        private Image img;
        public BackgroundPanel(String path) { img = new ImageIcon(path).getImage(); }
        protected void paintComponent(Graphics g) { super.paintComponent(g); g.drawImage(img, 0, 0, getWidth(), getHeight(), this); }
    }

    public static void main(String[] args) { new MainFrame(); }
}