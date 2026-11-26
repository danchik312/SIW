
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ApartmentDAO {

    public void addApartment(int id, String buildingId,
                             int number, int floor,
                             double area, double rent,
                             boolean occupied) throws SQLException {

        String sql = """
                INSERT INTO APARTMENTS
                (ID, BUILDING_ID, APARTMENT_NUMBER,
                 FLOOR, AREA, MONTHLY_RENT, IS_OCCUPIED)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.setString(2, buildingId);
            stmt.setInt(3, number);
            stmt.setInt(4, floor);
            stmt.setDouble(5, area);
            stmt.setDouble(6, rent);
            stmt.setBoolean(7, occupied);

            stmt.executeUpdate();

            System.out.println("Apartment " + id + " added!");
        }
    }

    public void seedData() throws SQLException {

        String checkSql = "SELECT COUNT(*) FROM APARTMENTS";

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(checkSql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("Apartments already exist.");
                return;
            }
        }

        addApartment(1, "B001", 101, 1, 45.5, 25000, true);
        addApartment(2, "B001", 102, 1, 60.0, 32000, false);
        addApartment(3, "B002", 201, 2, 75.5, 40000, true);
        addApartment(4, "B002", 202, 2, 55.0, 30000, false);
        addApartment(5, "B003", 301, 3, 90.0, 50000, false);
    }

    public void showApartments() throws SQLException {

        String sql = "SELECT * FROM APARTMENTS ORDER BY AREA";

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n APARTMENTS FROM DATABASE");

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("ID")
                                + ", Building: " + rs.getString("BUILDING_ID")
                                + ", Number: " + rs.getInt("APARTMENT_NUMBER")
                                + ", Floor: " + rs.getInt("FLOOR")
                                + ", Area: " + rs.getDouble("AREA")
                                + ", Rent: " + rs.getBigDecimal("MONTHLY_RENT")
                                + ", Occupied: " + rs.getBoolean("IS_OCCUPIED")
                );
            }
        }
    }

    public void updateRent(int id, double newRent) throws SQLException {
        String sql = "UPDATE APARTMENTS SET MONTHLY_RENT = ? WHERE ID = ?";

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, newRent);
            stmt.setInt(2, id);

            int rows = stmt.executeUpdate();

            System.out.println("Updated apartments: " + rows);
        }
    }


    public void deleteApartment(int id) throws SQLException {
        String sql = "DELETE FROM APARTMENTS WHERE ID = ?";

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();

            System.out.println("Deleted apartments: " + rows);
        }
    }

    public void showStatistics() throws SQLException {

        String sql = """
            SELECT COUNT(*) AS total,
                   SUM(MONTHLY_RENT) AS sum_rent,
                   AVG(MONTHLY_RENT) AS avg_rent,
                   MIN(MONTHLY_RENT) AS min_rent,
                   MAX(MONTHLY_RENT) AS max_rent
            FROM APARTMENTS
            """;

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                System.out.println("\n--- APARTMENT STATISTICS ---");
                System.out.println("COUNT: " + rs.getInt("total"));
                System.out.println("SUM: " + rs.getBigDecimal("sum_rent"));
                System.out.println("AVG: " + rs.getBigDecimal("avg_rent"));
                System.out.println("MIN: " + rs.getBigDecimal("min_rent"));
                System.out.println("MAX: " + rs.getBigDecimal("max_rent"));
            }
        }
    }



}
