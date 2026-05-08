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

public class RegisterFrame extends JFrame {

    private final int BASE_WIDTH = 484;
    private final int BASE_HEIGHT = 892;

    private final int FRAME_WIDTH = 430;
    private final int FRAME_HEIGHT = 790;

    private JLabel lblBackground;
    private JTextField txtFirstName;
    private JTextField txtLastName;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmPassword;
    private JButton btnCreateAccount;
    private JLabel lblSignIn;
    private JLabel lblBack;

    public RegisterFrame() {
        setTitle("To-Do List System - Register");
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);
        getContentPane().setPreferredSize(new Dimension(FRAME_WIDTH, FRAME_HEIGHT));

        initRegisterComponents();
        loadRegisterImage();

        pack();
        setLocationRelativeTo(null);
    }

    private int sx(int value) {
        return (int) Math.round(value * (FRAME_WIDTH / (double) BASE_WIDTH));
    }

    private int sy(int value) {
        return (int) Math.round(value * (FRAME_HEIGHT / (double) BASE_HEIGHT));
    }

    private void initRegisterComponents() {
        lblBackground = new JLabel();
        lblBackground.setBounds(0, 0, FRAME_WIDTH, FRAME_HEIGHT);

        lblBack = new JLabel();
        lblBack.setBounds(sx(25), sy(55), sx(60), sy(60));
        lblBack.setCursor(new Cursor(Cursor.HAND_CURSOR));

        lblBack.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                new LoginFrame().setVisible(true);
                dispose();
            }
        });

        txtFirstName = new JTextField();
        txtFirstName.setBounds(sx(115), sy(255), sx(290), sy(35));
        styleTextField(txtFirstName);

        txtLastName = new JTextField();
        txtLastName.setBounds(sx(115), sy(370), sx(290), sy(35));
        styleTextField(txtLastName);

        txtEmail = new JTextField();
        txtEmail.setBounds(sx(115), sy(480), sx(290), sy(35));
        styleTextField(txtEmail);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(sx(115), sy(590), sx(250), sy(35));
        stylePasswordField(txtPassword);

        txtConfirmPassword = new JPasswordField();
        txtConfirmPassword.setBounds(sx(115), sy(700), sx(250), sy(35));
        stylePasswordField(txtConfirmPassword);

        btnCreateAccount = new JButton();
        btnCreateAccount.setBounds(sx(50), sy(780), sx(385), sy(60));
        btnCreateAccount.setOpaque(false);
        btnCreateAccount.setContentAreaFilled(false);
        btnCreateAccount.setBorderPainted(false);
        btnCreateAccount.setFocusPainted(false);
        btnCreateAccount.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnCreateAccount.addActionListener(e -> registerUser());

        lblSignIn = new JLabel();
        lblSignIn.setBounds(sx(315), sy(835), sx(100), sy(30));
        lblSignIn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        lblSignIn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                new LoginFrame().setVisible(true);
                dispose();
            }
        });

        getContentPane().add(lblBack);
        getContentPane().add(txtFirstName);
        getContentPane().add(txtLastName);
        getContentPane().add(txtEmail);
        getContentPane().add(txtPassword);
        getContentPane().add(txtConfirmPassword);
        getContentPane().add(btnCreateAccount);
        getContentPane().add(lblSignIn);
        getContentPane().add(lblBackground);

        getContentPane().setComponentZOrder(
                lblBackground,
                getContentPane().getComponentCount() - 1
        );
    }

    private void styleTextField(JTextField field) {
        field.setOpaque(false);
        field.setBorder(null);
        field.setForeground(Color.BLACK);
        field.setCaretColor(Color.BLACK);
        field.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 15));
    }

    private void stylePasswordField(JPasswordField field) {
        field.setOpaque(false);
        field.setBorder(null);
        field.setForeground(Color.BLACK);
        field.setCaretColor(Color.BLACK);
        field.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 15));
    }

    private void registerUser() {
        String firstName = txtFirstName.getText().trim();
        String lastName = txtLastName.getText().trim();
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        String confirmPassword = new String(txtConfirmPassword.getPassword()).trim();

        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty()
                || password.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please complete all fields.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Password and confirm password do not match.");
            return;
        }

        UserDAO userDAO = new UserDAO();

        if (userDAO.emailExists(email)) {
            JOptionPane.showMessageDialog(this, "Email already exists. Please use another email.");
            return;
        }

        boolean success = userDAO.registerUser(firstName, lastName, email, password);

        if (success) {
            JOptionPane.showMessageDialog(this, "Account created successfully!");

            new LoginFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to create account. Please try again.");
        }
    }

    private void loadRegisterImage() {
        java.net.URL imageURL = getClass().getResource("/images/register.png");

        if (imageURL == null) {
            JOptionPane.showMessageDialog(this, "register.png not found!");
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
}