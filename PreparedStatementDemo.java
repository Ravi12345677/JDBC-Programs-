import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class PreparedStatementDemo {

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

            // ================= INSERT OPERATION =================
            String insertQuery = "INSERT INTO details(id, name, age) VALUES (?, ?, ?)";

            PreparedStatement psInsert = con.prepareStatement(insertQuery);

            psInsert.setInt(1, 101);
            psInsert.setString(2, "Ravi");
            psInsert.setInt(3, 20);

            int insertResult = psInsert.executeUpdate();
            System.out.println(insertResult + " Record Inserted Successfully!");

            // ================= UPDATE OPERATION =================
            String updateQuery = "UPDATE details SET age = ? WHERE id = ?";

            PreparedStatement psUpdate = con.prepareStatement(updateQuery);

            psUpdate.setInt(1, 21);
            psUpdate.setInt(2, 101);

            int updateResult = psUpdate.executeUpdate();
            System.out.println(updateResult + " Record Updated Successfully!");

            // Close Resources
            psInsert.close();
            psUpdate.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}