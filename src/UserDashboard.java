import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class UserDashboard extends JFrame {

    private static final Color PRIMARY_COLOR = new Color(0x1A1A2E);
    private static final Color ACCENT_COLOR = new Color(0x0F3460);
    private static final Color BUTTON_COLOR = new Color(0xE94560);
    private static final Color HOVER_COLOR = new Color(0xFF6F91);
    private static final Color TEXT_COLOR = Color.WHITE;

    public UserDashboard() {
        setTitle("Uzima - Client Dashboard");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create menu bar
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(ACCENT_COLOR);
        menuBar.setForeground(TEXT_COLOR);
        setJMenuBar(menuBar);

        // Create menu
        JMenu menu = new JMenu("Menu");
        menu.setForeground(TEXT_COLOR);
        menuBar.add(menu);

        // Create menu items
        JMenuItem menuItemGoBack = new JMenuItem("Back");
        JMenuItem menuItemSignOut = new JMenuItem("Logout");

        // Add menu items to menu
        menu.add(menuItemGoBack);
        menu.add(menuItemSignOut);

        menuItemGoBack.addActionListener(e -> {
            new Login().setVisible(true);
            UserDashboard.this.dispose();
        });

        menuItemSignOut.addActionListener(e -> {
            new Login().setVisible(true);
            UserDashboard.this.dispose();
        });

        // Create a main panel with BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(PRIMARY_COLOR);
        add(mainPanel);

        // Sidebar panel
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(ACCENT_COLOR);
        sidebar.setPreferredSize(new Dimension(150, getHeight()));
        mainPanel.add(sidebar, BorderLayout.WEST);

        // Sidebar labels
        sidebar.add(createSidebarLabel("Client"));
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));

        sidebar.add(createSidebarLabel("Services"));
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));

        // Center Welcome Label
        JLabel welcomeLabel = new JLabel("Welcome to Uzima Services", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        welcomeLabel.setForeground(TEXT_COLOR);
        mainPanel.add(welcomeLabel, BorderLayout.CENTER);

        // Add listeners to labels
        sidebar.getComponent(0).addMouseListener(new LabelMouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new Customer().setVisible(true);
                UserDashboard.this.dispose();
            }
        });

        sidebar.getComponent(2).addMouseListener(new LabelMouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new Services().setVisible(true);
                UserDashboard.this.dispose();
            }
        });

        setVisible(true);
    }

    private JLabel createSidebarLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setPreferredSize(new Dimension(150, 40));
        label.setOpaque(true);
        label.setBackground(BUTTON_COLOR);
        label.setForeground(TEXT_COLOR);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return label;
    }

    private abstract static class LabelMouseListener extends MouseAdapter {
        @Override
        public void mouseEntered(MouseEvent e) {
            ((JLabel) e.getSource()).setBackground(HOVER_COLOR);
        }

        @Override
        public void mouseExited(MouseEvent e) {
            ((JLabel) e.getSource()).setBackground(BUTTON_COLOR);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(UserDashboard::new);
    }
}
