
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Database {

    private static final String URL =
            "jdbc:h2:file:./db/buildingdb;AUTO_SERVER=TRUE";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(
                URL, USER, PASSWORD
        );
    }

    public static void createTable() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS APARTMENTS (
                    ID INT PRIMARY KEY,
                    BUILDING_ID VARCHAR(20),
                    APARTMENT_NUMBER INT NOT NULL,
                    FLOOR INT,
                    AREA DOUBLE,
                    MONTHLY_RENT DECIMAL(10, 2),
                    IS_OCCUPIED BOOLEAN
                )
                """;

        try (Connection conn = connect();
             PreparedStatement stmt =
                     conn.prepareStatement(sql)) {

            stmt.executeUpdate();
            System.out.println("APARTMENTS table created!");
        }
    }
}
