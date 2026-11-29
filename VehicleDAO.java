import java.sql.*;

public class VehicleDAO {

    public void insertVehicle(Vehicle v) {

        String sql = "INSERT INTO vehicles VALUES(?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, v.getVehicleId());
            ps.setString(2, v.getVehicleName());
            ps.setString(3, v.getVehicleType());
            ps.setDouble(4, v.getRentPerDay());
            ps.setString(5, v.getAvailability());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle inserted successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Insert Error: " + e.getMessage());
        }
    }
    public void displayAvailableVehicles() {

        String sql = "SELECT * FROM vehicles WHERE availability = 'Available'";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Vehicle v = createVehicle(rs);

                v.displayDetails();
                System.out.println("--------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Display Error: " + e.getMessage());
        }
    }

    public Vehicle searchVehicle(int id) {

        String sql = "SELECT * FROM vehicles WHERE vehicleId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    Vehicle v = createVehicle(rs);
                    v.displayDetails();
                    return v;
                } else {
                    System.out.println("Vehicle not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Error: " + e.getMessage());
        }

        return null;
    }

    public void rentVehicle(int id) {

        String sql = "UPDATE vehicles SET availability = 'Rented' "
                   + "WHERE vehicleId = ? AND availability = 'Available'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle rented successfully!");
            } else {
                System.out.println("Vehicle not found or already rented!");
            }

        } catch (SQLException e) {
            System.out.println("Rent Error: " + e.getMessage());
        }
    }

    public void displayRentalCharges(int id, int days) {

        String sql = "SELECT * FROM vehicles WHERE vehicleId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Vehicle v = createVehicle(rs);

                    double total = v.calculateRent(days);

                    System.out.println("\n===== RENTAL DETAILS =====");
                    v.displayDetails();
                    System.out.println("Rental Days: " + days);
                    System.out.println("Total Rent: Rs. " + total);
                } else {
                    System.out.println("Vehicle not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Rent Calculation Error: " + e.getMessage());
        }
    }

    public void deleteVehicle(int id) {

        String sql = "DELETE FROM vehicles WHERE vehicleId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle deleted successfully!");
            } else {
                System.out.println("Vehicle not found!");
            }

        } catch (SQLException e) {
            System.out.println("Delete Error: " + e.getMessage());
        }
    }

    private Vehicle createVehicle(ResultSet rs) throws SQLException {

        int id = rs.getInt("vehicleId");
        String name = rs.getString("vehicleName");
        String type = rs.getString("vehicleType");
        double rent = rs.getDouble("rentPerDay");
        String availability = rs.getString("availability");

        if (type.equalsIgnoreCase("Car")) {
            return new Car(id, name, rent, availability);
        }
        else if (type.equalsIgnoreCase("Bike")) {
            return new Bike(id, name, rent, availability);
        }
        else if (type.equalsIgnoreCase("Truck")) {
            return new Truck(id, name, rent, availability);
        }
        else {
            throw new SQLException("Invalid vehicle type: " + type);
        }
    }
}