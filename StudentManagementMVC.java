// Part C: Student Management Application Using JDBC and MVC Architecture

import java.sql.*;
import java.util.*;

// ===== Model Layer =====
class Student {
    int studentID;
    String name;
    String department;
    double marks;

    Student(int studentID, String name, String department, double marks) {
        this.studentID = studentID;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }
}

// ===== Controller Layer =====
class StudentDAO {
    private final String URL = "jdbc:mysql://db4free.net:3306/your_dbname"; // Replace
    private final String USER = "your_username";
    private final String PASS = "your_password";

    Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Insert Student
    void addStudent(Student s) {
        String query = "INSERT INTO Student VALUES (?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, s.studentID);
            ps.setString(2, s.name);
            ps.setString(3, s.department);
            ps.setDouble(4, s.marks);
            ps.executeUpdate();
            System.out.println("✅ Student added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View All Students
    void viewStudents() {
        String query = "SELECT * FROM Student";
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            System.out.println("\n===== Student Records =====");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("StudentID") +
                                   " | Name: " + rs.getString("Name") +
                                   " | Dept: " + rs.getString("Department") +
                                   " | Marks: " + rs.getDouble("Marks"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Student Marks
    void updateStudent(int id, double newMarks) {
        String query = "UPDATE Student SET Marks=? WHERE StudentID=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setDouble(1, newMarks);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("✅ Marks updated successfully!");
            else
                System.out.println("❌ Student not found!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Student
    void deleteStudent(int id) {
        String query = "DELETE FROM Student WHERE StudentID=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("✅ Student deleted successfully!");
            else
                System.out.println("❌ Student not found!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

// ===== View Layer =====
public class StudentManagementMVC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n===== Student Management Menu =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();
                    dao.addStudent(new Student(id, name, dept, marks));
                    break;
                case 2:
                    dao.viewStudents();
                    break;
                case 3:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();
                    System.out.print("Enter New Marks: ");
                    marks = sc.nextDouble();
                    dao.updateStudent(id, marks);
                    break;
                case 4:
                    System.out.print("Enter ID to delete: ");
                    id = sc.nextInt();
                    dao.deleteStudent(id);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
