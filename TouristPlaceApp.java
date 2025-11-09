package src.com.tourist.controller;


import src.com.tourist.model.Place;
import src.com.tourist.service.PlaceService;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class TouristPlaceApp extends JFrame {

    private PlaceService service = new PlaceService();
    private List<Place> wishlist = new ArrayList<>();

    // Components
    private JTextArea displayArea;

    public TouristPlaceApp() {
        setTitle("🏞 Tourist Place Management System");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Title label
        JLabel titleLabel = new JLabel("Tourist Place Management", JLabel.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 102, 102));
        add(titleLabel, BorderLayout.NORTH);

        // Tabs
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.PLAIN, 14));

        // Add Place Panel
        JPanel addPlacePanel = createAddPlacePanel();
        tabbedPane.addTab("➕ Add Place", addPlacePanel);

        // View All Places Panel
        JPanel viewPanel = createViewPanel();
        tabbedPane.addTab("📋 View All", viewPanel);

        // Search Panel
        JPanel searchPanel = createSearchPanel();
        tabbedPane.addTab("🔍 Search", searchPanel);

        // Wishlist Panel
        JPanel wishlistPanel = createWishlistPanel();
        tabbedPane.addTab("❤️ Wishlist", wishlistPanel);

        add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel createAddPlacePanel() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        JTextField nameField = new JTextField();
        JTextField stateField = new JTextField();
        JTextField categoryField = new JTextField();

        JButton addButton = new JButton("Add Place");
        addButton.setBackground(new Color(0, 153, 76));
        addButton.setForeground(Color.WHITE);

        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("State:"));
        panel.add(stateField);
        panel.add(new JLabel("Category:"));
        panel.add(categoryField);
        panel.add(new JLabel(""));
        panel.add(addButton);

        addButton.addActionListener(e -> {
            String name = nameField.getText();
            String state = stateField.getText();
            String category = categoryField.getText();
            if (!name.isEmpty() && !state.isEmpty() && !category.isEmpty()) {
                Place place = new Place(name, state, category);
                service.addPlace(place);
                JOptionPane.showMessageDialog(this, "Place Added Successfully!");
                nameField.setText("");
                stateField.setText("");
                categoryField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private JPanel createViewPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        JButton refreshBtn = new JButton("Refresh List");
        refreshBtn.addActionListener(e -> {
            displayArea.setText("");
            for (Place p : service.getAllPlaces()) {
                displayArea.append(p.toString() + "\n");
            }
        });

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(refreshBtn, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));

        JTextField searchField = new JTextField();
        JButton searchBtn = new JButton("Search by Name");
        JTextArea searchResults = new JTextArea();
        searchResults.setEditable(false);

        searchBtn.addActionListener(e -> {
            searchResults.setText("");
            List<Place> results = service.searchByName(searchField.getText());
            if (results.isEmpty()) {
                searchResults.setText("No places found.");
            } else {
                results.forEach(p -> searchResults.append(p.toString() + "\n"));
            }
        });

        panel.add(new JLabel("Name:"));
        panel.add(searchField);
        panel.add(searchBtn);
        panel.add(new JScrollPane(searchResults));

        return panel;
    }

    private JPanel createWishlistPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea wishlistArea = new JTextArea();
        wishlistArea.setEditable(false);
        JButton refreshBtn = new JButton("View Wishlist");

        refreshBtn.addActionListener(e -> {
            wishlistArea.setText("");
            if (wishlist.isEmpty()) {
                wishlistArea.setText("Wishlist is empty.");
            } else {
                wishlist.forEach(p -> wishlistArea.append(p.toString() + "\n"));
            }
        });

        panel.add(new JScrollPane(wishlistArea), BorderLayout.CENTER);
        panel.add(refreshBtn, BorderLayout.SOUTH);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TouristPlaceApp().setVisible(true));
    }
}
