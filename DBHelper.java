package campusnav;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// this class handles everything related to MySQL
public class DBHelper {

    // ---- change these 3 things according to your own MySQL Workbench setup ----
    static final String URL = "jdbc:mysql://localhost:3306/campusnav_db";
    static final String USER = "root";
    static final String PASSWORD = "root123";
    // -----------------------------------------------------------------------

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // ---------------- intra-campus (buildings / departments) ----------------

    public static void saveBuilding(String name) {
        String sql = "INSERT IGNORE INTO buildings (name) VALUES (?)";
        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error saving building: " + e.getMessage());
        }
    }

    public static void savePath(String from, String to, int distance) {
        String sql = "INSERT INTO paths (from_building, to_building, distance) VALUES (?, ?, ?)";
        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, from);
            ps.setString(2, to);
            ps.setInt(3, distance);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error saving path: " + e.getMessage());
        }
    }

    public static void saveSearch(String from, String to) {
        String sql = "INSERT INTO search_history (source, destination) VALUES (?, ?)";
        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, from);
            ps.setString(2, to);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error saving search: " + e.getMessage());
        }
    }

    public static List<String> loadBuildings() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT name FROM buildings";
        try (Connection con = connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            System.out.println("Error loading buildings: " + e.getMessage());
        }
        return list;
    }

    public static List<Object[]> loadPaths() {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT from_building, to_building, distance FROM paths";
        try (Connection con = connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Object[]{
                        rs.getString("from_building"),
                        rs.getString("to_building"),
                        rs.getInt("distance")
                });
            }
        } catch (SQLException e) {
            System.out.println("Error loading paths: " + e.getMessage());
        }
        return list;
    }

    // ---------------- inter-campus (campus to campus, supports multiple named roads) ----------------

    public static void saveCampus(String name) {
        String sql = "INSERT IGNORE INTO campuses (name) VALUES (?)";
        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error saving campus: " + e.getMessage());
        }
    }

    public static void saveCampusPath(String from, String to, int distance, String routeName) {
        String sql = "INSERT INTO campus_paths (from_campus, to_campus, distance, route_name) VALUES (?, ?, ?, ?)";
        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, from);
            ps.setString(2, to);
            ps.setInt(3, distance);
            ps.setString(4, routeName);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error saving campus path: " + e.getMessage());
        }
    }

    public static List<String> loadCampuses() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT name FROM campuses";
        try (Connection con = connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            System.out.println("Error loading campuses: " + e.getMessage());
        }
        return list;
    }

    // each row is [from, to, distance, routeName]
    public static List<Object[]> loadCampusPaths() {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT from_campus, to_campus, distance, route_name FROM campus_paths";
        try (Connection con = connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Object[]{
                        rs.getString("from_campus"),
                        rs.getString("to_campus"),
                        rs.getInt("distance"),
                        rs.getString("route_name")
                });
            }
        } catch (SQLException e) {
            System.out.println("Error loading campus paths: " + e.getMessage());
        }
        return list;
    }
}