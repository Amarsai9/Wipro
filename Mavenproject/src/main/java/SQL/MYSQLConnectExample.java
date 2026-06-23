package SQL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class MYSQLConnectExample {

    public static void main(String[] args) {

        // ✅ Correct DB (you created this)
        String url = "jdbc:mysql://localhost:3306/ITCdatabase";
        String user = "root";
        String password = "Amarsai@9"; // use your real password

        try {
            // ✅ Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // ✅ Establish connection
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to database successfully!");

            // ✅ Create statement
            Statement stmt = conn.createStatement();

            // ✅ Execute query
            ResultSet rs = stmt.executeQuery("SELECT * FROM Persons");

            // ✅ Process result
            while (rs.next()) {

                int id = rs.getInt("PersonID");
                String firstName = rs.getString("FirstName");
                String lastName = rs.getString("LastName");
                int age = rs.getInt("Age");
                String city = rs.getString("City");
                String email = rs.getString("Email");

                System.out.println(
                        id + " | " +
                        firstName + " | " +
                        lastName + " | " +
                        age + " | " +
                        city + " | " +
                        email
                );
            }

            // ✅ Close connection
            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("❌ Error:");
            e.printStackTrace();
        }
    }
}