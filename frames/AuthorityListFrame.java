package frames;

import java.awt.*;
import javax.swing.*;
import entities.*; 
import repositories.*;
import interfaces.*;
import java.awt.event.*; 

public class AuthorityListFrame extends JFrame implements ActionListener
{
    private JButton backBtn;
    private JTable authorityListTable;
    private JScrollPane authorityListTableSP;
    private JPanel panel;
    private User user; 
    
    public AuthorityListFrame(User user) 
    {
        super("All Authority List Frame");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        this.panel = new JPanel();
        this.panel.setLayout(null); 
        
        this.backBtn = new JButton("Back");
        this.backBtn.setBounds(50, 50, 100, 30);
        this.panel.add(backBtn);
        
        // Getting all authority list in array
        AuthorityRepo aRepo = new AuthorityRepo();
        Authority[] authorityList = aRepo.getAllAuthority();

        // Converting 1D array to 2D array
        String[][] authorityListData = new String[authorityList.length][6]; 
        for (int i = 0; i < authorityList.length; i++)
        {
            if (authorityList[i] != null)
            {
                authorityListData[i][0] = authorityList[i].getUserId(); 
                authorityListData[i][1] = authorityList[i].getName();  
                authorityListData[i][2] = authorityList[i].getPhoneNo(); 
                authorityListData[i][3] = String.valueOf(authorityList[i].getRole()); 
                authorityListData[i][4] = authorityList[i].getEmail(); 
                authorityListData[i][5] = authorityList[i].getAuthorityType();
            }
        }
        
        // Creating table
        String[] columnNames = {"Authority ID", "Authority Name", "Phone No", "Role", "Email" , "Authority Type"}; // Column names
        this.authorityListTable = new JTable(authorityListData, columnNames); 
        this.authorityListTableSP = new JScrollPane(authorityListTable);
        this.authorityListTableSP.setBounds(50, 110, 700, 450);
        this.authorityListTable.setEnabled(false);
        this.panel.add(authorityListTableSP);
        
        this.panel.revalidate();
        this.panel.repaint();
        this.add(panel);
        this.user = user; 
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == backBtn){
           // Go back to Authority Frame
           AuthorityFrame af = new AuthorityFrame(this.user);
           this.setVisible(false);
           af.setVisible(true);
        }
    }
}
