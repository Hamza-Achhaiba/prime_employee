# TODO List for Employee Prime Calculation App

- [ ] Create Employee.java model class with fields: id, nom, prenom, date_emb, salaire, and getters/setters.
- [ ] Create EmployeeDAO.java for database connection and getEmployeeById method (using MySQL JDBC).
- [ ] Create PrimeServlet.java servlet to handle POST requests: retrieve employee by ID, calculate prime (500 DH per year of experience), set attributes, forward to result.jsp.
- [ ] Update index.jsp to add form action pointing to PrimeServlet and method POST.
- [ ] Create result.jsp to display employee details and calculated prime.
- [ ] Update web.xml to add servlet mapping for PrimeServlet.
- [ ] Build and deploy the app.
- [ ] Test the app by entering an employee ID and verifying the prime calculation.
