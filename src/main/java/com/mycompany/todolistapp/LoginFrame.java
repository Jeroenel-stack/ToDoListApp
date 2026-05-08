package com.mycompany.todolistapp;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginFrame extends JFrame {

    private final int BASE_WIDTH = 484;
    private final int BASE_HEIGHT = 892;

    private final int FRAME_WIDTH = 430;
    private final int FRAME_HEIGHT = 790;

    private JLabel lblBackground;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JLabel lblCreateAccount;

    public LoginFrame() {
        setTitle("To-Do List System - Login");
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);
        getContentPane().setPreferredSize(new Dimension(FRAME_WIDTH, FRAME_HEIGHT));

        initLoginComponents();
        loadLoginImage();

        pack();
        setLocationRelativeTo(null);
    }

    private int sx(int value) {
        return (int) Math.round(value * (FRAME_WIDTH / (double) BASE_WIDTH));
    }

    private int sy(int value) {
        return (int) Math.round(value * (FRAME_HEIGHT / (double) BASE_HEIGHT));
    }

    private void initLoginComponents() {
        lblBackground = new JLabel();
        lblBackground.setBounds(0, 0, FRAME_WIDTH, FRAME_HEIGHT);

        txtEmail = new JTextField();
        txtEmail.setBounds(sx(115), sy(330), sx(290), sy(45));
        txtEmail.setOpaque(false);
        txtEmail.setBorder(null);
        txtEmail.setForeground(Color.BLACK);
        txtEmail.setCaretColor(Color.BLACK);
        txtEmail.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 15));

        txtPassword = new JPasswordField();
        txtPassword.setBounds(sx(115), sy(410), sx(290), sy(45));
        txtPassword.setOpaque(false);
        txtPassword.setBorder(null);
        txtPassword.setForeground(Color.BLACK);
        txtPassword.setCaretColor(Color.BLACK);
        txtPassword.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 15));

        btnLogin = new JButton();
        btnLogin.setBounds(sx(35), sy(590), sx(415), sy(65));
        btnLogin.setOpaque(false);
        btnLogin.setContentAreaFilled(false);
        btnLogin.setBorderPainted(false);
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnLogin.addActionListener(e -> loginUser());

        lblCreateAccount = new JLabel();
        lblCreateAccount.setBounds(sx(315), sy(800), sx(120), sy(30));
        lblCreateAccount.setCursor(new Cursor(Cursor.HAND_CURSOR));

        lblCreateAccount.addMouseListener(new java.awt.event.MouseAdapter() {
    @Override
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        new RegisterFrame().setVisible(true);
        dispose();
    }
});

        getContentPane().add(txtEmail);
        getContentPane().add(txtPassword);
        getContentPane().add(btnLogin);
        getContentPane().add(lblCreateAccount);
        getContentPane().add(lblBackground);

        getContentPane().setComponentZOrder(
                lblBackground,
                getContentPane().getComponentCount() - 1
        );
    }
    private void loginUser() {
    String email = txtEmail.getText().trim();
    String password = new String(txtPassword.getPassword()).trim();

    if (email.isEmpty() || password.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter email and password.");
        return;
    }

    UserDAO userDAO = new UserDAO();

    boolean success = userDAO.loginUser(email, password);

    if (success) {
        JOptionPane.showMessageDialog(this, "Login successful!");

        new DashboardFrame().setVisible(true);
        dispose();

    } else {
        JOptionPane.showMessageDialog(this, "Invalid email or password. Please try again.");
    }
}

    private void loadLoginImage() {
        java.net.URL imageURL = getClass().getResource("/images/login.png");

        if (imageURL == null) {
            JOptionPane.showMessageDialog(this, "login.png not found!");
            return;
        }

        ImageIcon icon = new ImageIcon(imageURL);

        Image image = icon.getImage().getScaledInstance(
                FRAME_WIDTH,
                FRAME_HEIGHT,
                Image.SCALE_SMOOTH
        );

        lblBackground.setIcon(new ImageIcon(image));
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}