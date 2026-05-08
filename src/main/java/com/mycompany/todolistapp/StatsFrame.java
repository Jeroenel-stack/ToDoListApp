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
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import java.awt.Image;
import java.io.File;

public class StatsFrame extends JFrame {

    private final int FRAME_WIDTH = 430;
    private final int FRAME_HEIGHT = 790;

    private final Color BG = new Color(236, 248, 238);
    private final Color WHITE = Color.WHITE;
    private final Color GREEN = new Color(34, 197, 94);
    private final Color YELLOW = new Color(234, 179, 8);
    private final Color RED = new Color(239, 68, 68);
    private final Color TEXT = new Color(17, 24, 39);
    private final Color MUTED = new Color(107, 114, 128);

    private JLabel lblTotalTasks;
    private JLabel lblCompletedText;
    private JLabel lblPendingText;
    private JLabel lblOverdueText;
    private JLabel lblProductivityPercent;
    private JLabel lblProductivitySub;
    private JLabel lblProductivityArrow;
    private JLabel lblFilterText;
    private String selectedFilter = "This Week";

    private DonutChartPanel donutChartPanel;
    private TaskDAO taskDAO;

    public StatsFrame() {
        taskDAO = new TaskDAO();

        setTitle("To-Do List System - Statistics");
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initUI();
        loadStatsData();
    }

