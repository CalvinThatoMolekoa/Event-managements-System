/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package event.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;
import javax.swing.SwingUtilities;

public class VenueManager extends JFrame {

    public JTextField venueNameField, venueAddressField, venueCapacityField, venueAvailabilityField;
    public JTextArea displayArea;
    public JButton addButton, viewButton, updateButton, deleteButton, backButton;

    // MySQL Database Credentials
    private final String dbUrl = "jdbc:mysql://127.0.0.1:3306/eventms?zeroDateTimeBehavior=CONVERT_TO_NULL";
    private final String dbUsername = "root";
    private final String dbPassword = "Savagersa@26";

    public VenueManager() {
        setTitle("Venue Management");
        setSize(700, 500);
        setLocationRelativeTo(null); // Center the window
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        // Setting background color for the frame
        getContentPane().setBackground(new Color(20, 20, 30));

        // Input fields for venue data with modern styling
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBackground(new Color(30, 30, 50));

        Font futuristicFont = new Font("Segoe UI", Font.BOLD, 16);
        JLabel nameLabel = new JLabel("Venue Name:");
        JLabel addressLabel = new JLabel("Address:");
        JLabel capacityLabel = new JLabel("Capacity:");
        JLabel availabilityLabel = new JLabel("Availability (Yes/No):");

        // Styling the labels
        nameLabel.setForeground(Color.WHITE);
        addressLabel.setForeground(Color.WHITE);
        capacityLabel.setForeground(Color.WHITE);
        availabilityLabel.setForeground(Color.WHITE);

        nameLabel.setFont(futuristicFont);
        addressLabel.setFont(futuristicFont);
        capacityLabel.setFont(futuristicFont);
        availabilityLabel.setFont(futuristicFont);

        // Input fields
        venueNameField = new JTextField(20);
        venueAddressField = new JTextField(20);
        venueCapacityField = new JTextField(20);
        venueAvailabilityField = new JTextField(20);

        // Adding components to input panel
        inputPanel.add(nameLabel);
        inputPanel.add(venueNameField);
        inputPanel.add(addressLabel);
        inputPanel.add(venueAddressField);
        inputPanel.add(capacityLabel);
        inputPanel.add(venueCapacityField);
        inputPanel.add(availabilityLabel);
        inputPanel.add(venueAvailabilityField);

        // Buttons for CRUD operations
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(30, 30, 50));

        addButton = new JButton("Add Venue");
        viewButton = new JButton("View Venues");
        updateButton = new JButton("Update Venue");
        deleteButton = new JButton("Delete Venue");
        backButton = new JButton("Back");

        // Apply consistent style to buttons
        styleButton(addButton, new Color(45, 85, 255));
        styleButton(viewButton, new Color(110, 45, 255));
        styleButton(updateButton, new Color(45, 255, 200));
        styleButton(deleteButton, new Color(255, 85, 85));
        styleButton(backButton, new Color(255, 165, 0));

        // Add buttons to button panel
        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(backButton);

        // Display area for viewing data
        displayArea = new JTextArea(10, 40);
        displayArea.setEditable(false);
        displayArea.setBackground(new Color(45, 45, 65));
        displayArea.setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        // Adding components to the JFrame
        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        // Button actions
        addButton.addActionListener(this::addVenue);
        viewButton.addActionListener(this::viewVenues);
        updateButton.addActionListener(this::updateVenue);
        deleteButton.addActionListener(this::deleteVenue);
        backButton.addActionListener(e -> {
            this.dispose(); // Close current window
            SwingUtilities.invokeLater(MainMenu::new); // Navigate back to MainMenu
        });

        setVisible(true);
    }

    // Apply consistent style to buttons
    private void styleButton(JButton button, Color color) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setBorder(BorderFactory.createLineBorder(color.darker(), 2, true));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.brighter());
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });
    }

    // Method to add a venue to the database (Create operation)
    public void addVenue(ActionEvent e) {
        String name = venueNameField.getText();
        String address = venueAddressField.getText();
        String capacity = venueCapacityField.getText();
        String availability = venueAvailabilityField.getText();

        String query = "INSERT INTO venues (name, address, capacity, availability) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);
            stmt.setString(2, address);
            stmt.setInt(3, Integer.parseInt(capacity));
            stmt.setString(4, availability);

            int rowsInserted = stmt.executeUpdate();
            if (rowsInserted > 0) {
                displayArea.setText("Venue added successfully!");
                clearFields();
            }

        } catch (SQLException ex) {
            displayArea.setText("Error adding venue: " + ex.getMessage());
        }
    }

    // Method to view all venues from the database (Read operation)
    public void viewVenues(ActionEvent e) {
        String query = "SELECT * FROM venues";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            displayArea.setText("");
            while (rs.next()) {
                String venueDetails = "ID: " + rs.getInt("id") +
                        ", Name: " + rs.getString("name") +
                        ", Address: " + rs.getString("address") +
                        ", Capacity: " + rs.getInt("capacity") +
                        ", Availability: " + rs.getString("availability") + "\n";
                displayArea.append(venueDetails);
            }

        } catch (SQLException ex) {
            displayArea.setText("Error retrieving venues: " + ex.getMessage());
        }
    }

    // Method to update a venue in the database (Update operation)
    public void updateVenue(ActionEvent e) {
        String name = venueNameField.getText();
        String address = venueAddressField.getText();
        String capacity = venueCapacityField.getText();
        String availability = venueAvailabilityField.getText();

        String query = "UPDATE venues SET address = ?, capacity = ?, availability = ? WHERE name = ?";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, address);
            stmt.setInt(2, Integer.parseInt(capacity));
            stmt.setString(3, availability);
            stmt.setString(4, name);

            int rowsUpdated = stmt.executeUpdate();
            if (rowsUpdated > 0) {
                displayArea.setText("Venue updated successfully!");
                clearFields();
            } else {
                displayArea.setText("Venue not found.");
            }

        } catch (SQLException ex) {
            displayArea.setText("Error updating venue: " + ex.getMessage());
        }
    }

    // Method to delete a venue from the database (Delete operation)
    public void deleteVenue(ActionEvent e) {
        String name = venueNameField.getText();

        String query = "DELETE FROM venues WHERE name = ?";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);

            int rowsDeleted = stmt.executeUpdate();
            if (rowsDeleted > 0) {
                displayArea.setText("Venue deleted successfully!");
                clearFields();
            } else {
                displayArea.setText("Venue not found.");
            }

        } catch (SQLException ex) {
            displayArea.setText("Error deleting venue: " + ex.getMessage());
        }
    }

    // Clear input fields
    public void clearFields() {
        venueNameField.setText("");
        venueAddressField.setText("");
        venueCapacityField.setText("");
        venueAvailabilityField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(VenueManager::new);
    }
}
