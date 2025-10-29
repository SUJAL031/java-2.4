// Part B: CRUD Operations on Product Table Using JDBC
// Objective: Perform Create, Read, Update, Delete with transaction handling

import java.sql.*;
import java.util.*;

public class ProductCRUD {
    static final String URL = "jdbc:mysql://db4free.net:3306/your_dbname"; // Replace
    static final String USER = "your_username";
    static final String PASS = "your_password";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            con.setAutoCommit(false); // Manual transaction control
            boolean exit = false;

            while (!exit) {
                System.out.println("\n===== Product Management Menu =====");
                System.out.println("1. Insert Product");
                System.out.println("2. View Products");
                System.out.println("3. Update Product");
                System.out.println("4. Delete Product");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        insertProduct(con, sc);
                        break;
                    case 2:
                        viewProducts(con);
                        break;
                    case 3:
                        updateProduct(con, sc);
                        break;
                    case 4:
                        deleteProduct(con, sc);
                        break;
                    case 5:
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        sc.close();
    }

    // Create
    private static void insertProduct(Connection con, Scanner sc) {
        try {
            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Price: ");
            double price = sc.nextDouble();
            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();

            String query = "INSERT INTO Product VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, price);
            ps.setInt(4, qty);

            ps.executeUpdate();
            con.commit();
            System.out.println("✅ Product inserted successfully!");
        } catch (Exception e) {
            try { con.rollback(); } catch (SQLException se) {}
            e.printStackTrace();
        }
    }

    // Read
    private static void viewProducts(Connection con) {
        try {
            String query = "SELECT * FROM Product";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\nProduct Table Data:");
            System.out.println("---------------------------------");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("ProductID") +
                                   " | Name: " + rs.getString("ProductName") +
                                   " | Price: " + rs.getDouble("Price") +
                                   " | Quantity: " + rs.getInt("Quantity"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update
    private static void updateProduct(Connection con, Scanner sc) {
        try {
            System.out.print("Enter Product ID to update: ");
            int id = sc.nextInt();
            System.out.print("Enter new price: ");
            double price = sc.nextDouble();

            String query = "UPDATE Product SET Price=? WHERE ProductID=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setDouble(1, price);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                con.commit();
                System.out.println("✅ Product updated successfully!");
            } else {
                System.out.println("❌ Product not found!");
            }
        } catch (Exception e) {
            try { con.rollback(); } catch (SQLException se) {}
            e.printStackTrace();
        }
    }

    // Delete
    private static void deleteProduct(Connection con, Scanner sc) {
        try {
            System.out.print("Enter Product ID to delete: ");
            int id = sc.nextInt();

            String query = "DELETE FROM Product WHERE ProductID=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                con.commit();
                System.out.println("✅ Product deleted successfully!");
            } else {
                System.out.println("❌ Product not found!");
            }
        } catch (Exception e) {
            try { con.rollback(); } catch (SQLException se) {}
            e.printStackTrace();
        }
    }
}
