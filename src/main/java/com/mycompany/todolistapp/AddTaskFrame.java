package com.mycompany.todolistapp;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Insets;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;

public class AddTaskFrame extends JFrame {

    private final int FRAME_WIDTH = 430;
    private final int FRAME_HEIGHT = 790;

    private final Color BG = new Color(236, 248, 238);
    private final Color WHITE = Color.WHITE;
    private final Color GREEN = new Color(34, 197, 94);
    private final Color GREEN_DARK = new Color(5, 92, 76);
    private final Color TEXT = new Color(17, 24, 39);
    private final Color MUTED = new Color(107, 114, 128);
    private final Color BORDER = new Color(209, 250, 229);
    private final Color LIGHT_BORDER = new Color(229, 231, 235);

    private JTextField txtTitle;
    private JTextField txtDueDate;
    private JTextArea txtNotes;
    private JComboBox<String> cmbPriority;
    private JLabel lblPriorityDot;
    private JLabel lblCharCount;

    private DashboardFrame dashboardFrame;

    public AddTaskFrame(DashboardFrame dashboardFrame) {
        this.dashboardFrame = dashboardFrame;

        setTitle("To-Do List System - Add Task");
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initUI();
    }

    private void initUI() {
        JPanel content = new JPanel(null);
        content.setBackground(BG);
        content.setPreferredSize(new Dimension(FRAME_WIDTH, 1080));

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(BG);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        setContentPane(scrollPane);

        // Back button
        JButton btnBack = createCircleBackButton();
        btnBack.setBounds(22, 24, 54, 54);
        btnBack.addActionListener(e -> dispose());
        content.add(btnBack);

        // Title
        JLabel lblTitle = new JLabel("Add New Task");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 34));
        lblTitle.setForeground(TEXT);
        lblTitle.setBounds(28, 98, 320, 50);
        content.add(lblTitle);

        JLabel lblSubtitle = new JLabel("Create a task to stay organized and on track.");
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblSubtitle.setForeground(MUTED);
        lblSubtitle.setBounds(28, 148, 330, 28);
        content.add(lblSubtitle);

        // Task title card
        RoundedPanel cardTitle = createCard(20, 210, 370, 150);
        content.add(cardTitle);

        JLabel lblTaskTitle = createCardLabel("Task Title");
        lblTaskTitle.setBounds(24, 22, 150, 30);
        cardTitle.add(lblTaskTitle);

        RoundedPanel titleFieldPanel = createInputPanel(24, 68, 322, 54, new Color(187, 247, 208));
        cardTitle.add(titleFieldPanel);

        txtTitle = new JTextField();
        txtTitle.setBounds(16, 10, 290, 34);
        txtTitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtTitle.setForeground(TEXT);
        txtTitle.setBorder(null);
        txtTitle.setOpaque(false);
        txtTitle.setToolTipText("e.g., Finish math assignment");
        titleFieldPanel.add(txtTitle);

        // Due date card
        RoundedPanel cardDate = createCard(20, 385, 370, 150);
        content.add(cardDate);

        JLabel lblDueDate = createCardLabel("Due Date");
        lblDueDate.setBounds(24, 22, 150, 30);
        cardDate.add(lblDueDate);

        RoundedPanel dueFieldPanel = createInputPanel(24, 68, 322, 54, LIGHT_BORDER);
        cardDate.add(dueFieldPanel);

        txtDueDate = new JTextField();
        txtDueDate.setBounds(16, 10, 250, 34);
        txtDueDate.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtDueDate.setForeground(TEXT);
        txtDueDate.setBorder(null);
        txtDueDate.setOpaque(false);
        txtDueDate.setToolTipText("YYYY-MM-DD");
        dueFieldPanel.add(txtDueDate);
        txtDueDate.setEditable(false);
txtDueDate.setCursor(new Cursor(Cursor.HAND_CURSOR));

txtDueDate.addMouseListener(new java.awt.event.MouseAdapter() {
    @Override
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        showDatePicker();
    }
});

        JLabel lblCalendar = new JLabel();
        lblCalendar.setIcon(loadIcon("/images/calendar.png", 24, 24));
        lblCalendar.setBounds(280, 14, 24, 24);
        lblCalendar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        lblCalendar.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            showDatePicker();
    }
});

