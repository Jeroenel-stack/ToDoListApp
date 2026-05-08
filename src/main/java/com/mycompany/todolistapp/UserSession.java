package com.mycompany.todolistapp;

public class UserSession {

    public static int userId;
    public static String firstName;
    public static String lastName;
    public static String username;
    public static String email;
    public static int age;
    public static String photoPath;

    public static void clear() {
        userId = 0;
        firstName = null;
        lastName = null;
        username = null;
        email = null;
        age = 0;
        photoPath = null;
    }
}