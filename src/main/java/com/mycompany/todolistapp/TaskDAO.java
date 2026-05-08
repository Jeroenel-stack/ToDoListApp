package com.mycompany.todolistapp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {

    public int getTaskCountByStatus(String status) {
    String sql = "SELECT COUNT(*) FROM tasks WHERE status = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, status);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            return rs.getInt(1);
        }

    } catch (Exception e) {
        System.out.println("Count error: " + e.getMessage());
    }

    return 0;
}

public int getTaskCountByStatusAndFilter(String status, String filter) {
    String sql;

    if ("This Week".equals(filter)) {
        sql = """
              SELECT COUNT(*) 
              FROM tasks 
              WHERE status = ?
              AND YEARWEEK(due_date, 1) = YEARWEEK(CURDATE(), 1)
              """;
    } else if ("This Month".equals(filter)) {
        sql = """
              SELECT COUNT(*) 
              FROM tasks 
              WHERE status = ?
              AND YEAR(due_date) = YEAR(CURDATE())
              AND MONTH(due_date) = MONTH(CURDATE())
              """;
    } else {
        sql = """
              SELECT COUNT(*) 
              FROM tasks 
              WHERE status = ?
              """;
    }

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, status);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            return rs.getInt(1);
        }

    } catch (Exception e) {
        System.out.println("Filtered count error: " + e.getMessage());
    }

    return 0;
}

    public int getCompletedTodayCount() {
        String sql = """
                     SELECT COUNT(*) 
                     FROM tasks 
                     WHERE status = 'COMPLETED' 
                     AND DATE(updated_at) = CURDATE()
                     """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            System.out.println("Completed today error: " + e.getMessage());
        }

        return 0;
    }

    public int getDueNext24HoursCount() {
        String sql = """
                     SELECT COUNT(*) 
                     FROM tasks 
                     WHERE due_date BETWEEN CURDATE() AND DATE_ADD(CURDATE(), INTERVAL 1 DAY)
                     AND status = 'PENDING'
                     """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            System.out.println("Due next 24 hours error: " + e.getMessage());
        }

        return 0;
    }
    public List<String[]> getAllTasks() {
    List<String[]> tasks = new ArrayList<>();

    String sql = """
                 SELECT title, description, due_date, priority, status
                 FROM tasks
                 ORDER BY created_at DESC
                 """;

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            tasks.add(new String[]{
                rs.getString("title"),
                rs.getString("description"),
                rs.getString("due_date"),
                rs.getString("priority"),
                rs.getString("status")
            });
        }

    } catch (Exception e) {
        System.out.println("Load all tasks error: " + e.getMessage());
    }

    return tasks;
}

    public List<String[]> getTodayTasks() {
        List<String[]> tasks = new ArrayList<>();

        String sql = """
             SELECT title, description, due_date, priority, status 
             FROM tasks 
             ORDER BY created_at DESC 
             LIMIT 6
             """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                tasks.add(new String[]{
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getString("due_date"),
                    rs.getString("priority"),
                    rs.getString("status")
                });
            }

        } catch (Exception e) {
            System.out.println("Load tasks error: " + e.getMessage());
        }

        return tasks;
    }

    public List<String[]> getRecentActivities() {
        List<String[]> activities = new ArrayList<>();

        String sql = """
                     SELECT activity_text, TIME_FORMAT(activity_time, '%h:%i %p') AS time_text
                     FROM activity_logs
                     ORDER BY activity_time DESC
                     LIMIT 3
                     """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                activities.add(new String[]{
                    rs.getString("activity_text"),
                    rs.getString("time_text")
                });
            }

        } catch (Exception e) {
            System.out.println("Load activity error: " + e.getMessage());
        }

        return activities;
    }

    public boolean addTask(String title, String description, String dueDate, String priority) {
        String sql = """
                     INSERT INTO tasks (title, description, due_date, priority, status)
                     VALUES (?, ?, ?, ?, 'PENDING')
                     """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, title);
            stmt.setString(2, description);
            stmt.setString(3, dueDate);
            stmt.setString(4, priority);

            boolean success = stmt.executeUpdate() > 0;

            if (success) {
                addActivityLog("New task " + title + " added");
            }

            return success;

        } catch (Exception e) {
            System.out.println("Add task error: " + e.getMessage());
            return false;
        }
    }

    private void addActivityLog(String activityText) {
        String sql = "INSERT INTO activity_logs (activity_text) VALUES (?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, activityText);
            stmt.executeUpdate();

        } catch (Exception e) {
            System.out.println("Activity log error: " + e.getMessage());
        }
    }
}