dueFieldPanel.add(lblCalendar);

        // Priority card
        RoundedPanel cardPriority = createCard(20, 560, 370, 150);
        content.add(cardPriority);

        JLabel lblPriority = createCardLabel("Priority");
        lblPriority.setBounds(24, 22, 150, 30);
        cardPriority.add(lblPriority);

        RoundedPanel priorityFieldPanel = createInputPanel(24, 68, 322, 54, LIGHT_BORDER);
        cardPriority.add(priorityFieldPanel);

        lblPriorityDot = new JLabel("●");
        lblPriorityDot.setForeground(new Color(234, 179, 8));
        lblPriorityDot.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblPriorityDot.setBounds(20, 8, 26, 36);
        priorityFieldPanel.add(lblPriorityDot);

        cmbPriority = new JComboBox<>(new String[]{"MEDIUM", "HIGH", "LOW"});
        cmbPriority.setBounds(58, 10, 230, 34);
        cmbPriority.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        cmbPriority.setForeground(TEXT);
        cmbPriority.setBackground(WHITE);
        cmbPriority.setBorder(null);
        priorityFieldPanel.add(cmbPriority);

        cmbPriority.addActionListener(e -> updatePriorityDot());

        // Notes card
        RoundedPanel cardNotes = createCard(20, 735, 370, 220);
        content.add(cardNotes);

        JLabel lblNotes = new JLabel("Notes ");
        lblNotes.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblNotes.setForeground(TEXT);
        lblNotes.setBounds(24, 22, 70, 30);
        cardNotes.add(lblNotes);

        JLabel lblOptional = new JLabel("(Optional)");
        lblOptional.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblOptional.setForeground(MUTED);
        lblOptional.setBounds(95, 22, 100, 30);
        cardNotes.add(lblOptional);

        RoundedPanel notesPanel = createInputPanel(24, 68, 322, 140, LIGHT_BORDER);
        cardNotes.add(notesPanel);

        txtNotes = new JTextArea();
        txtNotes.setLineWrap(true);
        txtNotes.setWrapStyleWord(true);
        txtNotes.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtNotes.setForeground(TEXT);
        txtNotes.setOpaque(false);
        txtNotes.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        txtNotes.setToolTipText("Add any details or notes...");
        txtNotes.setMargin(new Insets(8, 8, 8, 8));

        JScrollPane notesScroll = new JScrollPane(txtNotes);
        notesScroll.setBorder(null);
        notesScroll.setOpaque(false);
        notesScroll.getViewport().setOpaque(false);
        notesScroll.setBounds(4, 4, 314, 110);
        notesPanel.add(notesScroll);

        lblCharCount = new JLabel("0/200");
        lblCharCount.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblCharCount.setForeground(MUTED);
        lblCharCount.setBounds(262, 110, 50, 22);
        notesPanel.add(lblCharCount);

        txtNotes.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                updateCharCount();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateCharCount();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateCharCount();
            }
        });
        

        // Add task button
        RoundedButton btnAddTask = new RoundedButton("Add Task", 38, GREEN);
        btnAddTask.setFont(new Font("Segoe UI", Font.BOLD, 22));
        btnAddTask.setForeground(Color.WHITE);
        btnAddTask.setIcon(loadIcon("/images/add.png", 28, 28));
        btnAddTask.setHorizontalTextPosition(SwingConstants.RIGHT);
        btnAddTask.setIconTextGap(14);
        btnAddTask.setBounds(20, 985, 370, 70);
        btnAddTask.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAddTask.setFocusPainted(false);
        btnAddTask.setBorderPainted(false);
        btnAddTask.setContentAreaFilled(false);
        btnAddTask.addActionListener(e -> saveTask());
        content.add(btnAddTask);

        updatePriorityDot();
        updateCharCount();
    }

    private RoundedPanel createCard(int x, int y, int width, int height) {
        RoundedPanel panel = new RoundedPanel(26, WHITE);
        panel.setLayout(null);
        panel.setBounds(x, y, width, height);
        return panel;
    }
    private void showDatePicker() {
    SpinnerDateModel model = new SpinnerDateModel(
            new Date(),
            null,
            null,
            java.util.Calendar.DAY_OF_MONTH
    );

    JSpinner dateSpinner = new JSpinner(model);
    dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd"));
    dateSpinner.setFont(new Font("Segoe UI", Font.PLAIN, 15));

    int result = JOptionPane.showConfirmDialog(
            this,
            dateSpinner,
            "Select Due Date",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
    );

    if (result == JOptionPane.OK_OPTION) {
        Date selectedDate = (Date) dateSpinner.getValue();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        txtDueDate.setText(formatter.format(selectedDate));
    }
}

    private RoundedPanel createInputPanel(int x, int y, int width, int height, Color borderColor) {
        RoundedPanel panel = new RoundedPanel(18, WHITE, borderColor);
        panel.setLayout(null);
        panel.setBounds(x, y, width, height);
        return panel;
    }

    private JLabel createCardLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT);
        return label;
    }

    private JButton createCircleBackButton() {
        JButton button = new JButton("←") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(WHITE);
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }

            @Override
            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(220, 252, 231));
                g2.setStroke(new BasicStroke(1));
                g2.drawOval(0, 0, getWidth() - 1, getHeight() - 1);
                g2.dispose();
            }

            @Override
            public boolean contains(int x, int y) {
                int radius = getWidth() / 2;
                int centerX = getWidth() / 2;
                int centerY = getHeight() / 2;
                return Math.pow(x - centerX, 2) + Math.pow(y - centerY, 2) <= Math.pow(radius, 2);
            }
        };

        button.setFont(new Font("Segoe UI", Font.BOLD, 24));
        button.setForeground(TEXT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void updatePriorityDot() {
        String selected = cmbPriority.getSelectedItem().toString();

        if ("HIGH".equalsIgnoreCase(selected)) {
            lblPriorityDot.setForeground(new Color(239, 68, 68));
        } else if ("MEDIUM".equalsIgnoreCase(selected)) {
            lblPriorityDot.setForeground(new Color(234, 179, 8));
        } else {
            lblPriorityDot.setForeground(new Color(34, 197, 94));
        }
    }

    private void updateCharCount() {
        String text = txtNotes.getText();

        if (text.length() > 200) {
            txtNotes.setText(text.substring(0, 200));
        }

        lblCharCount.setText(txtNotes.getText().length() + "/200");
    }

    private void saveTask() {
        String title = txtTitle.getText().trim();
        String dueDate = txtDueDate.getText().trim();
        String priority = cmbPriority.getSelectedItem().toString();
        String notes = txtNotes.getText().trim();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a task title.");
            return;
        }

        if (dueDate.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a due date.");
            return;
        }

        if (!dueDate.matches("\\d{4}-\\d{2}-\\d{2}")) {
            JOptionPane.showMessageDialog(this, "Due date must be in YYYY-MM-DD format.");
            return;
        }

        TaskDAO taskDAO = new TaskDAO();
        boolean success = taskDAO.addTask(title, notes, dueDate, priority);

        if (success) {
            JOptionPane.showMessageDialog(this, "Task added successfully!");

            if (dashboardFrame != null) {
                dashboardFrame.refreshDashboard();
            }

            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add task.");
        }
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
        private final Color bgColor;
        private final Color borderColor;

        public RoundedPanel(int radius, Color bgColor) {
            this(radius, bgColor, new Color(0, 0, 0, 0));
        }

        public RoundedPanel(int radius, Color bgColor, Color borderColor) {
            this.radius = radius;
            this.bgColor = bgColor;
            this.borderColor = borderColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

            if (borderColor.getAlpha() > 0) {
                g2.setColor(borderColor);
                g2.setStroke(new BasicStroke(1.2f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            }

            g2.dispose();
            super.paintComponent(g);
        }
    }

    private static class RoundedButton extends JButton {
        private final int radius;
        private final Color bg;

        public RoundedButton(String text, int radius, Color bg) {
            super(text);
            this.radius = radius;
            this.bg = bg;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(bg);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

            g2.dispose();
            super.paintComponent(g);
        }

        @Override
        protected void paintBorder(Graphics g) {
            // no border
        }
    }
}