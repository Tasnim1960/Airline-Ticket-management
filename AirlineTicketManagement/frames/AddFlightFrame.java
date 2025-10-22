package frames;

import java.lang.*;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import entities.*;
import repositories.*;

public class AddFlightFrame extends JFrame implements ActionListener{

  
    private JButton saveButton, closeButton;
    private JTextField flightIdField, aeroplaneIdField, fromLocationField, toLocationField, dateField, durationField;
    private JLabel l1, l2, l3, l4, l5, l6, l7;

  
    private User user;
    private Flight flight;

    public AddFlightFrame(User user){
        this.user = user;

        this.setTitle("Add New Flight Details");
        this.setLayout(null);
        this.setBackground(Color.WHITE);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create the image to add:
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icons/addPassenger.png"));
        Image image = i1.getImage().getScaledInstance(900, 600, Image.SCALE_SMOOTH);
        ImageIcon imageIcon = new ImageIcon(image);

        // Creating label to add the image
        l1 = new JLabel();
        l1.setBounds(0, 0, 900, 600);
        l1.setLayout(null);

        // Adding image
        l1.setIcon(imageIcon);

        // Column 1: Flight Details
        // Create label to write "Flight Id" text
        l2 = new JLabel("Flight Id:");
        l2.setBounds(50, 100, 100, 30);
        l2.setFont(new Font("Arial", Font.BOLD, 16));
        l2.setForeground(Color.BLACK);
        l1.add(l2);

        // Create a textField for Flight Id
        flightIdField = new JTextField();
        flightIdField.setBounds(200, 100, 200, 30);
        l1.add(flightIdField);

        // Create label to write "Aeroplane Id" text
        l3 = new JLabel("Aeroplane Id:");
        l3.setBounds(50, 150, 120, 30);
        l3.setFont(new Font("Arial", Font.BOLD, 16));
        l3.setForeground(Color.BLACK);
        l1.add(l3);

        // Create a textField for Aeroplane Id
        aeroplaneIdField = new JTextField();
        aeroplaneIdField.setBounds(200, 150, 200, 30);
        l1.add(aeroplaneIdField);

        // Create label to write "From Location" text
        l4 = new JLabel("From Location:");
        l4.setBounds(50, 200, 150, 30);
        l4.setFont(new Font("Arial", Font.BOLD, 16));
        l4.setForeground(Color.BLACK);
        l1.add(l4);

        // Create a textField for From Location
        fromLocationField = new JTextField();
        fromLocationField.setBounds(200, 200, 200, 30);
        l1.add(fromLocationField);

        // Create label to write "To Location" text
        l5 = new JLabel("To Location:");
        l5.setBounds(50, 250, 120, 30);
        l5.setFont(new Font("Arial", Font.BOLD, 16));
        l5.setForeground(Color.BLACK);
        l1.add(l5);

        // Create a textField for To Location
        toLocationField = new JTextField();
        toLocationField.setBounds(200, 250, 200, 30);
        l1.add(toLocationField);

        // Create label to write "Date" text
        l6 = new JLabel("Date:");
        l6.setBounds(450, 100, 100, 30);
        l6.setFont(new Font("Arial", Font.BOLD, 16));
        l6.setForeground(Color.BLACK);
        l1.add(l6);

        // Create a textField for Date
        dateField = new JTextField();
        dateField.setBounds(600, 100, 200, 30);
        l1.add(dateField);

        // Create label to write "Duration" text
        l7 = new JLabel("Duration:");
        l7.setBounds(450, 150, 100, 30);
        l7.setFont(new Font("Arial", Font.BOLD, 16));
        l7.setForeground(Color.BLACK);
        l1.add(l7);

        // Create a textField for Duration
        durationField = new JTextField();
        durationField.setBounds(600, 150, 200, 30);
        l1.add(durationField);

        // Create label to write "Welcome to Biman Bangladesh" text
        JLabel welcomeLabel = new JLabel("Welcome to Biman Bangladesh");
        welcomeLabel.setBounds(50, 30, 400, 30);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        welcomeLabel.setForeground(Color.BLACK);
        l1.add(welcomeLabel);

        // Create buttons: Save and Close
        saveButton = new JButton("Save");
        saveButton.setBounds(250, 350, 150, 40);
        saveButton.setBackground(Color.BLUE);
        saveButton.setForeground(Color.WHITE);
        saveButton.setFocusable(false);
        saveButton.addActionListener(this);
        l1.add(saveButton);

        closeButton = new JButton("Close");
        closeButton.setBounds(450, 350, 150, 40);
        closeButton.setBackground(Color.RED);
        closeButton.setForeground(Color.WHITE);
        closeButton.setFocusable(false);
        closeButton.addActionListener(this);
        l1.add(closeButton);

        this.add(l1);
        this.setBounds(0, 0, 900, 600);
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        if (e.getSource() == saveButton) {
            // Check no fields are empty
            if (!(flightIdField.getText().isEmpty() || aeroplaneIdField.getText().isEmpty() || fromLocationField.getText().isEmpty() || toLocationField.getText().isEmpty() || dateField.getText().isEmpty() || durationField.getText().isEmpty())) {
                // get all the data from the text field
                String aeroplaneId, fromLocation, toLocation, date;
                int duration = -1; // Initialize duration with an invalid value
                // Now check flightId is taken or not
                String flightId = flightIdField.getText();
                FlightRepo fr = new FlightRepo();
                Flight f = fr.searchFlightByFlightId(flightId);
    
    if (f == null){ // Not Taken
        try {
            aeroplaneId = aeroplaneIdField.getText();
            fromLocation = fromLocationField.getText();
            toLocation = toLocationField.getText();
            date = dateField.getText();
            try {
                int durationCheck = Integer.parseInt(durationField.getText());
                if (durationCheck > 0) {
                    duration = durationCheck;
                } else {
                    JOptionPane.showMessageDialog(this, "Flight Duration must be positive", "Flight Duration Invalid", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            catch (NumberFormatException numEx){
                JOptionPane.showMessageDialog(this, "Flight Duration Invalid", "Flight Duration Invalid", JOptionPane.ERROR_MESSAGE);
                numEx.printStackTrace();
                return;
            }
                // Send all the data now add to flight.txt
                Flight newFlight = new Flight(flightId, aeroplaneId, fromLocation, toLocation, date, duration);
                boolean isAdded = fr.addFlight(newFlight);

                if (isAdded){
                    JOptionPane.showMessageDialog(null, "Flight Saved Successfully", "Flight Saving Info", JOptionPane.INFORMATION_MESSAGE);
                    this.resetFields();
                }
                else{
                    JOptionPane.showMessageDialog(null, "Flight Save Failed", "Flight Saving Info", JOptionPane.ERROR_MESSAGE);
                }
            }
            catch(Exception ex){
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        else{
            JOptionPane.showMessageDialog(null, "Flight Id is Already Taken By Others. Please Try Another One", "Invalid Flight Id", JOptionPane.ERROR_MESSAGE);
        }
    } 
    else{
        JOptionPane.showMessageDialog(null, "Fill All the Fields", "Fill All the Fields", JOptionPane.ERROR_MESSAGE);
    }
}
    
        // If Close button pressed then go back to the flight frame
        if (e.getSource() == closeButton){
            this.setVisible(false);
    
            int role = this.user.getRole();
    
            if (role == 1){
                AuthorityFrame af = new AuthorityFrame(this.user);
                af.setVisible(true);
            } else if (role == 2){
                EmployeeFrame ef = new EmployeeFrame(this.user);
                ef.setVisible(true);
            }
        }
    }
    
    private void resetFields(){
        flightIdField.setText("");
        aeroplaneIdField.setText("");
        fromLocationField.setText("");
        toLocationField.setText("");
        dateField.setText("");
        durationField.setText("");
    }
}
