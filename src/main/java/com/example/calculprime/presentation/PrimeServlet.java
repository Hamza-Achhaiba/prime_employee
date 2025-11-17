package com.example.calculprime.presentation;

import java.io.IOException;

import java.time.LocalDate;
import java.time.Period;

import com.example.calculprime.dao.EmployeeDAO;
import com.example.calculprime.metier.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/prime")
public class PrimeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EmployeeDAO employeeDAO = new EmployeeDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("idEmp");
        if (idParam == null || idParam.trim().isEmpty()) {
            request.setAttribute("error", "Employee ID is required");
            request.getRequestDispatcher("/WEB-INF/jsp/result.jsp").forward(request, response);
            return;
        }
        int id = Integer.parseInt(idParam);
        System.out.println("[PrimeServlet] Received idEmp=" + id);
        Employee employee = employeeDAO.getEmployeeById(id);

        if (employee != null) {
            // Calculate years of service
            java.sql.Date hireDate = employee.getDate_emb();
            if (hireDate == null) {
                System.out.println("[PrimeServlet] Employee date_emb is null for id=" + id);
                request.setAttribute("error", "Employee hire date is missing in database");
                request.getRequestDispatcher("result.jsp").forward(request, response);
                return;
            }
            LocalDate hireLocalDate = hireDate.toLocalDate();
            LocalDate now = LocalDate.now();
            Period period = Period.between(hireLocalDate, now);
            int yearsOfService = period.getYears();

            // Calculate prime amount (example formula)
            double salary = employee.getSalaire();
            double prime = yearsOfService * salary * 0.01;

            // Compute full name and final salary (salaire final = salaire + prime)
            String fullName = (employee.getPrenom() != null ? employee.getPrenom().trim() : "")
                    + (employee.getNom() != null && !employee.getNom().trim().isEmpty() ? " " + employee.getNom().trim() : "");
            double finalSalary = salary + prime;

            // Set attributes for JSP
            request.setAttribute("employee", employee);
            request.setAttribute("prime", prime);
            request.setAttribute("yearsOfService", yearsOfService); // Add years of service to request
            request.setAttribute("fullName", fullName);
            request.setAttribute("finalSalary", finalSalary);
        } else {
            System.out.println("[PrimeServlet] Employee not found for id=" + id);
            request.setAttribute("error", "Employee not found");
        }

        // Forward to result.jsp
        request.getRequestDispatcher("/WEB-INF/jsp/result.jsp").forward(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}