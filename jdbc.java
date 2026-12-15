import java.sql.*;

public class jdbc {
    static final String URL = "jdbc:mysql://localhost:3306/school";
    static final String USER = "root";
    static final String PASSWORD = "root";

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = con.createStatement()) {

            System.out.println("Connected successfully!");

            // 1. Create table
            st.executeUpdate("CREATE TABLE IF NOT EXISTS student ("
                    + "id INT PRIMARY KEY, "
                    + "name VARCHAR(50), "
                    + "marks INT)");

            // 2. Insert rows (PreparedStatement is safer than string concatenation)
            String insertSql = "INSERT INTO student VALUES (?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(insertSql)) {
                ps.setInt(1, 1); ps.setString(2, "Vivaan"); ps.setInt(3, 92);
                ps.executeUpdate();

                ps.setInt(1, 2); ps.setString(2, "Arjun"); ps.setInt(3, 85);
                ps.executeUpdate();
            } catch (SQLIntegrityConstraintViolationException e) {
                System.out.println("Rows already exist, skipping insert.");
            }

            // 3. Update
            st.executeUpdate("UPDATE student SET marks = 95 WHERE id = 1");

            // 4. Delete
            st.executeUpdate("DELETE FROM student WHERE id = 2");

            // 5. Select and display
            ResultSet rs = st.executeQuery("SELECT * FROM student");
            System.out.println("ID\tName\tMarks");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + "\t"
                        + rs.getString("name") + "\t"
                        + rs.getInt("marks"));
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}