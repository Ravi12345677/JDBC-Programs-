import java.sql.*;

public class JDBCCRUD {

    public static void main(String[] args) {

        Connection con = null;

        try {

            // 1. Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Create Connection
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/employee",
                    "root",
                    "Ravi@9696"
            );

            System.out.println("Database Connected Successfully");

            // ==========================================
            // TRANSACTION MANAGEMENT
            // ==========================================
            con.setAutoCommit(false);

            // ==========================================
            // INSERT OPERATION
            // ==========================================

            String insertQuery =
                    "INSERT INTO details(id, name, address) VALUES(?,?,?)";

            PreparedStatement psInsert =
                    con.prepareStatement(insertQuery);

            psInsert.setInt(1, 105);
            psInsert.setString(2, "Aman");
            psInsert.setString(3, "Delhi");

            int insertResult = psInsert.executeUpdate();

            if (insertResult > 0) {
                System.out.println("Data Inserted Successfully");
            }

            // ==========================================
            // UPDATE OPERATION
            // ==========================================

            String updateQuery =
                    "UPDATE details SET address=? WHERE id=?";

            PreparedStatement psUpdate =
                    con.prepareStatement(updateQuery);

            psUpdate.setString(1, "Lucknow");
            psUpdate.setInt(2, 102);

            int updateResult = psUpdate.executeUpdate();

            if (updateResult > 0) {
                System.out.println("Data Updated Successfully");
            }

            // ==========================================
            // CALLABLE STATEMENT
            // ==========================================
            // Stored Procedure:
            // CREATE PROCEDURE getEmployee()
            // BEGIN
            //     SELECT * FROM details;
            // END

            CallableStatement cs =
                    con.prepareCall("{call getEmployee()}");

            ResultSet rs = cs.executeQuery();

            System.out.println("\nEmployee Records:");

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String address = rs.getString("address");

                System.out.println(
                        id + " " + name + " " + address
                );
            }

            // ==========================================
            // DELETE OPERATION
            // ==========================================

            String deleteQuery =
                    "DELETE FROM details WHERE id=?";

            PreparedStatement psDelete =
                    con.prepareStatement(deleteQuery);

            psDelete.setInt(1, 101);

            int deleteResult =
                    psDelete.executeUpdate();

            if (deleteResult > 0) {
                System.out.println("\nData Deleted Successfully");
            }

            // ==========================================
            // COMMIT TRANSACTION
            // ==========================================
            con.commit();

            System.out.println("\nTransaction Committed");

            // ==========================================
            // CLOSE CONNECTION
            // ==========================================
            con.close();

            System.out.println("Connection Closed");

        } catch (Exception e) {

            try {
                if (con != null) {
                    con.rollback();
                    System.out.println("Transaction Rolled Back");
                }
            } catch (SQLException ex) {
                System.out.println(ex);
            }

            System.out.println(e);
        }
    }
}