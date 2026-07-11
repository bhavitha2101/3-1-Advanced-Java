import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;


public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbcdb";
        String user = "javauser";
        String password = "password";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected Successfully!");
             Statement stmt = con.createStatement();
             String sql = "INSERT INTO student VALUES (1, 'Bhavitha', 'IT', 90)";

            
            int rows = stmt.executeUpdate(sql);

            
            if (rows > 0) {
                System.out.println("Record Inserted Successfully!");
            } else {
                System.out.println("Record Not Inserted!");
            }
             con.close();             
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

