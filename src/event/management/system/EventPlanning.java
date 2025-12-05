/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package event.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;

public class EventPlanning extends JFrame {

    public JTextField eventNameField, eventDateField, eventTimeField, eventDescriptionField, eventOrganizerField;
    public JTextArea displayArea;
    public JButton addButton, viewButton, updateButton, deleteButton, backButton;

    // MySQL Database Credentials
    private final String dbUrl = "jdbc:mysql://127.0.0.1:3306/eventms?zeroDateTimeBehavior=CONVERT_TO_NULL";
    private final String dbUsername = "root";
    private final String dbPassword = "Savagersa@26";

    public EventPlanning() {
        setTitle("Event Planning");
        setSize(700, 500);
        setLocationRelativeTo(null); // Center the window
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        // Setting background color for the frame
        getContentPane().setBackground(new Color(20, 20, 30));

        // Input fields for event data with modern styling
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBackground(new Color(30, 30, 50));

        Font futuristicFont = new Font("Segoe UI", Font.BOLD, 16);
        JLabel nameLabel = new JLabel("Event Name:");
        JLabel dateLabel = new JLabel("Event Date (YYYY-MM-DD):");
        JLabel timeLabel = new JLabel("Event Time (HH:MM:SS):");
        JLabel descriptionLabel = new JLabel("Description:");
        JLabel organizerLabel = new JLabel("Organizer:");

        // Styling the labels
        nameLabel.setForeground(Color.WHITE);
        dateLabel.setForeground(Color.WHITE);
        timeLabel.setForeground(Color.WHITE);
        descriptionLabel.setForeground(Color.WHITE);
        organizerLabel.setForeground(Color.WHITE);

        nameLabel.setFont(futuristicFont);
        dateLabel.setFont(futuristicFont);
        timeLabel.setFont(futuristicFont);
        descriptionLabel.setFont(futuristicFont);
        organizerLabel.setFont(futuristicFont);

        // Input fields
        eventNameField = new JTextField(20);
        eventDateField = new JTextField(20);
        eventTimeField = new JTextField(20);
        eventDescriptionField = new JTextField(20);
        eventOrganizerField = new JTextField(20);

        // Adding components to input panel
        inputPanel.add(nameLabel);
        inputPanel.add(eventNameField);
        inputPanel.add(dateLabel);
        inputPanel.add(eventDateField);
        inputPanel.add(timeLabel);
        inputPanel.add(eventTimeField);
        inputPanel.add(descriptionLabel);
        inputPanel.add(eventDescriptionField);
        inputPanel.add(organizerLabel);
        inputPanel.add(eventOrganizerField);

        // Buttons for CRUD operations
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(30, 30, 50));

        addButton = new JButton("Add Event");
        viewButton = new JButton("View Events");
        updateButton = new JButton("Update Event");
        deleteButton = new JButton("Delete Event");

        styleButton(addButton, new Color(45, 85, 255));
        styleButton(viewButton, new Color(110, 45, 255));
        styleButton(updateButton, new Color(45, 255, 200));
        styleButton(deleteButton, new Color(255, 85, 85));

        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);

        // Back button to navigate back to MainMenu
        backButton = new JButton("Back");
        styleButton(backButton, new Color(255, 165, 0));
        backButton.addActionListener(e -> {
            this.dispose();
             // Go back to MainMenu
             SwingUtilities.invokeLater(MainMenu::new);
        });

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
        addButton.addActionListener(this::addEvent);
        viewButton.addActionListener(this::viewEvents);
        updateButton.addActionListener(this::updateEvent);
        deleteButton.addActionListener(this::deleteEvent);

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

    // Method to add an event to the database (Create operation)
    public void addEvent(ActionEvent e) {
        String eventName = eventNameField.getText();
        String eventDate = eventDateField.getText();
        String eventTime = eventTimeField.getText();
        String description = eventDescriptionField.getText();
        String organizer = eventOrganizerField.getText();

        String query = "INSERT INTO events (event_name, event_date, event_time, description, organizer) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, eventName);
            stmt.setString(2, eventDate);
            stmt.setString(3, eventTime);
            stmt.setString(4, description);
            stmt.setString(5, organizer);

            int rowsInserted = stmt.executeUpdate();
            if (rowsInserted > 0) {
                displayArea.setText("Event added successfully!");
                clearFields();
            }

        } catch (SQLException ex) {
            displayArea.setText("Error adding event: " + ex.getMessage());
        }
    }

    // Method to view all events from the database (Read operation)
    public void viewEvents(ActionEvent e) {
        String query = "SELECT * FROM events";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            displayArea.setText("");
            while (rs.next()) {
                String eventDetails = "ID: " + rs.getInt("id") +
                        ", Name: " + rs.getString("event_name") +
                        ", Date: " + rs.getDate("event_date") +
                        ", Time: " + rs.getTime("event_time") +
                        ", Description: " + rs.getString("description") +
                        ", Organizer: " + rs.getString("organizer") + "\n";
                displayArea.append(eventDetails);
            }

        } catch (SQLException ex) {
            displayArea.setText("Error retrieving events: " + ex.getMessage());
        }
    }

    // Method to update an event in the database (Update operation)
    public void updateEvent(ActionEvent e) {
        String eventName = eventNameField.getText();
        String eventDate = eventDateField.getText();
        String eventTime = eventTimeField.getText();
        String description = eventDescriptionField.getText();
        String organizer = eventOrganizerField.getText();

        String query = "UPDATE events SET event_date = ?, event_time = ?, description = ?, organizer = ? WHERE event_name = ?";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, eventDate);
            stmt.setString(2, eventTime);
            stmt.setString(3, description);
            stmt.setString(4, organizer);
            stmt.setString(5, eventName);

            int rowsUpdated = stmt.executeUpdate();
            if (rowsUpdated > 0) {
                displayArea.setText("Event updated successfully!");
                clearFields();
            } else {
                displayArea.setText("Event not found.");
            }

        } catch (SQLException ex) {
            displayArea.setText("Error updating event: " + ex.getMessage());
        }
    }

    // Method to delete an event from the database (Delete operation)
    public void deleteEvent(ActionEvent e) {
        String eventName = eventNameField.getText();

        String query = "DELETE FROM events WHERE event_name = ?";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, eventName);

            int rowsDeleted = stmt.executeUpdate();
            if (rowsDeleted > 0) {
                displayArea.setText("Event deleted successfully!");
                clearFields();
            } else {
                displayArea.setText("Event not found.");
            }

        } catch (SQLException ex) {
            displayArea.setText("Error deleting event: " + ex.getMessage());
        }
    }

    // Clear input fields
    public void clearFields() {
        eventNameField.setText("");
        eventDateField.setText("");
        eventTimeField.setText("");
        eventDescriptionField.setText("");
        eventOrganizerField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(EventPlanning::new);
    }
}
