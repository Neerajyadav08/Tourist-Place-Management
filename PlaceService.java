package src.com.tourist.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import src.com.tourist.Dou.PlaceDou;
import src.com.tourist.model.Place;

public class PlaceService {
    private PlaceDou dao = new PlaceDou();

    public void addPlace(Place place) {
        try {
            dao.insertPlace(place);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public List<Place> getAllPlaces() {
        try {
            return dao.getAllPlaces();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return List.of();
        }
    }

    public List<Place> getPlacesByCategory(String category) {
        try {
            return dao.getPlacesByCategory(category);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return List.of();
        }
    }

    public boolean deletePlace(int id) {
        try {
            return dao.deletePlaceById(id);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public List<Place> searchByName(String keyword) {
        try {
            return dao.searchByName(keyword);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Place> filterByState(String state) {
        try {
            return dao.filterByState(state);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Place> getRecentlyAddedPlaces(int limit) {
        try {
            return dao.getRecentlyAddedPlaces(limit);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Place> getPlaceById(int id) {
        return dao.getPlaceById(id);
    }

    public List<Place> getRecentPlaces(int limit) {
        try {
            return dao.getRecentlyAddedPlaces(limit);
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
