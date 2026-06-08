import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JDBCCRUDDemo {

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
            psInsert.setInt(1, 6);
            psInsert.setString(2, "Ravi kumar");
            psInsert.setInt(3, 20);

            int insertResult = psInsert.executeUpdate();
            System.out.println(insertResult + " Record Inserted Successfully!");

            // ================= UPDATE OPERATION =================
            String updateQuery = "UPDATE details SET age = ? WHERE id = ?";

            PreparedStatement psUpdate = con.prepareStatement(updateQuery);
            psUpdate.setInt(1, 27);
            psUpdate.setInt(2, 4);

            int updateResult = psUpdate.executeUpdate();
            System.out.println(updateResult + " Record Updated Successfully!");

            // ================= DELETE OPERATION =================
            String deleteQuery = "DELETE FROM details WHERE id = ?";

            PreparedStatement psDelete = con.prepareStatement(deleteQuery);
            psDelete.setInt(1, 5);

            int deleteResult = psDelete.executeUpdate();
            System.out.println(deleteResult + " Record Deleted Successfully!");

            // Close Resources
            psInsert.close();
            psUpdate.close();
            psDelete.close();
            con.close();

            System.out.println("Connection Closed.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}