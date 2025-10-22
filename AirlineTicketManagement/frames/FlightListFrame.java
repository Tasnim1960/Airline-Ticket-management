package frames;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import entities.*;
import repositories.*;

public class FlightListFrame extends JFrame implements ActionListener {
    private JButton backBtn;
    private JTable flightListTable; 
    private JScrollPane flightListTableSP;
    private JPanel panel;
    private User user;

    public FlightListFrame(User u){

        super("All Flight List Frame");
        this.user = u;
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.panel = new JPanel();
        this.panel.setLayout(null);

        this.backBtn = new JButton("Back");
        this.backBtn.setBounds(50, 50, 100, 30);
        this.backBtn.addActionListener(this);
        this.panel.add(backBtn);

        // Assuming FlightListRepo and FlightList 
        FlightRepo fRepo = new FlightRepo();
        Flight[] flightList = fRepo.getFlightList();

        String[][] flightListData = new String[flightList.length][6];
        for (int i = 0; i < flightList.length; i++){
            if (flightList[i]!= null){
                flightListData[i][0] = flightList[i].getFlightId();
                flightListData[i][1] = flightList[i].getAeroplaneId();
                flightListData[i][2] = flightList[i].getFromLocation();
                flightListData[i][3] = flightList[i].getToLocation();
                flightListData[i][4] = flightList[i].getDateOfFlight();
                flightListData[i][5] = String.valueOf(flightList[i].getDurationInMinute());
            }
        }

        String[] head1 = {"flight ID", "Aeroplane Id", "From Location", "To Location", "Date", "DurationInMin"};
        this.flightListTable = new JTable(flightListData, head1); 
        this.flightListTableSP = new JScrollPane(flightListTable);
        this.flightListTableSP.setBounds(50, 110, 700, 450);
        this.flightListTable.setEnabled(false);
        this.panel.add(flightListTableSP);

        this.panel.revalidate();
        this.panel.repaint();
        this.add(panel);
         
    }

    
    public void actionPerformed(ActionEvent ae) 
	{
        String command = ae.getActionCommand();

        if (command.equals(backBtn.getText())) // Back to Home Page
		{
            int role = this.user.getRole();
            
            if(role == 1){
                AuthorityFrame af = new AuthorityFrame(this.user);
                this.setVisible(false);
                af.setVisible(true);

            }else if(role == 2){
                EmployeeFrame ef = new EmployeeFrame(this.user);
                this.setVisible(false);
                ef.setVisible(true);
              
            }else{ // For Client
                ClientFrame cf = new ClientFrame(this.user);
                this.setVisible(false);
                cf.setVisible(true);
            }
        }
    }
}
