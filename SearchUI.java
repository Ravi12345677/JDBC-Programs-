import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SearchUI extends JFrame implements ActionListener {

    JLabel lblTitle, lblId, lblName, lblCourse, lblMarks;

    JTextField txtId, txtName, txtCourse, txtMarks;

    JButton btnSearch;

    Connection con;

    public SearchUI() {

        setTitle("Student Search System");
        setSize(700, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(230, 240, 255));

        lblTitle = new JLabel("Student Search System");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitle.setForeground(Color.BLUE);
        lblTitle.setBounds(180, 30, 400, 40);
        add(lblTitle);

        
        lblId = new JLabel("Enter Student ID:");
        lblId.setFont(new Font("Arial", Font.BOLD, 18));
        lblId.setBounds(150, 120, 180, 30);
        add(lblId);

        txtId = new JTextField();
        txtId.setFont(new Font("Arial", Font.PLAIN, 16));
        txtId.setBounds(340, 120, 180, 35);
        add(txtId);


        btnSearch = new JButton("Search");
        btnSearch.setBounds(270, 190, 140, 40);
        btnSearch.setFont(new Font("Arial", Font.BOLD, 16));
        btnSearch.setBackground(new Color(0, 120, 215));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.addActionListener(this);
        add(btnSearch);


        lblName = new JLabel("Name:");
        lblName.setFont(new Font("Arial", Font.BOLD, 18));
        lblName.setBounds(150, 280, 100, 30);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(340, 280, 200, 35);
        txtName.setEditable(false);
        add(txtName);

        lblCourse = new JLabel("Course:");
        lblCourse.setFont(new Font("Arial", Font.BOLD, 18));
        lblCourse.setBounds(150, 330, 100, 30);
        add(lblCourse);

        txtCourse = new JTextField();
        txtCourse.setBounds(340, 330, 200, 35);
        txtCourse.setEditable(false);
        add(txtCourse);


        lblMarks = new JLabel("Marks:");
        lblMarks.setFont(new Font("Arial", Font.BOLD, 18));
        lblMarks.setBounds(150, 380, 100, 30);
        add(lblMarks);

        txtMarks = new JTextField();
        txtMarks.setBounds(340, 380, 200, 35);
        txtMarks.setEditable(false);
        add(txtMarks);

        connectDB();

        setVisible(true);
    }

    public void connectDB() {

        try {

            
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb",
                "root",
                "Ravi@9696"
            );

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Database Connection Error\n" + e);

        }
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnSearch) {

            try {

                int id = Integer.parseInt(txtId.getText());

                String sql = "SELECT * FROM students WHERE id=?";

                PreparedStatement pst =
                        con.prepareStatement(sql);

                pst.setInt(1, id);

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {

                    txtName.setText(rs.getString("name"));
                    txtCourse.setText(rs.getString("course"));
                    txtMarks.setText(
                            String.valueOf(rs.getInt("marks")));

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Record Not Found");

                    txtName.setText("");
                    txtCourse.setText("");
                    txtMarks.setText("");
                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Error\n" + ex);

            }
        }
    }
    public static void main(String[] args) {
        new SearchUI();
    }
}
