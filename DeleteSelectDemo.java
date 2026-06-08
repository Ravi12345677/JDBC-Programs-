import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DeleteSelectDemo {

    public static void main(String[] args) {

        try {
            // 1. Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb",
                "root",
                "Ravi@9696"
            );

            System.out.println("Database Connected Successfully!");

            // =============== DELETE OPERATION ===============
            String deleteQuery = "DELETE FROM details WHERE id = ?";

            PreparedStatement psDelete = con.prepareStatement(deleteQuery);
            psDelete.setInt(1, 101);

            int deleteResult = psDelete.executeUpdate();
            System.out.println(deleteResult + " Record Deleted Successfully!");

            // =============== SELECT OPERATION ===============
            String selectQuery = "SELECT * FROM details";

            PreparedStatement psSelect = con.prepareStatement(selectQuery);
            ResultSet rs = psSelect.executeQuery();

            System.out.println("\nStudent Records:");

            while (rs.next()) {
                System.out.println(
                    "ID: " + rs.getInt("id") +
                    ", Name: " + rs.getString("name") +
                    ", Age: " + rs.getInt("age")
                );
            }

            // Close Resources
            rs.close();
            psDelete.close();
            psSelect.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}