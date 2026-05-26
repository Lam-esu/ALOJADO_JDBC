package com.example.studentrecords;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/studentdb";
    private static final String USER = "lamuelalojado";
    private static final String PASSWORD = "lamuel123";

    @SuppressWarnings({"UseSpecificCatch", "CallToPrintStackTrace"})
    public static Connection connect() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}