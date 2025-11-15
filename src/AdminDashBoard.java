import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class AdminDashBoard extends JFrame {
    private JPanel mainPanel;
    private JPanel contentPanel;

    public AdminDashBoard() {
        setTitle("Uzima Borehole Report");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // === MENU BAR ===
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(0x001F4D)); // Dark Blue
        setJMenuBar(menuBar);

        JMenu menu = new JMenu("Menu");
        menu.setForeground(Color.WHITE);
        menuBar.add(menu);

        JMenuItem menuItemSignOut = new JMenuItem("Logout");
        menu.add(menuItemSignOut);

        menuItemSignOut.addActionListener(e -> {
            new Login().setVisible(true);
            dispose();
        });

        // === MAIN PANEL ===
        mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(0x001A3C)); // Darker Blue
        add(mainPanel);

        // === SIDEBAR ===
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(0x003366)); // Dark Blue
        sidebar.setPreferredSize(new Dimension(180, getHeight()));
        mainPanel.add(sidebar, BorderLayout.WEST);

        // === CONTENT PANEL ===
        contentPanel = new JPanel(new CardLayout());
        contentPanel.setBackground(new Color(0xF0F0F0)); // Light Gray
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // Add content cards
        contentPanel.add(createClientsPanel(), "Clients");
        contentPanel.add(createPlumbingPanel(), "Plumbing");
        contentPanel.add(createTaxPanel(), "Tax");
        contentPanel.add(createFeesPanel(), "Fees");
        contentPanel.add(createRevenuePanel(), "Revenue");

        // Add sidebar labels
        addSidebarLabel(sidebar, "Clients");
        addSidebarLabel(sidebar, "Plumbing");
        addSidebarLabel(sidebar, "Tax");
        addSidebarLabel(sidebar, "Fees");
        addSidebarLabel(sidebar, "Revenue");

        setVisible(true);
    }

    // Helper: Sidebar clickable label
    private void addSidebarLabel(JPanel sidebar, String name) {
        JLabel label = new JLabel(name, SwingConstants.CENTER);
        label.setOpaque(true);
        label.setBackground(new Color(0x003366)); // Dark Blue
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        label.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                label.setBackground(new Color(0x004080)); // Hover color
            }

            @Override
            public void mouseExited(MouseEvent e) {
                label.setBackground(new Color(0x003366));
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                CardLayout cl = (CardLayout) contentPanel.getLayout();
                cl.show(contentPanel, name);
            }
        });

        sidebar.add(label);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
    }

    // === PANELS ===

    private JPanel createClientsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0xF0F0F0));
        JTable table = new JTable();
        DefaultTableModel model = new DefaultTableModel(new String[]{"Client FullName", "Amount Paid"}, 0);
        table.setModel(model);
        table.getTableHeader().setBackground(new Color(0x001F4D));
        table.getTableHeader().setForeground(Color.WHITE);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        for (Object[] row : UzimaDatabase.getAllClients()) {
            model.addRow(row);
        }
        return panel;
    }

    private JPanel createPlumbingPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0xF0F0F0));
        JTable table = new JTable();
        DefaultTableModel model = new DefaultTableModel(new String[]{"Client FullName", "Plumbing Charges"}, 0);
        table.setModel(model);
        table.getTableHeader().setBackground(new Color(0x001F4D));
        table.getTableHeader().setForeground(Color.WHITE);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        for (Object[] row : UzimaDatabase.getAllPlumbing()) {
            model.addRow(row);
        }

        JLabel totalLabel = new JLabel("Total Plumbing Charges: " + UzimaDatabase.getTotalPlumbingCharges(), SwingConstants.CENTER);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(totalLabel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createTaxPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0xF0F0F0));
        JTable table = new JTable();
        DefaultTableModel model = new DefaultTableModel(new String[]{"Client FullName", "Tax"}, 0);
        table.setModel(model);
        table.getTableHeader().setBackground(new Color(0x001F4D));
        table.getTableHeader().setForeground(Color.WHITE);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        for (Object[] row : UzimaDatabase.getAllTaxes()) {
            model.addRow(row);
        }
        return panel;
    }

    private JPanel createFeesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0xF0F0F0));
        JTable table = new JTable();
        DefaultTableModel model = new DefaultTableModel(new String[]{"Client FullName", "Survey Fee", "Local Authority Fee"}, 0);
        table.setModel(model);
        table.getTableHeader().setBackground(new Color(0x001F4D));
        table.getTableHeader().setForeground(Color.WHITE);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        for (Object[] row : UzimaDatabase.getAllFees()) {
            model.addRow(row);
        }

        JLabel totalLabel = new JLabel("Total Fees (Survey + Local Authority): " + UzimaDatabase.getTotalFees(), SwingConstants.CENTER);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(totalLabel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createRevenuePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0xF0F0F0));
        JTable table = new JTable();
        DefaultTableModel model = new DefaultTableModel(new String[]{"Client FullName", "Tax Amount"}, 0);
        table.setModel(model);
        table.getTableHeader().setBackground(new Color(0x001F4D));
        table.getTableHeader().setForeground(Color.WHITE);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        for (Object[] row : UzimaDatabase.getAllRevenue()) {
            model.addRow(row);
        }
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdminDashBoard());
    }
}
