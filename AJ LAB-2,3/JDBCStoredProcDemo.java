import java.sql.*;

public class JDBCStoredProcDemo {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/companydb";
        String user = "javauser";
        String password = "javapass"; // Replace with your MySQL password

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to Database
            Connection conn = DriverManager.getConnection(url, user, password);

            System.out.println("Database connected.");

            // Call insert_employee procedure
            CallableStatement insertStmt = conn.prepareCall("{call insert_employee(?, ?, ?)}");

            insertStmt.setInt(1, 101);
            insertStmt.setString(2, "John Doe");
            insertStmt.setDouble(3, 55000.00);

            insertStmt.execute();

            System.out.println("Record inserted successfully.");

            // Call get_salary_by_id procedure
            CallableStatement getSalaryStmt = conn.prepareCall("{call get_salary_by_id(?, ?)}");

            getSalaryStmt.setInt(1, 101);
            getSalaryStmt.registerOutParameter(2, Types.DECIMAL);

            getSalaryStmt.execute();

            double salary = getSalaryStmt.getDouble(2);

            System.out.println("Salary for Employee ID 101 is: " + salary);

            // Close resources
            insertStmt.close();
            getSalaryStmt.close();
            conn.close();

            System.out.println("Connection closed.");

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
