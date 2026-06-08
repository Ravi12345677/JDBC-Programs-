import java.sql.*;

public class Jdbcconnectiuon {

    public static void main(String[] args) {

        try {

            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/rk",
                "root",
                "Ravi@9696"
            );

            // Create Statement
            Statement stmt = con.createStatement();

            // Execute Query
            ResultSet rs = stmt.executeQuery(
                "SELECT name, `password` FROM ravi"
            );

            // Print Heading
            System.out.println("name\tpassword");

            // Print Records
            while(rs.next()) {

                System.out.println(
                    rs.getString("name") + "\t" +
                    rs.getString("password")
                );
            }

            // Close Connection
            con.close();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}