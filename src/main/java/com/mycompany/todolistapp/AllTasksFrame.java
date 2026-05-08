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
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

public class AllTasksFrame extends JFrame {

    private final int FRAME_WIDTH = 430;
    private final int FRAME_HEIGHT = 790;

    private final Color BG = new Color(236, 248, 238);
    private final Color WHITE = Color.WHITE;
    private final Color GREEN = new Color(34, 197, 94);
    private final Color GREEN_DARK = new Color(5, 92, 76);
    private final Color TEXT = new Color(17, 24, 39);
    private final Color MUTED = new Color(107, 114, 128);

    private JPanel taskPanel;

    public AllTasksFrame() {
        setTitle("To-Do List System - All Tasks");
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initUI();
        loadAllTasks();
    }
    
    

    private void initUI() {
        JPanel root = new JPanel(null);
        root.setBackground(BG);
        setContentPane(root);

        JPanel content = new JPanel();
        content.setBackground(BG);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(BorderFactory.createEmptyBorder(28, 28, 28, 28));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setMaximumSize(new Dimension(374, 70));

        JLabel back = new JLabel("←");
        back.setFont(new Font("Segoe UI", Font.BOLD, 30));
        back.setForeground(GREEN);
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        back.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                new DashboardFrame().setVisible(true);
                dispose();
            }
        });

        JLabel title = new JLabel("All Tasks");
        title.setFont(new Font("Segoe UI", Font.BOLD, 34));
        title.setForeground(GREEN_DARK);

        header.add(back, BorderLayout.WEST);
        header.add(title, BorderLayout.CENTER);

        content.add(header);
        content.add(Box.createVerticalStrut(20));

        taskPanel = new JPanel();
        taskPanel.setOpaque(false);
        taskPanel.setLayout(new BoxLayout(taskPanel, BoxLayout.Y_AXIS));

        content.add(taskPanel);
        content.add(Box.createVerticalStrut(100));

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBounds(0, 0, FRAME_WIDTH, 690);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(BG);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(18);

        root.add(scrollPane);

        JPanel bottomNav = createBottomNavigation();
        bottomNav.setBounds(0, 690, FRAME_WIDTH, 80);
        root.add(bottomNav);

        root.setComponentZOrder(bottomNav, 0);
        root.setComponentZOrder(scrollPane, 1);
    }

    private void loadAllTasks() {
        taskPanel.removeAll();

        TaskDAO taskDAO = new TaskDAO();
        List<String[]> tasks = taskDAO.getAllTasks();

        if (tasks.isEmpty()) {
            JLabel empty = new JLabel("No tasks found.");
            empty.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            empty.setForeground(MUTED);
            taskPanel.add(empty);
            return;
        }

        for (String[] task : tasks) {
            taskPanel.add(createTaskCard(
                    task[0],
                    task[1],
                    task[2],
                    task[3],
                    task[4]
            ));
            taskPanel.add(Box.createVerticalStrut(14));
        }

        taskPanel.revalidate();
        taskPanel.repaint();
    }

    private JPanel createTaskCard(String title, String description, String dueDate, String priority, String status) {
        RoundedPanel card = new RoundedPanel(22, WHITE);
        card.setLayout(new BorderLayout(12, 0));
        card.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        card.setMaximumSize(new Dimension(374, 115));
        card.setPreferredSize(new Dimension(374, 115));
        card.setMinimumSize(new Dimension(374, 115));

        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitle.setForeground(TEXT);

        JLabel lblDesc = new JLabel(description);
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblDesc.setForeground(MUTED);

        JLabel lblDate = new JLabel("Due: " + dueDate);
        lblDate.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblDate.setForeground(TEXT);

        JLabel lblStatus = new JLabel("Status: " + status);
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblStatus.setForeground(MUTED);

        textPanel.add(lblTitle);
        textPanel.add(Box.createVerticalStrut(3));
        textPanel.add(lblDesc);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(lblDate);
        textPanel.add(lblStatus);

        JLabel badge = createPriorityBadge(priority);

        card.add(textPanel, BorderLayout.CENTER);
        card.add(badge, BorderLayout.EAST);

        return card;
    }

    private JLabel createPriorityBadge(String priority) {
        JLabel badge = new JLabel(priority, SwingConstants.CENTER);
        badge.setFont(new Font("Segoe UI", Font.BOLD, 12));
        badge.setOpaque(true);
        badge.setPreferredSize(new Dimension(90, 42));

        if ("HIGH".equalsIgnoreCase(priority)) {
            badge.setBackground(new Color(254, 226, 226));
            badge.setForeground(new Color(185, 28, 28));
        } else if ("MEDIUM".equalsIgnoreCase(priority)) {
            badge.setBackground(new Color(254, 249, 195));
            badge.setForeground(new Color(161, 98, 7));
        } else {
            badge.setBackground(new Color(220, 252, 231));
            badge.setForeground(new Color(22, 101, 52));
        }

        return badge;
    }

    private JPanel createBottomNavigation() {
        RoundedPanel nav = new RoundedPanel(0, WHITE);
        nav.setLayout(new GridLayout(1, 4));
        nav.setBorder(BorderFactory.createEmptyBorder(8, 12, 10, 12));

        nav.add(createNavItem("Home", "/images/home.png", false, () -> {
            new DashboardFrame().setVisible(true);
            dispose();
        }));

        nav.add(createNavItem("Tasks", "/images/tasks.png", true, () -> {
            // already on All Tasks page
        }));

        nav.add(createNavItem("Stats", "/images/stats.png", false, () -> {
            new StatsFrame().setVisible(true);
            dispose();
        }));

        nav.add(createNavItem("Profile", "/images/profile.png", false, () -> {
    new ProfileFrame().setVisible(true);
    dispose();
}));

        return nav;
    }
    
    private ImageIcon loadProfileAvatar(int width, int height) {
    try {
        ImageIcon icon = null;

        // 1. Try uploaded photo from session
        if (UserSession.photoPath != null && !UserSession.photoPath.trim().isEmpty()) {
            java.io.File file = new java.io.File(UserSession.photoPath);

            if (file.exists()) {
                icon = new ImageIcon(UserSession.photoPath);
            }
        }

        // 2. Fallback to default user icon
        if (icon == null) {
            java.net.URL url = getClass().getResource("/images/user.png");
            if (url != null) {
                icon = new ImageIcon(url);
            }
        }

        // 3. Scale image
        if (icon != null) {
            Image img = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new ImageIcon(img);
        }

    } catch (Exception e) {
        System.out.println("Avatar load error: " + e.getMessage());
    }

    return null;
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