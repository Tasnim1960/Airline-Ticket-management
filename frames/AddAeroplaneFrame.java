package frames;

import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import entities.*;
import repositories.*;
import interfaces.*;

public class AddAeroplaneFrame extends JFrame implements ActionListener {
    // All the necessary components
    private JButton saveButton, closeButton;
    private JTextField aeroplaneIdField, nameField, totalSeatField, pricePerSeatField, availableSeatField, bookedSeatField;
    private JComboBox<String> categoryComboBox;
    private JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9;
    
    private User user;
    // Constructor
    public AddAeroplaneFrame(User u){
        this.user = u;

        this.setTitle("Add New Aeroplane Details");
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

        // Column 1: Aeroplane Details
        // Create label to write "Aeroplane Id" text
        l2 = new JLabel("Aeroplane Id:");
        l2.setBounds(50, 100, 150, 30);
        l2.setFont(new Font("Arial", Font.BOLD, 16));
        l2.setForeground(Color.BLACK);
        l1.add(l2);

        // Create a textField for Aeroplane Id
        aeroplaneIdField = new JTextField();
        aeroplaneIdField.setBounds(200, 100, 200, 30);
        l1.add(aeroplaneIdField);

        // Create label to write "Name" text
        l3 = new JLabel("Name:");
        l3.setBounds(50, 150, 150, 30);
        l3.setFont(new Font("Arial", Font.BOLD, 16));
        l3.setForeground(Color.BLACK);
        l1.add(l3);

        // Create a textField for Name
        nameField = new JTextField();
        nameField.setBounds(200, 150, 200, 30);
        l1.add(nameField);

        // Create label to write "Category" text
        l4 = new JLabel("Category:");
        l4.setBounds(50, 200, 150, 30);
        l4.setFont(new Font("Arial", Font.BOLD, 16));
        l4.setForeground(Color.BLACK);
        l1.add(l4);

        // Create a combo box for Category
        String[] categories = {"Economy", "Business", "First Class"};
        categoryComboBox = new JComboBox<>(categories);
        categoryComboBox.setBounds(200, 200, 200, 30);
        l1.add(categoryComboBox);

        // Column 2: Seat and Price Details
        // Create label to write "Total Seat" text
        l5 = new JLabel("Total Seat:");
        l5.setBounds(450, 100, 150, 30);
        l5.setFont(new Font("Arial", Font.BOLD, 16));
        l5.setForeground(Color.BLACK);
        l1.add(l5);

        // Create a textField for Total Seat
        totalSeatField = new JTextField();
        totalSeatField.setBounds(600, 100, 200, 30);
        l1.add(totalSeatField);

        // Create label to write "Price Per Seat" text
        l6 = new JLabel("Price Per Seat:");
        l6.setBounds(450, 150, 150, 30);
        l6.setFont(new Font("Arial", Font.BOLD, 16));
        l6.setForeground(Color.BLACK);
        l1.add(l6);

        // Create a textField for Price Per Seat
        pricePerSeatField = new JTextField();
        pricePerSeatField.setBounds(600, 150, 200, 30);
        l1.add(pricePerSeatField);

        // Create label to write "Available Seat" text
        l7 = new JLabel("Available Seat:");
        l7.setBounds(450, 200, 150, 30);
        l7.setFont(new Font("Arial", Font.BOLD, 16));
        l7.setForeground(Color.BLACK);
        l1.add(l7);

        // Create a textField for Available Seat
        availableSeatField = new JTextField();
        availableSeatField.setBounds(600, 200, 200, 30);
        l1.add(availableSeatField);

        // Create label to write "Booked Seat" text
        l8 = new JLabel("Booked Seat:");
        l8.setBounds(450, 250, 150, 30);
        l8.setFont(new Font("Arial", Font.BOLD, 16));
        l8.setForeground(Color.BLACK);
        l1.add(l8);

        // Create a textField for Booked Seat
        bookedSeatField = new JTextField();
        bookedSeatField.setBounds(600, 250, 200, 30);
        l1.add(bookedSeatField);

        // Create label to write "Welcome to Biman Bangladesh" text
        JLabel welcomeLabel = new JLabel("Welcome to Biman Bangladesh");
        welcomeLabel.setBounds(50, 30, 400, 30);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        welcomeLabel.setForeground(Color.BLACK);
        l1.add(welcomeLabel);

        // Create buttons for save and close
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

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == saveButton) {
            // get all the data from the text field
            String aeroplaneId, name, category;
            int totalSeat, pricePerSeat, availableSeat, bookedSeat;

            // Check no fields are empty
            if (!(aeroplaneIdField.getText().isEmpty() || nameField.getText().isEmpty() ||
                    totalSeatField.getText().isEmpty() || pricePerSeatField.getText().isEmpty() ||
                    availableSeatField.getText().isEmpty() || bookedSeatField.getText().isEmpty())) {
                    
                    aeroplaneId = aeroplaneIdField.getText();
                    AeroplaneRepo ar = new AeroplaneRepo();
                    Aeroplane ap = ar.searchAeroplaneByAeroplaneId(aeroplaneId);


                    if(ap == null){
                        try {
                    
                            name = nameField.getText();
                            category = (String) categoryComboBox.getSelectedItem();
        
                            totalSeat = Integer.parseInt(totalSeatField.getText());
                            pricePerSeat = Integer.parseInt(pricePerSeatField.getText());
                            availableSeat = Integer.parseInt(availableSeatField.getText());
                            bookedSeat = Integer.parseInt(bookedSeatField.getText());
        
                            Aeroplane a = new Aeroplane(aeroplaneId, name, category, totalSeat, pricePerSeat, availableSeat, bookedSeat);
                            
                            boolean isAdded = ar.addAeroplane(a);
        
                            if(isAdded){
                               // If saved successfully
                               JOptionPane.showMessageDialog(null, "Aeroplane Saved Successfully", "Saving Info", JOptionPane.INFORMATION_MESSAGE);
                               this.resetFields();
                            }
                            else{
                                JOptionPane.showMessageDialog(null, "Aeroplane Saved Successfully", "Saving Info", JOptionPane.INFORMATION_MESSAGE);
                            }
        
                            
        
                        } catch (NumberFormatException ex){
                            ex.printStackTrace();
                            JOptionPane.showMessageDialog(null, "Please enter valid numbers for seat and price fields", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                        }
          
                    }
                    else{
                        JOptionPane.showMessageDialog(null, "Please enter Another AerPlane Id \n This One Already Exists", "Invalid AeroPlaneId", JOptionPane.ERROR_MESSAGE);
                    }
                
                } 
                else {
                JOptionPane.showMessageDialog(null, "Fill all the fields", "Missing Information", JOptionPane.ERROR_MESSAGE);
            }
        }

        // If Close button pressed then close the frame
        if (e.getSource() == closeButton) {
            
            int role = this.user.getRole();
            if(role == 1){
               this.setVisible(false);
               AuthorityFrame af = new AuthorityFrame(this.user);
               af.setVisible(true);
            }
            else{
              this.setVisible(false);
              EmployeeFrame ef = new EmployeeFrame(this.user);
              ef.setVisible(true);
            }
        }
    }

    // Method to reset all text fields
    private void resetFields() {
        aeroplaneIdField.setText("");
        nameField.setText("");
        totalSeatField.setText("");
        pricePerSeatField.setText("");
        availableSeatField.setText("");
        bookedSeatField.setText("");
        categoryComboBox.setSelectedIndex(0);
    }

    
}
