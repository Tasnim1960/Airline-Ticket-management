package frames;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import entities.*;
import repositories.*;

public class AeroplaneListFrame extends JFrame implements ActionListener
{
    private JButton backBtn;
    private JTable aeroplaneListTable;
    private JScrollPane aeroplaneListTableSP;
    private JPanel panel;
    private User u; 
    
    public AeroplaneListFrame(User u) 
    {
        super("All Aeroplane List Frame");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        this.panel = new JPanel();
        this.panel.setLayout(null); // Using null layout
        
        this.backBtn = new JButton("Back");
        this.backBtn.setBounds(50, 50, 100, 30);
        this.backBtn.addActionListener(this);
        this.panel.add(backBtn);
        
        // Getting all aeroplane list in array
         AeroplaneRepo aRepo = new AeroplaneRepo();
         Aeroplane[] aeroplaneList = aRepo.getAllAeroplaneList();
        
        // Converting 1D array to 2D array
        String[][] aeroplaneListData = new String[aeroplaneList.length][7]; 
        for (int i = 0; i < aeroplaneList.length; i++) 
        { 
            if (aeroplaneList[i]!= null)
            {
                aeroplaneListData[i][0] = aeroplaneList[i].getAeroplaneId(); 
                aeroplaneListData[i][1] = aeroplaneList[i].getAeroplaneName(); 
                aeroplaneListData[i][2] = aeroplaneList[i].getCategory(); 
                aeroplaneListData[i][3] = String.valueOf(aeroplaneList[i].getTotalSeats()); 
                aeroplaneListData[i][4] = String.valueOf(aeroplaneList[i].getPricePerSeat());
                aeroplaneListData[i][5] = String.valueOf(aeroplaneList[i].getAvailableSeats()); 
                aeroplaneListData[i][6] = String.valueOf(aeroplaneList[i].getBookedSeats());
            }
        }
        
        // Creating table
        String[] head1 = {"Aeroplane ID", "Name", "Category", "Total Seat", "Price Per Seat", "Available Seat", "Booked Seat"}; // Column names
        this.aeroplaneListTable = new JTable(aeroplaneListData, head1); 
        this.aeroplaneListTableSP = new JScrollPane(aeroplaneListTable);
        this.aeroplaneListTableSP.setBounds(50, 110, 700, 450);
        this.aeroplaneListTable.setEnabled(false);
        this.panel.add(aeroplaneListTableSP);
        
        this.panel.revalidate();
        this.panel.repaint();
        this.add(panel);
        this.u = u;
        
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) 
    {
        String command = ae.getActionCommand();
        if (command.equals(backBtn.getText()))
        { 
            int role = this.u.getRole(); 
            // Back button will take you to Aeroplane home page
            if(role == 1){
              AuthorityFrame af = new AuthorityFrame(this.u);
              this.setVisible(false);
              af.setVisible(true);
            }
            else if(role == 2){
                EmployeeFrame ef = new EmployeeFrame(this.u);
                this.setVisible(false);
                ef.setVisible(true);
            }
            else{
             ClientFrame cf = new ClientFrame(this.u);
             this.setVisible(false);
             cf.setVisible(true);
            }
            
        }
    }
}
