package db;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;

public class JdbcConnection {
    private static Connection con = null;

    public static Connection getConnection() {
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String uname = "postgres";
        String pass = "admin";

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e);
        }

        if (con == null) {
            try {
                con = DriverManager.getConnection(url, uname, pass);
            } catch (SQLException e) {
                System.out.println(e);
            }
        }

        return con;
    }
}
