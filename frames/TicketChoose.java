package frames;

import java.lang.*;
import java.util.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import entities.*;
import repositories.*;

public class TicketChoose extends JFrame implements ActionListener{
    JPanel p;
    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l12, l13;
    JTextField t1, t2, t3, t4, t5, seatNoField;
    JButton b1, b2, searchButton;
    JComboBox<String> ticketCountComboBox;

    User user;

    public TicketChoose(User u) {
        this.user = u;
        this.setTitle("Book Your Ticket");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        p = new JPanel();
        p.setSize(new Dimension(450, 300));
        p.setBackground(Color.gray);
        p.setLayout(null);

        l1 = new JLabel("Aeroplane Ticket");
        l1.setFont(new Font("Serif", Font.BOLD, 40));
        l1.setForeground(Color.BLUE);
        l1.setBounds(250, 20, 450, 50);
        p.add(l1);

        l2 = new JLabel("Ticket    Id     : ");
        l2.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        l2.setForeground(Color.white);
        l2.setBounds(180, 80, 150, 30);
        p.add(l2);

        t1 = new JTextField();
        t1.setFont(new Font("Serif", Font.PLAIN, 18));
        t1.setBounds(330, 80, 200, 30);
        p.add(t1);

        searchButton = new JButton("Search");
        searchButton.setBounds(540, 80, 100, 30);
        p.add(searchButton);

        // Create a Random Seat No
        Random ran = new Random();
        int number = 1000 + ran.nextInt(9000);
        String seatNum = String.valueOf(number);

        l3 = new JLabel("Seat Number : ");
        l3.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        l3.setForeground(Color.white);
        l3.setBounds(180, 120, 150, 30);
        p.add(l3);

        seatNoField = new JTextField();
        seatNoField.setText(seatNum);
        seatNoField.setEditable(false);
        seatNoField.setBounds(350, 120, 100, 30);
        seatNoField.setForeground(Color.WHITE);
        p.add(seatNoField);

        l4 = new JLabel("Price           : ");
        l4.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        l4.setForeground(Color.white);
        l4.setBounds(180, 160, 150, 30);
        p.add(l4);

        l8 = new JLabel(); // set amount
        l8.setFont(new Font("Serif", Font.BOLD, 18));
        l8.setForeground(Color.black);
        l8.setBounds(330, 160, 200, 30);
        l8.setOpaque(true);
        l8.setBackground(Color.white);
        p.add(l8);

        l5 = new JLabel("Time           : ");
        l5.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        l5.setForeground(Color.white);
        l5.setBounds(180, 200, 150, 30);
        p.add(l5);

        l9 = new JLabel("   10.30 AM");
        l9.setFont(new Font("Serif", Font.BOLD, 18));
        l9.setForeground(Color.black);
        l9.setBounds(330, 200, 200, 30);
        l9.setOpaque(true);
        l9.setBackground(Color.white);
        p.add(l9);

        l6 = new JLabel("Aeroplane ID : ");
        l6.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        l6.setForeground(Color.white);
        l6.setBounds(180, 240, 150, 30);
        p.add(l6);

        t2 = new JTextField();
        t2.setFont(new Font("Serif", Font.PLAIN, 18));
        t2.setBounds(330, 240, 200, 30);
        p.add(t2);

        l10 = new JLabel("Flight ID        : ");
        l10.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        l10.setForeground(Color.white);
        l10.setBounds(180, 280, 150, 30);
        p.add(l10);

        t3 = new JTextField();
        t3.setFont(new Font("Serif", Font.PLAIN, 18));
        t3.setBounds(330, 280, 200, 30);
        p.add(t3);

        l11 = new JLabel("Client ID        : ");
        l11.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        l11.setForeground(Color.white);
        l11.setBounds(180, 320, 150, 30);
        p.add(l11);

        t4 = new JTextField();
        t4.setFont(new Font("Serif", Font.PLAIN, 18));
        t4.setBounds(330, 320, 200, 30);
        p.add(t4);

        l12 = new JLabel("Total Amount : ");
        l12.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        l12.setForeground(Color.white);
        l12.setBounds(180, 360, 150, 30);
        p.add(l12);

        t5 = new JTextField();
        t5.setFont(new Font("Serif", Font.PLAIN, 18));
        t5.setBounds(330, 360, 200, 30);
        p.add(t5);

        l13 = new JLabel("No. of Tickets : ");
        l13.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        l13.setForeground(Color.white);
        l13.setBounds(180, 400, 150, 30);
        p.add(l13);

        String[] ticketNumbers = {"1", "2", "3", "4", "5"};
        ticketCountComboBox = new JComboBox<>(ticketNumbers);
        ticketCountComboBox.setFont(new Font("Serif", Font.PLAIN, 18));
        ticketCountComboBox.setBounds(330, 400, 200, 30);
        p.add(ticketCountComboBox);

        // Set Total Amount
        int n = Integer.parseInt((String)ticketCountComboBox.getSelectedItem()) * 2000;
        l12.setText("Total Amount : " + n);

        b1 = new JButton("Next");
        b1.setBounds(550, 470, 100, 30);
        b1.setBackground(Color.green);
        b1.addActionListener(this);
        p.add(b1);

        b2 = new JButton("Back");
        b2.setBounds(100, 470, 100, 30);
        b2.setBackground(Color.green);
        b2.addActionListener(this);
        p.add(b2);

        this.add(p);
        this.setSize(800, 600); // Set frame size
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String command = ae.getActionCommand();
        if (command.equals("Next")) {
            try{
                String ticketId = t1.getText();
                String aeroplaneId = t2.getText();
                String flightId = t3.getText();
                String clientId = t4.getText();
                int noOfTickets = Integer.parseInt((String) ticketCountComboBox.getSelectedItem());
                int price = noOfTickets * 2000; // Ticket Price is Always same
                 
                Ticket t = new Ticket(ticketId, aeroplaneId, flightId, clientId, noOfTickets, price);
                TicketRepo tRepo = new TicketRepo();
                tRepo.addTicket(t); 
                JOptionPane.showMessageDialog(this, "Tickets booked successfully!");

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter valid numeric values for Ticket ID, Aeroplane ID, Flight ID, Client ID, and Price.", "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "An error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } 
        if(command.equals("Back")){
          this.setVisible(false);
          
          TicketTime tt = new TicketTime(this.user);
          tt.setVisible(true);
            
        }
    }

}
