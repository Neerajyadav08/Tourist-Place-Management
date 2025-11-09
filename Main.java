package com.tourist.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.tourist.model.Place;
import com.tourist.service.PlaceService;

public class Main {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
    PlaceService service = new PlaceService();

    List<Place> wishlist = new ArrayList<>();

    while (true) {
        System.out.println("==== Tourist Place Management ====");
        System.out.println("1. Add Place");
        System.out.println("2. View All Places");
        System.out.println("3. Filter by Category");
        System.out.println("4. Delete Place by ID");
        System.out.println("5. Search Place by Name ");
        System.out.println("6. Filter by State ");
        System.out.println("7. Add to Wishlist ");
        System.out.println("8. View Wishlist ");
        System.out.println("9. Show Recently Added (Last 5) ");
        System.out.println("10. Exit ");
        System.out.print("Choice: ");
        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                System.out.print("Enter Name: ");
                String name = sc.next();
                System.out.print("Enter State: ");
                String state = sc.next();
                System.out.print("Enter Category (Hill/Beach/Heritage): ");
                String category = sc.next();
                Place place = new Place(name, state, category);
                service.addPlace(place);
                System.out.println(" Place Added.");
                break;

            case 2:
                service.getAllPlaces().forEach(System.out::println);
                break;

            case 3:
                System.out.print("Enter Category: ");
                String cat = sc.next();
                service.getPlacesByCategory(cat).forEach(System.out::println);
                break;

            case 4:
                System.out.print("Enter Place ID to delete: ");
                int id = sc.nextInt();
                if (service.deletePlace(id))
                    System.out.println(" Place deleted.");
                else
                    System.out.println(" ID not found.");
                break;

            case 5:
                System.out.print("Enter Name to Search: ");
                String searchName = sc.next();
                List<Place> searchResults = service.searchByName(searchName);
                if (searchResults.isEmpty()) {
                    System.out.println(" No places found.");
                } else {
                    searchResults.forEach(System.out::println);
                }
                break;

            case 6:
                System.out.print("Enter State: ");
                String filterState = sc.next();
                List<Place> stateResults = service.getPlacesByCategory(filterState);
                if (stateResults.isEmpty()) {
                    System.out.println(" No places in this state.");
                } else {
                    stateResults.forEach(System.out::println);
                }
                break;

            case 7:
                System.out.print("Enter Place ID to add to wishlist: ");
                int wid = sc.nextInt();
                Place wishPlace = service.getPlaceById(wid);
                if (wishPlace != null) {
                    wishlist.add(wishPlace);
                    System.out.println(" Added to wishlist.");
                } else {
                    System.out.println(" Place not found.");
                }
                break;

            case 8:
                System.out.println(" Your Wishlist:");
                if (wishlist.isEmpty()) {
                    System.out.println("No places in wishlist.");
                } else {
                    wishlist.forEach(System.out::println);
                }
                break;

            case 9:
                List<Place> recentPlaces = service.getRecentPlaces(5); 
                if (recentPlaces.isEmpty()) {
                    System.out.println("No recent places found.");
                } else {
                    System.out.println(" Recently Added Places:");
                    recentPlaces.forEach(System.out::println);
                }
                break;

            case 10:
                System.out.println(" Exiting system. Bye!");
                return;

            default:
                System.out.println(" Invalid choice.");
        }
    }
}

}

