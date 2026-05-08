package com.mycompany.todolistapp;


import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.RenderingHints;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import java.awt.Rectangle;
import java.awt.BasicStroke;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JComponent;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JProgressBar;
import javax.swing.JOptionPane;
import java.io.File;
import java.awt.Image;
import javax.swing.ImageIcon;
import java.awt.Component;
import java.io.File;

public class DashboardFrame extends JFrame {

    private final int FRAME_WIDTH = 430;
    private final int FRAME_HEIGHT = 790;

    private final Color BG = new Color(236, 248, 238);
    private final Color WHITE = Color.WHITE;
    private final Color DARK_TEXT = new Color(20, 35, 52);
    private final Color SUB_TEXT = new Color(107, 114, 128);

    private final Color GREEN = new Color(34, 197, 94);
    private final Color GREEN_DARK = new Color(5, 92, 76);

    private final Color PENDING = new Color(184, 134, 11);
    private final Color PENDING_BG = new Color(253, 248, 220);

    private final Color OVERDUE = new Color(185, 28, 28);
    private final Color OVERDUE_BG = new Color(254, 242, 242);

    private final Color COMPLETED_BG = new Color(240, 253, 244);

    private JLabel lblCompleted;
    private JLabel lblPending;
    private JLabel lblOverdue;

    private JLabel lblProgressPercent;
    private JLabel lblProgressMessage;
    private JLabel lblLastSynced;
    private JProgressBar progressBar;

    private JPanel taskListPanel;

    private TaskDAO taskDAO;

    public DashboardFrame() {
        taskDAO = new TaskDAO();

        setTitle("To-Do List System - Dashboard");
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initUI();
        loadDashboardData();

        Timer timer = new Timer(5000, e -> loadDashboardData());
        timer.start();
    }

    private void initUI() {
    JPanel root = new JPanel(null);
    root.setBackground(BG);
    setContentPane(root);

    JPanel scrollContent = new ScrollableContentPanel();

    scrollContent.setBackground(BG);
    scrollContent.setLayout(new BoxLayout(scrollContent, BoxLayout.Y_AXIS));
    scrollContent.setBorder(BorderFactory.createEmptyBorder(22, 22, 22, 22));

    scrollContent.add(createHeader());
    scrollContent.add(Box.createVerticalStrut(20));
    scrollContent.add(createSummaryCards());
    scrollContent.add(Box.createVerticalStrut(20));
    scrollContent.add(createProgressCard());
    scrollContent.add(Box.createVerticalStrut(22));
    scrollContent.add(createSectionHeader("Today’s Tasks", "View All"));
    scrollContent.add(Box.createVerticalStrut(10));

    taskListPanel = new JPanel();
    taskListPanel.setOpaque(false);
    taskListPanel.setLayout(new BoxLayout(taskListPanel, BoxLayout.Y_AXIS));
    scrollContent.add(taskListPanel);

    // Extra space so bottom task cards are visible above the bottom navigation
    scrollContent.add(Box.createVerticalStrut(180));

    JScrollPane scrollPane = new JScrollPane(scrollContent);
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

    // Floating + button that does not block scrolling
    JPanel glass = new JPanel(null) {
        @Override
        public boolean contains(int x, int y) {
            for (Component component : getComponents()) {
                if (component.isVisible() && component.getBounds().contains(x, y)) {
                    return true;
                }
            }
            return false;
        }
    };

    glass.setOpaque(false);

    JButton fab = createFloatingAddButton();
    fab.setBounds(332, 600, 72, 72);
    glass.add(fab);

    setGlassPane(glass);
    glass.setVisible(true);
}

