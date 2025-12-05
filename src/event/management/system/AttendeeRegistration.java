/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package event.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;

//import java.awt.event.ActionEvent;

public class AttendeeRegistration extends JFrame {

    public JTextField attendeeNameField, attendeeEmailField, attendeePhoneField, eventSelectionField;
    public JTextArea displayArea;
    public JButton registerButton, viewButton, updateButton, deleteButton, backButton;

    // MySQL Database Credentials
    private final String dbUrl = "jdbc:mysql://127.0.0.1:3306/eventms?zeroDateTimeBehavior=CONVERT_TO_NULL";
    private final String dbUsername = "root";
    private final String dbPassword = "Savagersa@26";

    public AttendeeRegistration() {
        setTitle("Attendee Registration");
        setSize(700, 500);
        setLocationRelativeTo(null); // Center the window
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        // Setting background color for the frame
        getContentPane().setBackground(new Color(20, 20, 30));

        // Input fields for attendee data with modern styling
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBackground(new Color(30, 30, 50));

        Font futuristicFont = new Font("Segoe UI", Font.BOLD, 16);
        JLabel nameLabel = new JLabel("Attendee Name:");
        JLabel emailLabel = new JLabel("Email:");
        JLabel phoneLabel = new JLabel("Phone Number:");
        JLabel eventLabel = new JLabel("Event Selection:");

        // Styling the labels
        nameLabel.setForeground(Color.WHITE);
        emailLabel.setForeground(Color.WHITE);
        phoneLabel.setForeground(Color.WHITE);
        eventLabel.setForeground(Color.WHITE);

        nameLabel.setFont(futuristicFont);
        emailLabel.setFont(futuristicFont);
        phoneLabel.setFont(futuristicFont);
        eventLabel.setFont(futuristicFont);

        // Input fields
        attendeeNameField = new JTextField(20);
        attendeeEmailField = new JTextField(20);
        attendeePhoneField = new JTextField(20);
        eventSelectionField = new JTextField(20);

        // Adding components to input panel
        inputPanel.add(nameLabel);
        inputPanel.add(attendeeNameField);
        inputPanel.add(emailLabel);
        inputPanel.add(attendeeEmailField);
        inputPanel.add(phoneLabel);
        inputPanel.add(attendeePhoneField);
        inputPanel.add(eventLabel);
        inputPanel.add(eventSelectionField);

        // Buttons for CRUD operations
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(30, 30, 50));

        registerButton = new JButton("Register Attendee");
        viewButton = new JButton("View Attendees");
        updateButton = new JButton("Update Attendee");
        deleteButton = new JButton("Delete Attendee");
        backButton = new JButton("Back");

        // Apply consistent style to buttons
        styleButton(registerButton, new Color(45, 85, 255));
        styleButton(viewButton, new Color(110, 45, 255));
        styleButton(updateButton, new Color(45, 255, 200));
        styleButton(deleteButton, new Color(255, 85, 85));
        styleButton(backButton, new Color(255, 165, 0));

        // Add buttons to button panel
        buttonPanel.add(registerButton);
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
        registerButton.addActionListener(this::registerAttendee);
        viewButton.addActionListener(this::viewAttendees);
        updateButton.addActionListener(this::updateAttendee);
        deleteButton.addActionListener(this::deleteAttendee);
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

    // Method to register an attendee to the database (Create operation)
    public void registerAttendee(ActionEvent e) {
        String name = attendeeNameField.getText();
        String email = attendeeEmailField.getText();
        String phone = attendeePhoneField.getText();
        String event = eventSelectionField.getText();

        String query = "INSERT INTO attendees (name, email, phone, event) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, phone);
            stmt.setString(4, event);

            int rowsInserted = stmt.executeUpdate();
            if (rowsInserted > 0) {
                displayArea.setText("Attendee registered successfully!");
                clearFields();
            }

        } catch (SQLException ex) {
            displayArea.setText("Error registering attendee: " + ex.getMessage());
        }
    }

    // Method to view all attendees from the database (Read operation)
    public void viewAttendees(ActionEvent e) {
        String query = "SELECT * FROM attendees";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            displayArea.setText("");
            while (rs.next()) {
                String attendeeDetails = "ID: " + rs.getInt("id") +
                        ", Name: " + rs.getString("name") +
                        ", Email: " + rs.getString("email") +
                        ", Phone: " + rs.getString("phone") +
                        ", Event: " + rs.getString("event") + "\n";
                displayArea.append(attendeeDetails);
            }

        } catch (SQLException ex) {
            displayArea.setText("Error retrieving attendees: " + ex.getMessage());
        }
    }

    // Method to update an attendee in the database (Update operation)
    public void updateAttendee(ActionEvent e) {
        String name = attendeeNameField.getText();
        String email = attendeeEmailField.getText();
        String phone = attendeePhoneField.getText();
        String event = eventSelectionField.getText();

        String query = "UPDATE attendees SET email = ?, phone = ?, event = ? WHERE name = ?";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, email);
            stmt.setString(2, phone);
            stmt.setString(3, event);
            stmt.setString(4, name);

            int rowsUpdated = stmt.executeUpdate();
            if (rowsUpdated > 0) {
                displayArea.setText("Attendee updated successfully!");
                clearFields();
            } else {
                displayArea.setText("Attendee not found.");
            }

        } catch (SQLException ex) {
            displayArea.setText("Error updating attendee: " + ex.getMessage());
        }
    }

    // Method to delete an attendee from the database (Delete operation)
    public void deleteAttendee(ActionEvent e) {
        String name = attendeeNameField.getText();

        String query = "DELETE FROM attendees WHERE name = ?";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);

            int rowsDeleted = stmt.executeUpdate();
            if (rowsDeleted > 0) {
                displayArea.setText("Attendee deleted successfully!");
                clearFields();
            } else {
                displayArea.setText("Attendee not found.");
            }

        } catch (SQLException ex) {
            displayArea.setText("Error deleting attendee: " + ex.getMessage());
        }
    }

    // Clear input fields
    private void clearFields() {
        attendeeNameField.setText("");
        attendeeEmailField.setText("");
        attendeePhoneField.setText("");
        eventSelectionField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AttendeeRegistration::new);
    }
}
