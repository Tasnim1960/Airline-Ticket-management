package frames;

import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import entities.*;
import repositories.*;
import interfaces.*;



public class RemoveFlightFrame extends JFrame implements ActionListener
{
	JLabel userIdLabel,frameNameLabel;
	JTextField userIdTF;
	JButton removeBtn, cancelBtn;
	
	JPanel panel;
	
	User user;
	public RemoveFlightFrame(User u)
	{
		super("Remove Flight Frame");
		this.user = u;
		this.setSize(600,300);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel=new JPanel();
		this.panel.setLayout(null);
		
		this.frameNameLabel=new JLabel("REMOVE  A  FLIGHT");
		this.frameNameLabel.setBounds(200,5,380,80);
		this.panel.add(frameNameLabel);
		
		this.userIdLabel=new JLabel("Flight ID:");
		this.userIdLabel.setBounds(80,80,180,40);
		this.panel.add(userIdLabel);
		
		this.userIdTF=new JTextField();
		this.userIdTF.setBounds(180,80,180,40);
		this.panel.add(userIdTF);
		
		this.removeBtn=new JButton("Remove");
		this.removeBtn.setBounds(150,200,100,30);
		removeBtn.addActionListener(this);
		this.panel.add(removeBtn);
		
		this.cancelBtn=new JButton("Cancel");
		this.cancelBtn.setBounds(270,200,100,30);
		cancelBtn.addActionListener(this);
		this.panel.add(cancelBtn);
		
		this.add(panel);
		this.setVisible(true);
	}
	
	public void actionPerformed(ActionEvent ae){
       
       String flightId = "";
       if(ae.getSource() == removeBtn){
		 if(userIdTF.getText().isEmpty() == false){
             flightId = userIdTF.getText();

			 // Search For the Id
			 FlightRepo fr = new FlightRepo();
			 Flight f = fr.searchFlightByFlightId(flightId);

			 if(f == null){
			    JOptionPane.showMessageDialog(null, "Provided Flight Is Not Exists!!");
				return;	
			 }
			 else{
			  boolean flag = fr.removeFlightById(flightId);
			   if(flag){
				JOptionPane.showMessageDialog(null, "Provided Flight Removed Successful!!");
			   }
			   else{
				JOptionPane.showMessageDialog(null, "Provided Flight Remove Operation Failed!!");
			   }
			 }
		 }
		 else{
			JOptionPane.showMessageDialog(null, "Please Fill The Field!");
			return;
		 }
	   }

       if(ae.getSource() == cancelBtn){
		  	EmployeeFrame ef = new EmployeeFrame(this.user);
			this.setVisible(false);
			ef.setVisible(true);
	  }
	}
	
}