// Part A: Connecting to MySQL and Fetching Data from a Table
// Objective: Retrieve data from 'Employee' table using JDBC

import java.sql.*;

public class FetchEmployeeData {
    public static void main(String[] args) {
        String url = "jdbc:mysql://db4free.net:3306/your_dbname"; // Replace with your DB URL
        String user = "your_username";                            // Replace with your username
        String pass = "your_password";                            // Replace with your password

        try {
            // 1. Establish connection
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("✅ Connected to database successfully!");

            // 2. Create statement
            Statement st = con.createStatement();

            // 3. Execute query
            String query = "SELECT EmpID, Name, Salary FROM Employee";
            ResultSet rs = st.executeQuery(query);

            // 4. Display data
            System.out.println("\nEmployee Table Data:");
            System.out.println("---------------------------------");
            while (rs.next()) {
                int id = rs.getInt("EmpID");
                String name = rs.getString("Name");
                double salary = rs.getDouble("Salary");
                System.out.println("ID: " + id + " | Name: " + name + " | Salary: " + salary);
            }

            // 5. Close connection
            rs.close();
            st.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
