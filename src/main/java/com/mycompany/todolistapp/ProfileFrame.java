package com.mycompany.todolistapp;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.RenderingHints;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class ProfileFrame extends JFrame {

    private final int FRAME_WIDTH = 430;
    private final int FRAME_HEIGHT = 790;

    private final Color BG = new Color(236, 248, 238);
    private final Color WHITE = Color.WHITE;
    private final Color GREEN = new Color(34, 197, 94);
    private final Color GREEN_DARK = new Color(5, 92, 76);
    private final Color RED = new Color(239, 68, 68);
    private final Color TEXT = new Color(17, 24, 39);
    private final Color MUTED = new Color(107, 114, 128);

    private JLabel lblPhoto;
    private JTextField txtFirstName;
    private JTextField txtLastName;
    private JTextField txtUsername;
    private JTextField txtEmail;
    private JTextField txtAge;
    private JPasswordField txtPassword;

    private String selectedPhotoPath;

    public ProfileFrame() {
        setTitle("To-Do List System - Profile");
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        selectedPhotoPath = UserSession.photoPath;

        initUI();
        loadUserData();
    }

    private void initUI() {
        JPanel root = new JPanel(null);
        root.setBackground(BG);
        setContentPane(root);

        JPanel content = new JPanel(null);
        content.setBackground(BG);
        content.setPreferredSize(new Dimension(FRAME_WIDTH, 1010));

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBounds(0, 0, FRAME_WIDTH, 690);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(BG);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(18);
        root.add(scrollPane);

        JLabel back = new JLabel("←");
        back.setFont(new Font("Segoe UI", Font.BOLD, 32));
        back.setForeground(GREEN);
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        back.setBounds(28, 24, 50, 45);
        back.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                new DashboardFrame().setVisible(true);
                dispose();
            }
        });
        content.add(back);

        JLabel title = new JLabel("Profile");
        title.setFont(new Font("Segoe UI", Font.BOLD, 38));
        title.setForeground(GREEN_DARK);
        title.setBounds(30, 85, 250, 50);
        content.add(title);

        JLabel subtitle = new JLabel("Update your account information.");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitle.setForeground(MUTED);
        subtitle.setBounds(32, 135, 330, 28);
        content.add(subtitle);

        lblPhoto = new JLabel("PHOTO", SwingConstants.CENTER);
        lblPhoto.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblPhoto.setForeground(MUTED);
        lblPhoto.setOpaque(true);
        lblPhoto.setBackground(WHITE);
        lblPhoto.setBorder(BorderFactory.createLineBorder(new Color(220, 252, 231), 3));
        lblPhoto.setBounds(150, 185, 120, 120);
        content.add(lblPhoto);

        JButton btnUpload = createGreenButton("Upload Photo");
        btnUpload.setBounds(120, 318, 180, 42);
        btnUpload.addActionListener(e -> choosePhoto());
        content.add(btnUpload);

        RoundedPanel formCard = new RoundedPanel(28, WHITE);
        formCard.setLayout(null);
        formCard.setBounds(28, 385, 374, 430);
        content.add(formCard);

        txtFirstName = addField(formCard, "First Name", 24, 25);
        txtLastName = addField(formCard, "Last Name", 24, 95);
        txtUsername = addField(formCard, "Username", 24, 165);
        txtEmail = addField(formCard, "Email", 24, 235);
        txtAge = addField(formCard, "Age", 24, 305);

        JLabel lblPassword = new JLabel("New Password");
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblPassword.setForeground(TEXT);
        lblPassword.setBounds(24, 370, 150, 20);
        formCard.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPassword.setBounds(150, 362, 195, 36);
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 252, 231), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formCard.add(txtPassword);

        JLabel note = new JLabel("Leave password blank if you do not want to change it.");
        note.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        note.setForeground(MUTED);
        note.setBounds(24, 405, 320, 20);
        formCard.add(note);

        JButton btnSave = createGreenButton("Save Changes");
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnSave.setBounds(28, 840, 374, 55);
        btnSave.addActionListener(e -> saveProfile());
        content.add(btnSave);

        JButton btnLogout = createLogoutButton("Log Out");
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnLogout.setBounds(28, 910, 374, 50);
        btnLogout.addActionListener(e -> logoutUser());
        content.add(btnLogout);

        JPanel bottomNav = createBottomNavigation();
        bottomNav.setBounds(0, 690, FRAME_WIDTH, 80);
        root.add(bottomNav);

        root.setComponentZOrder(bottomNav, 0);
        root.setComponentZOrder(scrollPane, 1);
    }

    private JTextField addField(JPanel parent, String label, int x, int y) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(TEXT);
        lbl.setBounds(x, y, 120, 25);
        parent.add(lbl);

        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBounds(150, y - 4, 195, 36);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 252, 231), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        parent.add(field);

        return field;
    }

    private JButton createGreenButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(GREEN);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private JButton createLogoutButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(RED);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void loadUserData() {
        txtFirstName.setText(UserSession.firstName == null ? "" : UserSession.firstName);
        txtLastName.setText(UserSession.lastName == null ? "" : UserSession.lastName);
        txtUsername.setText(UserSession.username == null ? "" : UserSession.username);
        txtEmail.setText(UserSession.email == null ? "" : UserSession.email);
        txtAge.setText(UserSession.age <= 0 ? "" : String.valueOf(UserSession.age));

        loadProfilePhoto(selectedPhotoPath);
    }

    private void loadProfilePhoto(String path) {
        if (path == null || path.trim().isEmpty()) {
            lblPhoto.setText("PHOTO");
            lblPhoto.setIcon(null);
            return;
        }

        File file = new File(path);

        if (!file.exists()) {
            lblPhoto.setText("PHOTO");
            lblPhoto.setIcon(null);
            return;
        }

        ImageIcon icon = new ImageIcon(path);
        Image image = icon.getImage().getScaledInstance(110, 110, Image.SCALE_SMOOTH);

        lblPhoto.setText("");
        lblPhoto.setIcon(new ImageIcon(image));
    }

    private void choosePhoto() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Choose Profile Photo");

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                File selectedFile = chooser.getSelectedFile();

                File folder = new File("profile_photos");
                if (!folder.exists()) {
                    folder.mkdirs();
                }

                String fileName = "user_" + UserSession.userId + "_" + System.currentTimeMillis()
                        + "_" + selectedFile.getName();

                File destination = new File(folder, fileName);

                Files.copy(
                        selectedFile.toPath(),
                        destination.toPath(),
                        StandardCopyOption.REPLACE_EXISTING
                );

                selectedPhotoPath = destination.getAbsolutePath();
                loadProfilePhoto(selectedPhotoPath);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Failed to upload photo: " + e.getMessage());
            }
        }
    }

    private void saveProfile() {
        String firstName = txtFirstName.getText().trim();
        String lastName = txtLastName.getText().trim();
        String username = txtUsername.getText().trim();
        String email = txtEmail.getText().trim();
        String ageText = txtAge.getText().trim();
        String newPassword = new String(txtPassword.getPassword()).trim();

        if (firstName.isEmpty() || lastName.isEmpty() || username.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please complete first name, last name, username, and email.");
            return;
        }

        int age = 0;

        if (!ageText.isEmpty()) {
            try {
                age = Integer.parseInt(ageText);

                if (age < 1 || age > 120) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid age.");
                    return;
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Age must be a number.");
                return;
            }
        }

        System.out.println("Current user ID: " + UserSession.userId);

        UserDAO userDAO = new UserDAO();

        boolean success = userDAO.updateProfile(
                UserSession.userId,
                firstName,
                lastName,
                username,
                email,
                age,
                selectedPhotoPath,
                newPassword
        );

        if (success) {
            JOptionPane.showMessageDialog(this, "Profile updated successfully!");
            txtPassword.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update profile.");
        }
    }

    private void logoutUser() {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to log out?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            UserSession.clear();

            new LoginFrame().setVisible(true);
            dispose();
        }
    }

    private JPanel createBottomNavigation() {
        RoundedPanel nav = new RoundedPanel(0, WHITE);
        nav.setLayout(new GridLayout(1, 4));
        nav.setBorder(BorderFactory.createEmptyBorder(8, 12, 10, 12));

        nav.add(createNavItem("Home", "/images/home.png", false, () -> {
            new DashboardFrame().setVisible(true);
            dispose();
        }));

        nav.add(createNavItem("Tasks", "/images/tasks.png", false, () -> {
            new AllTasksFrame().setVisible(true);
            dispose();
        }));

        nav.add(createNavItem("Stats", "/images/stats.png", false, () -> {
            new StatsFrame().setVisible(true);
            dispose();
        }));

        nav.add(createNavItem("Profile", "/images/profile.png", true, () -> {
            // already on profile
        }));

        return nav;
    }

    private JPanel createNavItem(String text, String iconPath, boolean active, Runnable action) {
        JPanel item = new JPanel();
        item.setOpaque(false);
        item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));
        item.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel topBar = new JLabel();
        topBar.setOpaque(true);
        topBar.setBackground(active ? GREEN : WHITE);
        topBar.setMaximumSize(new Dimension(44, 4));
        topBar.setPreferredSize(new Dimension(44, 4));
        topBar.setAlignmentX(CENTER_ALIGNMENT);

        JLabel iconLabel = new JLabel();
        iconLabel.setAlignmentX(CENTER_ALIGNMENT);
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        iconLabel.setIcon(loadIcon(iconPath, 24, 24));
        iconLabel.setBorder(BorderFactory.createEmptyBorder(8, 0, 2, 0));

        JLabel textLabel = new JLabel(text, SwingConstants.CENTER);
        textLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        textLabel.setForeground(active ? GREEN : MUTED);
        textLabel.setAlignmentX(CENTER_ALIGNMENT);

        java.awt.event.MouseAdapter clickAction = new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (action != null) {
                    action.run();
                }
            }
        };

        item.addMouseListener(clickAction);
        iconLabel.addMouseListener(clickAction);
        textLabel.addMouseListener(clickAction);

        item.add(topBar);
        item.add(iconLabel);
        item.add(textLabel);

        return item;
    }

    private ImageIcon loadIcon(String path, int width, int height) {
        java.net.URL iconURL = getClass().getResource(path);

        if (iconURL == null) {
            System.out.println("Icon not found: " + path);
            return null;
        }

        ImageIcon icon = new ImageIcon(iconURL);
        Image scaled = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    private static class RoundedPanel extends JPanel {

        private final int radius;
        private final Color backgroundColor;

        public RoundedPanel(int radius, Color backgroundColor) {
            this.radius = radius;
            this.backgroundColor = backgroundColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(backgroundColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

            g2.setColor(new Color(229, 231, 235));
            g2.setStroke(new BasicStroke(1));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);

            g2.dispose();
            super.paintComponent(g);
        }
    }
}