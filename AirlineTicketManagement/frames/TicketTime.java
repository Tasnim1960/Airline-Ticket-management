package frames;
import javax.swing.*;
import java.awt.*;
import entities.*;
import repositories.*;
import interfaces.*;
import java.awt.event.*;

public class TicketTime extends JFrame implements ActionListener  
{   
    User user;
    JPanel p;
    JLabel l1, l2, l4, l5, l7, l8;
    JRadioButton l3, l6, l9;
    ButtonGroup g;
    JButton b1, b2;

    public TicketTime(User u)
    {
        super("Aeroplane Ticket");
        this.user = u;
        this.setSize(800,600);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        p = new JPanel();
        p.setSize(new Dimension(450,300));
        p.setBackground(Color.gray);
        p.setLayout(null);
        
        g = new ButtonGroup();
        
        l1 = new JLabel("Fri, 25 Sept 2024");
        l1.setFont(new Font("Serif",Font.BOLD,20));
        l1.setForeground(Color.black);
        l1.setBounds(320,40,450,50);
        p.add(l1);
        
        l2 = new JLabel("8:00 PM");
        l2.setFont(new Font("Serif",Font.BOLD,17));
        l2.setForeground(Color.black);
        l2.setBounds(350,70,150,30);
        p.add(l2);
        
        l3 = new JRadioButton("Dhaka To London");
        l3.setFont(new Font("Comic Sans MS",Font.BOLD,20));
        l3.setForeground(Color.blue);
        l3.setBounds(220,100,380,30);
        l3.addActionListener(this);
        p.add(l3);
        
        l4 = new JLabel("Sun, 1 Sept 2024");
        l4.setFont(new Font("Serif",Font.BOLD,20));
        l4.setForeground(Color.black);
        l4.setBounds(320,180,350,30);
        p.add(l4);
        
        l5 = new JLabel("10:00 PM");
        l5.setFont(new Font("Serif",Font.BOLD,17));
        l5.setForeground(Color.black);
        l5.setBounds(350,210,350,30);
        p.add(l5);
        
        l6 = new JRadioButton("Dhaka To Dubai");
        l6.setFont(new Font("Comic Sans MS",Font.BOLD,20));
        l6.setForeground(Color.blue);
        l6.setBounds(220,240,360,30);
        l6.addActionListener(this);
        p.add(l6);
        
        l7 = new JLabel("Mon, 7 Sept 2024");
        l7.setFont(new Font("Serif",Font.BOLD,20));
        l7.setForeground(Color.black);
        l7.setBounds(320,320,350,30);
        p.add(l7);
        
        l8 = new JLabel("10:30 AM");
        l8.setFont(new Font("Serif",Font.BOLD,17));
        l8.setForeground(Color.black);
        l8.setBounds(350,350,350,30);
        p.add(l8);
        
        l9 = new JRadioButton("Dhaka To Sydney");
        l9.setFont(new Font("Comic Sans MS",Font.BOLD,20));
        l9.setForeground(Color.blue);
        l9.setBounds(220,390,350,30);
        l9.addActionListener(this);
        p.add(l9);
        
        b1 = new JButton("Back");
        b1.setBounds(100,470,100,30);
        b1.setBackground(Color.green);
        b1.addActionListener(this);
        p.add(b1);
        
        g.add(l3);
        g.add(l6);
        g.add(l9);
        
        this.add(p);
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == b1) // Back Button
        {
          int role = this.user.getRole();
          this.setVisible(false); 
          if(role == 1){
             AuthorityFrame af = new AuthorityFrame(this.user);
             af.setVisible(true);
          }else if(role == 2){
            EmployeeFrame ef = new EmployeeFrame(this.user);
            ef.setVisible(true);
          }
          else{
            ClientFrame cf = new ClientFrame(this.user);
            cf.setVisible(true);
          }
        }
        else if(ae.getSource() == l3)
        {
            String toLocation = "London";
            String fromLocation = "Dhaka";
            FlightRepo fRepo = new FlightRepo();
            Flight[] flights = fRepo.getFlightsByDestination(fromLocation, toLocation);
            // Now We Need A Page To Show That Flights

        }
        else if(ae.getSource() == l6)
        {
            String toLocation = "Dubai";
            String fromLocation = "Dhaka";
            FlightRepo fRepo = new FlightRepo();
            Flight[] flights = fRepo.getFlightsByDestination(fromLocation, toLocation);
            // Now We Need A Page To Show That Flights             
            
        }
        else if(ae.getSource() == l9)
        {
            String toLocation = "Dubai";
            String fromLocation = "Dhaka";
            FlightRepo fRepo = new FlightRepo();
            Flight[] flights = fRepo.getFlightsByDestination(fromLocation, toLocation);
            // Now We Need A Page To Show That Flights             
            
        }
    }
}