    private JPanel createHeader() {
    JPanel panel = new JPanel(null);
    panel.setOpaque(false);
    panel.setPreferredSize(new Dimension(386, 105));
    panel.setMaximumSize(new Dimension(386, 105));
    panel.setMinimumSize(new Dimension(386, 105));
    panel.setAlignmentX(CENTER_ALIGNMENT);

    JLabel title = new JLabel("My Task");
    title.setFont(new Font("Segoe UI", Font.BOLD, 42));
    title.setForeground(GREEN_DARK);
    title.setBounds(0, 0, 230, 55);

    String dateText = LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy"));

    JLabel calendarIcon = new JLabel();
    calendarIcon.setIcon(loadIcon("/images/calendar.png", 20, 20));
    calendarIcon.setBounds(0, 65, 22, 22);

    JLabel dateLabel = new JLabel(dateText);
    dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
    dateLabel.setForeground(DARK_TEXT);
    dateLabel.setBounds(28, 62, 250, 25);

    JLabel avatar = createCircularAvatar(64);
    avatar.setBounds(310, 2, 64, 64);
    panel.add(avatar);

    RoundedPanel statusDot = new RoundedPanel(20, GREEN);
    statusDot.setBounds(358, 50, 14, 14);
    statusDot.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
    panel.add(statusDot);

    

    panel.add(title);
    panel.add(calendarIcon);
    panel.add(dateLabel);
    panel.add(avatar);
    

    return panel;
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
    private JPanel createSummaryCards() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 14, 0));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(386, 145));
        
        panel.setPreferredSize(new Dimension(386, 145));
        panel.setMinimumSize(new Dimension(386, 145));
        panel.setAlignmentX(CENTER_ALIGNMENT);

        lblCompleted = new JLabel("0", SwingConstants.CENTER);
        lblPending = new JLabel("0", SwingConstants.CENTER);
        lblOverdue = new JLabel("0", SwingConstants.CENTER);

        panel.add(createSummaryCard(
                "/images/check.png",
                lblCompleted,
                "Completed",
                COMPLETED_BG,
                new Color(187, 247, 208),
                new Color(22, 163, 74)
        ));

        panel.add(createSummaryCard(
                "/images/pending.png",
                lblPending,
                "Pending",
                PENDING_BG,
                new Color(254, 240, 138),
                PENDING
        ));

        panel.add(createSummaryCard(
                "/images/over_due.png",
                lblOverdue,
                "Overdue",
                OVERDUE_BG,
                new Color(254, 202, 202),
                OVERDUE
        ));

        return panel;
    }

    private JPanel createSummaryCard(String iconPath, JLabel valueLabel, String title,
                                     Color cardBg, Color circleBg, Color valueColor) {
        RoundedPanel card = new RoundedPanel(26, cardBg);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(14, 10, 12, 10));

        RoundedPanel iconCircle = new RoundedPanel(50, circleBg);
        iconCircle.setPreferredSize(new Dimension(56, 56));
        iconCircle.setMaximumSize(new Dimension(56, 56));
        iconCircle.setLayout(new BorderLayout());

        JLabel icon = new JLabel();
        icon.setHorizontalAlignment(SwingConstants.CENTER);
        icon.setIcon(loadIcon(iconPath, 28, 28));
        iconCircle.add(icon, BorderLayout.CENTER);

        iconCircle.setAlignmentX(CENTER_ALIGNMENT);

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        valueLabel.setForeground(valueColor);
        valueLabel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        titleLabel.setForeground(DARK_TEXT);
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);

        card.add(iconCircle);
        card.add(Box.createVerticalStrut(10));
        card.add(valueLabel);
        card.add(Box.createVerticalStrut(2));
        card.add(titleLabel);

        return card;
    }

    private JPanel createProgressCard() {
        RoundedPanel card = new RoundedPanel(26, WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        card.setMaximumSize(new Dimension(386, 165));
        card.setPreferredSize(new Dimension(386, 165));
        card.setMinimumSize(new Dimension(386, 165));
        card.setAlignmentX(CENTER_ALIGNMENT);
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JLabel title = new JLabel("Progress Today");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(DARK_TEXT);

        lblLastSynced = new JLabel("Last synced --:--");
        lblLastSynced.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblLastSynced.setForeground(SUB_TEXT);

        top.add(title, BorderLayout.WEST);
        top.add(lblLastSynced, BorderLayout.EAST);

        progressBar = new RoundedProgressBar();
        progressBar.setMinimum(0);
        progressBar.setMaximum(100);
        progressBar.setValue(0);
        progressBar.setForeground(GREEN);
        progressBar.setBackground(new Color(243, 244, 246));
        progressBar.setPreferredSize(new Dimension(320, 22));
        progressBar.setMaximumSize(new Dimension(320, 22));
        progressBar.setBorder(BorderFactory.createEmptyBorder());
        progressBar.setStringPainted(false);

        JPanel progressPanel = new JPanel(new BorderLayout(10, 0));
        progressPanel.setOpaque(false);
        progressPanel.setBorder(BorderFactory.createEmptyBorder(18, 0, 12, 0));

        lblProgressPercent = new JLabel("0%");
        lblProgressPercent.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblProgressPercent.setForeground(GREEN);

        progressPanel.add(progressBar, BorderLayout.CENTER);
        progressPanel.add(lblProgressPercent, BorderLayout.EAST);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bottom.setOpaque(false);

        JLabel star = new JLabel();
        star.setIcon(loadIcon("/images/stars.png", 22, 22));
        star.setOpaque(true);
        star.setBackground(new Color(220, 252, 231));
        star.setBorder(BorderFactory.createEmptyBorder(9, 10, 9, 10));

        lblProgressMessage = new JLabel("Great job! Keep it up!");
        lblProgressMessage.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblProgressMessage.setForeground(DARK_TEXT);
        lblProgressMessage.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 0));

        bottom.add(star);
        bottom.add(lblProgressMessage);

        card.add(top);
        card.add(progressPanel);
        card.add(bottom);

        return card;
    }

    private JPanel createSectionHeader(String title, String actionText) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(386, 35));
        panel.setPreferredSize(new Dimension(386, 35));
        panel.setMinimumSize(new Dimension(386, 35));
        panel.setAlignmentX(CENTER_ALIGNMENT);
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 19));
        titleLabel.setForeground(DARK_TEXT);

        JLabel action = new JLabel(actionText + "  ");
        action.setFont(new Font("Segoe UI", Font.BOLD, 13));
        action.setForeground(GREEN);
        action.setCursor(new Cursor(Cursor.HAND_CURSOR));
        action.setIcon(loadIcon("/images/add.png", 16, 16));
        action.setHorizontalTextPosition(SwingConstants.LEFT);
        action.setIconTextGap(6);
        
        if (title.equals("Today’s Tasks")) {
    action.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            new AllTasksFrame().setVisible(true);
        }
    });
}

        panel.add(titleLabel, BorderLayout.WEST);
        panel.add(action, BorderLayout.EAST);

        return panel;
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
        System.out.println("Dashboard avatar load error: " + e.getMessage());
    }

    return null;
}

    private void loadDashboardData() {
        int completed = taskDAO.getTaskCountByStatus("COMPLETED");
        int pending = taskDAO.getTaskCountByStatus("PENDING");
        int overdue = taskDAO.getTaskCountByStatus("OVERDUE");

        lblCompleted.setText(String.valueOf(completed));
        lblPending.setText(String.valueOf(pending));
        lblOverdue.setText(String.valueOf(overdue));

        int total = completed + pending + overdue;
        int percent = total > 0 ? (int) Math.round((completed * 100.0) / total) : 0;

        progressBar.setValue(percent);
        lblProgressPercent.setText(percent + "%");

        if (percent >= 75) {
            lblProgressMessage.setText("Great job! Keep it up!");
        } else if (percent >= 40) {
            lblProgressMessage.setText("You’re making good progress!");
        } else {
            lblProgressMessage.setText("Let’s complete more tasks today.");
        }

        String timeText = LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm a"));
        lblLastSynced.setText("Last synced " + timeText);

        loadTasks();
        revalidate();
        repaint();
    }

    private void loadTasks() {
        taskListPanel.removeAll();

        List<String[]> tasks = taskDAO.getTodayTasks();

        if (tasks.isEmpty()) {
            taskListPanel.add(createEmptyCard("No tasks available."));
            return;
        }

        for (String[] task : tasks) {
            String title = task[0];
            String description = task[1];
            String dueDate = task[2];
            String priority = task[3];

            taskListPanel.add(createTaskCard(title, description, dueDate, priority));
            taskListPanel.add(Box.createVerticalStrut(14));
        }
    }

    private JPanel createTaskCard(String title, String description, String dueDate, String priority) {
        RoundedPanel card = new RoundedPanel(24, WHITE);
        card.setLayout(new BorderLayout(12, 0));
        card.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        card.setMaximumSize(new Dimension(386, 118));
        card.setPreferredSize(new Dimension(386, 118));
        card.setMinimumSize(new Dimension(386, 118));
        card.setAlignmentX(CENTER_ALIGNMENT);
        RoundedPanel checkBox = new RoundedPanel(18, new Color(240, 253, 244));
        checkBox.setPreferredSize(new Dimension(54, 54));
        checkBox.setMaximumSize(new Dimension(54, 54));
        checkBox.setLayout(new BorderLayout());

        JLabel checkLabel = new JLabel("□", SwingConstants.CENTER);
        checkLabel.setFont(new Font("Dialog", Font.PLAIN, 28));
        checkLabel.setForeground(new Color(95, 108, 95));
        checkBox.add(checkLabel, BorderLayout.CENTER);

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitle.setForeground(DARK_TEXT);

        JLabel lblDesc = new JLabel(description);
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblDesc.setForeground(SUB_TEXT);

        JPanel dateRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        dateRow.setOpaque(false);

        JLabel dateIcon = new JLabel();
        dateIcon.setIcon(loadIcon("/images/calendar.png", 16, 16));

        JLabel lblDate = new JLabel("  " + dueDate);
        lblDate.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblDate.setForeground(DARK_TEXT);

        dateRow.add(dateIcon);
        dateRow.add(lblDate);

        center.add(lblTitle);
        center.add(Box.createVerticalStrut(4));
        center.add(lblDesc);
        center.add(Box.createVerticalStrut(6));
        center.add(dateRow);

        JPanel right = new JPanel();
        right.setOpaque(false);
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));

        JLabel badge = createPriorityBadge(priority);
        badge.setAlignmentX(CENTER_ALIGNMENT);

        JLabel menu = new JLabel("⋮", SwingConstants.CENTER);
        menu.setFont(new Font("Segoe UI", Font.BOLD, 20));
        menu.setForeground(new Color(75, 85, 99));
        menu.setAlignmentX(CENTER_ALIGNMENT);
        menu.setBorder(BorderFactory.createEmptyBorder(14, 0, 0, 0));

        right.add(badge);
        right.add(menu);

        card.add(checkBox, BorderLayout.WEST);
        card.add(center, BorderLayout.CENTER);
        card.add(right, BorderLayout.EAST);

        return card;
    }

    private JLabel createPriorityBadge(String priority) {
        JLabel badge = new JLabel(priority, SwingConstants.CENTER);
        badge.setFont(new Font("Segoe UI", Font.BOLD, 12));
        badge.setOpaque(true);
        badge.setPreferredSize(new Dimension(88, 34));
        badge.setMaximumSize(new Dimension(88, 34));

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

    private JPanel createEmptyCard(String message) {
        RoundedPanel card = new RoundedPanel(20, WHITE);
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(20, 18, 20, 18));
        card.setMaximumSize(new Dimension(386, 70));

        JLabel label = new JLabel(message);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(SUB_TEXT);

        card.add(label, BorderLayout.CENTER);
        return card;
    }

    private JPanel createBottomNavigation() {
    RoundedPanel nav = new RoundedPanel(0, WHITE);
    nav.setLayout(new GridLayout(1, 4));
    nav.setBorder(BorderFactory.createEmptyBorder(8, 12, 10, 12));

    nav.add(createNavItem("Home", "/images/home.png", true, () -> {
        // already on dashboard
    }));

    nav.add(createNavItem("Tasks", "/images/tasks.png", false, () -> {
    new AllTasksFrame().setVisible(true);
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
    iconLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

    JLabel textLabel = new JLabel(text, SwingConstants.CENTER);
    textLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
    textLabel.setForeground(active ? GREEN : new Color(107, 114, 128));
    textLabel.setAlignmentX(CENTER_ALIGNMENT);
    textLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

    java.awt.event.MouseAdapter clickAction = new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent e) {
            if (action != null) {
                action.run();
            }
        }
    };

    item.addMouseListener(clickAction);
    topBar.addMouseListener(clickAction);
    iconLabel.addMouseListener(clickAction);
    textLabel.addMouseListener(clickAction);

    item.add(topBar);
    item.add(iconLabel);
    item.add(textLabel);

    return item;
}

    private JButton createFloatingAddButton() {
    JButton button = new JButton() {
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(GREEN);
            g2.fillOval(0, 0, getWidth(), getHeight());

            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(4));
            g2.drawOval(2, 2, getWidth() - 5, getHeight() - 5);

            g2.dispose();

            super.paintComponent(g);
        }

        @Override
        protected void paintBorder(Graphics g) {
            // no default square border
        }

        @Override
        public boolean contains(int x, int y) {
            int radius = getWidth() / 2;
            int centerX = getWidth() / 2;
            int centerY = getHeight() / 2;

            return Math.pow(x - centerX, 2) + Math.pow(y - centerY, 2)
                    <= Math.pow(radius, 2);
        }
    };

    button.setIcon(loadIcon("/images/add.png", 32, 32));
    button.setOpaque(false);
    button.setContentAreaFilled(false);
    button.setBorderPainted(false);
    button.setFocusPainted(false);
    button.setCursor(new Cursor(Cursor.HAND_CURSOR));

    button.addActionListener(e -> {
        AddTaskFrame addTaskFrame = new AddTaskFrame(this);
        addTaskFrame.setVisible(true);
    });

    return button;
}
    
    public void refreshDashboard() {
    loadDashboardData();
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
    
    private static class ScrollableContentPanel extends JPanel implements javax.swing.Scrollable {

    @Override
    public Dimension getPreferredScrollableViewportSize() {
        return getPreferredSize();
    }

    @Override
    public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction) {
        return 16;
    }

    @Override
    public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction) {
        return 80;
    }

    @Override
    public boolean getScrollableTracksViewportWidth() {
        return true;
    }

    @Override
    public boolean getScrollableTracksViewportHeight() {
        return false;
    }
}
    private static class RoundedProgressBar extends JProgressBar {

    public RoundedProgressBar() {
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int arc = height;

        // Background
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, width, height, arc, arc);

        // Border
        g2.setColor(new Color(220, 220, 220));
        g2.drawRoundRect(0, 0, width - 1, height - 1, arc, arc);

        // Progress fill
        int range = getMaximum() - getMinimum();
        int value = getValue() - getMinimum();

        int progressWidth = 0;
        if (range > 0) {
            progressWidth = (int) ((double) value / range * width);
        }

        if (progressWidth > 0) {
            g2.setColor(getForeground());
            g2.fillRoundRect(0, 0, progressWidth, height, arc, arc);
        }

        g2.dispose();
    }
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

            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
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