    private void initUI() {
        JPanel root = new JPanel(null);
        root.setBackground(BG);
        setContentPane(root);

        JPanel content = new JPanel(null);
        content.setBackground(BG);
        content.setPreferredSize(new Dimension(FRAME_WIDTH, 980));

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
        back.setBounds(28, 28, 50, 45);
        back.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                new DashboardFrame().setVisible(true);
                dispose();
            }
        });
        content.add(back);

        JLabel avatar = createCircularAvatar(64);
        avatar.setBounds(330, 24, 64, 64);
        content.add(avatar);

        RoundedPanel statusDot = new RoundedPanel(20, GREEN);
        statusDot.setBounds(378, 72, 14, 14);
        statusDot.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        content.add(statusDot);

        JLabel title = new JLabel("Task Statistics");
        title.setFont(new Font("Segoe UI", Font.BOLD, 35));
        title.setForeground(TEXT);
        title.setBounds(30, 115, 370, 48);
        content.add(title);

        JLabel subtitle = new JLabel("Track your progress and stay on top of your goals.");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(MUTED);
        subtitle.setBounds(32, 168, 370, 28);
        content.add(subtitle);

        RoundedPanel filter = createFilterPill();
        filter.setBounds(32, 220, 195, 52);
        content.add(filter);

        RoundedPanel chartCard = createChartCard();
        chartCard.setBounds(28, 310, 374, 305);
        content.add(chartCard);

        RoundedPanel productivityCard = createProductivityCard();
        productivityCard.setBounds(28, 630, 374, 300);
        content.add(productivityCard);

        JPanel bottomNav = createBottomNavigation();
        bottomNav.setBounds(0, 690, FRAME_WIDTH, 80);
        root.add(bottomNav);

        root.setComponentZOrder(bottomNav, 0);
        root.setComponentZOrder(scrollPane, 1);
    }
    private JLabel createCircularAvatar(int size) {
    ImageIcon avatarIcon = loadProfileAvatar(size, size);
    Image avatarImage = avatarIcon != null ? avatarIcon.getImage() : null;

    JLabel label = new JLabel() {
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(Color.WHITE);
            g2.fillOval(0, 0, getWidth(), getHeight());

            if (avatarImage != null) {
                g2.setClip(new java.awt.geom.Ellipse2D.Float(
                        3,
                        3,
                        getWidth() - 6,
                        getHeight() - 6
                ));

                g2.drawImage(
                        avatarImage,
                        3,
                        3,
                        getWidth() - 6,
                        getHeight() - 6,
                        this
                );

                g2.setClip(null);
            }

            g2.setColor(new Color(220, 252, 231));
            g2.setStroke(new BasicStroke(2));
            g2.drawOval(1, 1, getWidth() - 3, getHeight() - 3);

            g2.dispose();
        }
    };

    label.setOpaque(false);
    return label;
}
    
    private void showFilterMenu(JPanel parent) {
    JPopupMenu menu = new JPopupMenu();

    JMenuItem thisWeek = new JMenuItem("This Week");
    JMenuItem thisMonth = new JMenuItem("This Month");
    JMenuItem allTime = new JMenuItem("All Time");

    thisWeek.addActionListener(e -> changeFilter("This Week"));
    thisMonth.addActionListener(e -> changeFilter("This Month"));
    allTime.addActionListener(e -> changeFilter("All Time"));

    menu.add(thisWeek);
    menu.add(thisMonth);
    menu.add(allTime);

    menu.show(parent, 0, parent.getHeight());
}
    private void changeFilter(String filter) {
    selectedFilter = filter;
    lblFilterText.setText(filter);
    loadStatsData();
}

    private RoundedPanel createFilterPill() {
    RoundedPanel pill = new RoundedPanel(26, WHITE);
    pill.setLayout(new BorderLayout(10, 0));
    pill.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
    pill.setCursor(new Cursor(Cursor.HAND_CURSOR));

    JLabel icon = new JLabel();
    icon.setIcon(loadIcon("/images/calendar.png", 22, 22));

    lblFilterText = new JLabel(selectedFilter);
    lblFilterText.setFont(new Font("Segoe UI", Font.BOLD, 16));
    lblFilterText.setForeground(TEXT);

    JLabel arrow = new JLabel("⌄");
    arrow.setFont(new Font("Segoe UI", Font.BOLD, 20));
    arrow.setForeground(TEXT);

    pill.add(icon, BorderLayout.WEST);
    pill.add(lblFilterText, BorderLayout.CENTER);
    pill.add(arrow, BorderLayout.EAST);

    java.awt.event.MouseAdapter click = new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            showFilterMenu(pill);
        }
    };

    pill.addMouseListener(click);
    icon.addMouseListener(click);
    lblFilterText.addMouseListener(click);
    arrow.addMouseListener(click);

    return pill;
}

    private RoundedPanel createChartCard() {
        RoundedPanel card = new RoundedPanel(28, WHITE);
        card.setLayout(null);

        donutChartPanel = new DonutChartPanel();
        donutChartPanel.setBounds(18, 42, 185, 185);
        card.add(donutChartPanel);

        lblTotalTasks = new JLabel("0", SwingConstants.CENTER);
        lblTotalTasks.setFont(new Font("Segoe UI", Font.BOLD, 34));
        lblTotalTasks.setForeground(TEXT);
        lblTotalTasks.setBounds(18, 100, 185, 42);
        card.add(lblTotalTasks);

        JLabel totalLabel = new JLabel("Total Tasks", SwingConstants.CENTER);
        totalLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        totalLabel.setForeground(TEXT);
        totalLabel.setBounds(18, 140, 185, 28);
        card.add(totalLabel);

        JPanel divider = new JPanel();
        divider.setBackground(new Color(229, 231, 235));
        divider.setBounds(212, 58, 1, 165);
        card.add(divider);

        lblCompletedText = createLegendLabel(GREEN);
        lblCompletedText.setBounds(235, 48, 130, 52);
        card.add(lblCompletedText);

        lblPendingText = createLegendLabel(YELLOW);
        lblPendingText.setBounds(235, 120, 130, 52);
        card.add(lblPendingText);

        lblOverdueText = createLegendLabel(RED);
        lblOverdueText.setBounds(235, 192, 130, 52);
        card.add(lblOverdueText);

        JLabel message = new JLabel("Great job! You're more productive.");
        message.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        message.setForeground(TEXT);
        message.setBounds(35, 245, 310, 28);
        card.add(message);

        return card;
    }

    private JLabel createLegendLabel(Color color) {
        JLabel label = new JLabel();
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(color);
        return label;
    }

    private RoundedPanel createProductivityCard() {
        RoundedPanel card = new RoundedPanel(28, WHITE);
        card.setLayout(null);

        JLabel title = new JLabel("Productivity");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(TEXT);
        title.setBounds(24, 24, 220, 40);
        card.add(title);

        JLabel text1 = new JLabel("You have made");
        text1.setFont(new Font("Segoe UI", Font.PLAIN, 22));
        text1.setForeground(TEXT);
        text1.setBounds(24, 78, 220, 32);
        card.add(text1);

        JLabel text2 = new JLabel("progress by");
        text2.setFont(new Font("Segoe UI", Font.PLAIN, 22));
        text2.setForeground(TEXT);
        text2.setBounds(24, 112, 220, 32);
        card.add(text2);

        lblProductivityPercent = new JLabel("0%");
        lblProductivityPercent.setFont(new Font("Segoe UI", Font.BOLD, 50));
        lblProductivityPercent.setForeground(new Color(22, 163, 74));
        lblProductivityPercent.setBounds(24, 150, 160, 62);
        card.add(lblProductivityPercent);

        lblProductivityArrow = new JLabel();
        lblProductivityArrow.setBounds(24, 220, 20, 20);
        card.add(lblProductivityArrow);

        lblProductivitySub = new JLabel("Start completing tasks today");
        lblProductivitySub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblProductivitySub.setForeground(TEXT);
        lblProductivitySub.setBounds(50, 218, 260, 25);
        card.add(lblProductivitySub);

        JLabel trophy = new JLabel();
        trophy.setHorizontalAlignment(SwingConstants.CENTER);
        trophy.setVerticalAlignment(SwingConstants.CENTER);
        trophy.setIcon(loadIcon("/images/thropy.png", 120, 120));
        trophy.setBounds(220, 88, 125, 120);
        card.add(trophy);

        RoundedPanel note = new RoundedPanel(20, new Color(240, 253, 244));
        note.setLayout(new BorderLayout());
        note.setBounds(24, 250, 326, 38);

        JPanel noteContent = new JPanel(new BorderLayout(8, 0));
noteContent.setOpaque(false);

JLabel starIcon = new JLabel();
starIcon.setIcon(loadIcon("/images/star.png", 20, 20));
starIcon.setHorizontalAlignment(SwingConstants.CENTER);

JLabel noteText = new JLabel("Keep it up! You're building great habits.");
noteText.setFont(new Font("Segoe UI", Font.PLAIN, 13));
noteText.setForeground(TEXT);

noteContent.add(starIcon, BorderLayout.WEST);
noteContent.add(noteText, BorderLayout.CENTER);

note.add(noteContent, BorderLayout.CENTER);

        card.add(note);

        return card;
    }

    private void loadStatsData() {
        int completed = taskDAO.getTaskCountByStatusAndFilter("COMPLETED", selectedFilter);
int pending = taskDAO.getTaskCountByStatusAndFilter("PENDING", selectedFilter);
int overdue = taskDAO.getTaskCountByStatusAndFilter("OVERDUE", selectedFilter);

        int total = completed + pending + overdue;

        int completedPercent = getPercent(completed, total);
        int pendingPercent = getPercent(pending, total);
        int overduePercent = getPercent(overdue, total);

        lblTotalTasks.setText(String.valueOf(total));

        lblCompletedText.setText("<html>Completed<br><span style='font-size:15px;'>"
                + completed + " (" + completedPercent + "%)</span></html>");

        lblPendingText.setText("<html>Pending<br><span style='font-size:15px;'>"
                + pending + " (" + pendingPercent + "%)</span></html>");

        lblOverdueText.setText("<html>Overdue<br><span style='font-size:15px;'>"
                + overdue + " (" + overduePercent + "%)</span></html>");

        lblProductivityPercent.setText(completedPercent + "%");
        if (completedPercent > 0) {
            lblProductivityArrow.setIcon(loadIcon("/images/up_arrow.png", 16, 16));
        } else {
            lblProductivityArrow.setIcon(null);
        }

       if (completedPercent >= 75) {
            lblProductivitySub.setText("Excellent progress today");
        } else if (completedPercent >= 50) {
            lblProductivitySub.setText("Good progress today");
        } else if (completedPercent > 0) {
            lblProductivitySub.setText("Keep going, you can do it");
        } else {
            lblProductivitySub.setText("Start completing tasks today");
        }

        donutChartPanel.setValues(completed, pending, overdue);
    }

    private int getPercent(int value, int total) {
        if (total == 0) {
            return 0;
        }
        return (int) Math.round((value * 100.0) / total);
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
        }));

        nav.add(createNavItem("Stats", "/images/stats.png", true, () -> {
            // already here
        }));

        nav.add(createNavItem("Profile", "/images/profile.png", false, () -> {
    new ProfileFrame().setVisible(true);
    dispose();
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

    private class DonutChartPanel extends JPanel {

        private int completed = 0;
        private int pending = 0;
        private int overdue = 0;

        public DonutChartPanel() {
            setOpaque(false);
        }

        public void setValues(int completed, int pending, int overdue) {
            this.completed = completed;
            this.pending = pending;
            this.overdue = overdue;
            repaint();
        }

        @Override
protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    Graphics2D g2 = (Graphics2D) g.create();
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

    int total = completed + pending + overdue;

    int size = Math.min(getWidth(), getHeight()) - 34;
    int x = (getWidth() - size) / 2;
    int y = (getHeight() - size) / 2;
    int thickness = 32;

    g2.setStroke(new BasicStroke(
            thickness,
            BasicStroke.CAP_BUTT,
            BasicStroke.JOIN_ROUND
    ));

    if (total == 0) {
        g2.setColor(new Color(229, 231, 235));
        g2.drawArc(x, y, size, size, 0, 360);
        g2.dispose();
        return;
    }

    int startAngle = 90;

    int completedAngle = (int) Math.round((completed * 360.0) / total);
    int pendingAngle = (int) Math.round((pending * 360.0) / total);
    int overdueAngle = 360 - completedAngle - pendingAngle;

    g2.setColor(GREEN);
    g2.drawArc(x, y, size, size, startAngle, -completedAngle);
    startAngle -= completedAngle;

    g2.setColor(YELLOW);
    g2.drawArc(x, y, size, size, startAngle, -pendingAngle);
    startAngle -= pendingAngle;

    g2.setColor(RED);
    g2.drawArc(x, y, size, size, startAngle, -overdueAngle);

    g2.dispose();
}
    }
    private ImageIcon loadProfileAvatar(int width, int height) {
    try {
        ImageIcon icon = null;

        if (UserSession.photoPath != null && !UserSession.photoPath.trim().isEmpty()) {
            File file = new File(UserSession.photoPath);

            if (file.exists()) {
                icon = new ImageIcon(UserSession.photoPath);
            }
        }

        if (icon == null) {
            java.net.URL url = getClass().getResource("/images/user.png");

            if (url != null) {
                icon = new ImageIcon(url);
            }
        }

        if (icon != null) {
            Image scaled = icon.getImage().getScaledInstance(
                    width,
                    height,
                    Image.SCALE_SMOOTH
            );

            return new ImageIcon(scaled);
        }

    } catch (Exception e) {
        System.out.println("Stats avatar load error: " + e.getMessage());
    }

    return null;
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