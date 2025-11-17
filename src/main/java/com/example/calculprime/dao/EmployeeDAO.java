package com.example.calculprime.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.example.calculprime.metier.Employee;


public class EmployeeDAO {
    // Include serverTimezone and disable SSL for local development; adjust as needed.
    private static final String URL = "jdbc:mysql://localhost:3306/g_employ?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    static {
        try {
            // Ensure the MySQL driver is loaded (helps older environments)
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("[EmployeeDAO] MySQL JDBC driver loaded");
        } catch (ClassNotFoundException e) {
            System.err.println("[EmployeeDAO] MySQL JDBC driver not found: " + e.getMessage());
        }
    }

    public Employee getEmployeeById(int id) {
        Employee employee = null;
        String query = "SELECT * FROM employes WHERE id = ?";

        System.out.println("[EmployeeDAO] getEmployeeById called with id=" + id);
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            System.out.println("[EmployeeDAO] Connected to DB: " + URL);
            try {
                String catalog = conn.getCatalog();
                System.out.println("[EmployeeDAO] Connection catalog/schema: " + catalog);
            } catch (Exception e) {
                System.out.println("[EmployeeDAO] Could not fetch catalog: " + e.getMessage());
            }

            // Check table existence and row count for debugging
            try (Statement s = conn.createStatement()) {
                System.out.println("[EmployeeDAO] Checking for table 'employes'...");
                ResultSet rsTables = s.executeQuery("SHOW TABLES LIKE 'employes'");
                if (rsTables.next()) {
                    System.out.println("[EmployeeDAO] Table 'employes' exists.");
                    try (ResultSet rsCount = s.executeQuery("SELECT COUNT(*) AS cnt FROM employes")) {
                        if (rsCount.next()) {
                            System.out.println("[EmployeeDAO] employes row count = " + rsCount.getInt("cnt"));
                        }
                    }
                } else {
                    System.out.println("[EmployeeDAO] Table 'employes' does NOT exist in this schema.");
                }
            } catch (SQLException e) {
                System.err.println("[EmployeeDAO] Error when checking table existence: " + e.getMessage());
            }

            stmt.setInt(1, id);
            System.out.println("[EmployeeDAO] Executing query: SELECT * FROM employes WHERE id = " + id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println("[EmployeeDAO] Employee found in database.");
                employee = new Employee();
                employee.setId(rs.getInt("id"));
                employee.setNom(rs.getString("nom"));
                employee.setPrenom(rs.getString("prenom"));
                employee.setDate_emb(rs.getDate("date_emb"));
                employee.setSalaire(rs.getDouble("salaire"));
            } else {
                System.out.println("[EmployeeDAO] No employee with id=" + id + " found.");
            }

        } catch (SQLException e) {
            System.err.println("[EmployeeDAO] SQL Exception while fetching employee: " + e.getMessage());
            e.printStackTrace();
        }

        return employee;
    }
}