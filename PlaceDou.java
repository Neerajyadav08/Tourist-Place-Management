package src.com.tourist.Dou;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import src.com.tourist.model.Place;

public class PlaceDou {

    // Database configuration
    private static final String URL = "jdbc:mysql://localhost:3306/devdatabase";
    private static final String USER = "root";
    private static final String PASS = "0512";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load MySQL driver
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        }
    }

    /** Establish a database connection */
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    /** Insert a new place into the database */
    public void insertPlace(Place place) throws SQLException {
        String sql = "INSERT INTO places (name, state, category) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, place.getName());
            ps.setString(2, place.getState());
            ps.setString(3, place.getCategory());
            ps.executeUpdate();
        }
    }

    /** Retrieve all places from the database */
    public List<Place> getAllPlaces() throws SQLException {
        List<Place> places = new ArrayList<>();
        String sql = "SELECT * FROM places";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                places.add(mapResultSetToPlace(rs));
            }
        }
        return places;
    }

    /** Delete a place by ID */
    public boolean deletePlaceById(int id) throws SQLException {
        String sql = "DELETE FROM places WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    /** Get places filtered by category */
    public List<Place> getPlacesByCategory(String category) throws SQLException {
        List<Place> list = new ArrayList<>();
        String sql = "SELECT * FROM places WHERE category = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, category);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToPlace(rs));
                }
            }
        }
        return list;
    }

    /** Search places by name keyword */
    public List<Place> searchByName(String keyword) throws SQLException {
        List<Place> places = new ArrayList<>();
        String sql = "SELECT * FROM places WHERE name LIKE ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    places.add(mapResultSetToPlace(rs));
                }
            }
        }
        return places;
    }

    /** Filter places by state */
    public List<Place> filterByState(String state) throws SQLException {
        List<Place> places = new ArrayList<>();
        String sql = "SELECT * FROM places WHERE state = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, state);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    places.add(mapResultSetToPlace(rs));
                }
            }
        }
        return places;
    }

    /** Get recently added places */
    public List<Place> getRecentlyAddedPlaces(int limit) throws SQLException {
        List<Place> places = new ArrayList<>();
        String sql = "SELECT * FROM places ORDER BY id DESC LIMIT ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    places.add(mapResultSetToPlace(rs));
                }
            }
        }
        return places;
    }

    /** Helper method to map ResultSet to Place object */
    private Place mapResultSetToPlace(ResultSet rs) throws SQLException {
        return new Place(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("state"),
            rs.getString("category")
        );
    }

	public List<Place> getPlaceById(int id) {
		// TODO Auto-generated method stub
		return getPlaceById(id);
	}
}
