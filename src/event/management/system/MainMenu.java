
package event.management.system;

/**
 *
 * @author Mcxvi
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class MainMenu extends JFrame {

    private final JButton eventButton, attendeeButton, venueButton;

    public MainMenu() {
        setTitle("Event Management System");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center window
        setLayout(new BorderLayout(15, 15));

        // Setting background color for the main frame
        getContentPane().setBackground(new Color(20, 20, 30));

        // Main panel with dark background
        JPanel mainPanel = new JPanel(new GridLayout(3, 1, 15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(30, 30, 50));

        // Creating a futuristic font
        Font futuristicFont = new Font("Segoe UI", Font.BOLD, 16);

        // Buttons for each section with modern design
        eventButton = new JButton("Event Planning");
        attendeeButton = new JButton("Attendee Registration");
        venueButton = new JButton("Venue Management");

        // Setting font and colors
        eventButton.setFont(futuristicFont);
        attendeeButton.setFont(futuristicFont);
        venueButton.setFont(futuristicFont);

        eventButton.setForeground(Color.WHITE);
        attendeeButton.setForeground(Color.WHITE);
        venueButton.setForeground(Color.WHITE);

        // Set the background to a neon-like color
        eventButton.setBackground(new Color(45, 85, 255));
        attendeeButton.setBackground(new Color(110, 45, 255));
        venueButton.setBackground(new Color(45, 255, 200));

        // Adding rounded corners and hover effect
        eventButton.setBorder(BorderFactory.createLineBorder(new Color(45, 85, 255), 2, true));
        attendeeButton.setBorder(BorderFactory.createLineBorder(new Color(110, 45, 255), 2, true));
        venueButton.setBorder(BorderFactory.createLineBorder(new Color(45, 255, 200), 2, true));

        // Setting custom hover effect
        eventButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                eventButton.setBackground(new Color(65, 105, 255));
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                eventButton.setBackground(new Color(45, 85, 255));
            }
        });

        attendeeButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                attendeeButton.setBackground(new Color(130, 65, 255));
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                attendeeButton.setBackground(new Color(110, 45, 255));
            }
        });

        venueButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                venueButton.setBackground(new Color(65, 255, 220));
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                venueButton.setBackground(new Color(45, 255, 200));
            }
        });

        // Adding action listeners to open new windows
        eventButton.addActionListener(this::openEventPlanning);
        attendeeButton.addActionListener(this::openAttendeeRegistration);
        venueButton.addActionListener(this::openVenueManager);

        // Adding buttons to the main panel
        mainPanel.add(eventButton);
        mainPanel.add(attendeeButton);
        mainPanel.add(venueButton);

        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Open the Event Planning window
    public void openEventPlanning(ActionEvent e) {
        EventPlanning eventWindow = new EventPlanning();
        eventWindow.setVisible(true);
    }

    // Open the Attendee Registration window
    public void openAttendeeRegistration(ActionEvent e) {
        AttendeeRegistration attendeeWindow = new AttendeeRegistration();
        attendeeWindow.setVisible(true);
    }

    // Open the Venue Management window
    public void openVenueManager(ActionEvent e) {
        VenueManager venueWindow = new VenueManager();
        venueWindow.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainMenu::new);
    }
}

// Sample EventPlanning class

    


// Sample AttendeeRegistration class



// Sample VenueManagement class


