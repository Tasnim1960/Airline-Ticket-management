package frames;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import repositories.*;
import entities.*;
import interfaces.*;

public class RemoveAeroplaneFrame extends JFrame implements ActionListener
{
	JLabel userIdLabel,frameNameLabel;
	JTextField userIdTF;
	JButton removeBtn, cancelBtn;
	
	JPanel panel;
	User user;
	public RemoveAeroplaneFrame(User u)
	{
		super("Remove Aeroplane Frame");
		this.user = u;
		this.setSize(600,300);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel=new JPanel();
		this.panel.setLayout(null);
		
		this.frameNameLabel=new JLabel("REMOVE  AN  AEROPLANE");
		this.frameNameLabel.setBounds(200,5,380,80);
		this.panel.add(frameNameLabel);
		
		this.userIdLabel=new JLabel("User ID:");
		this.userIdLabel.setBounds(80,80,180,40);
		this.panel.add(userIdLabel);
		
		this.userIdTF=new JTextField();
		this.userIdTF.setBounds(180,80,180,40);
		this.panel.add(userIdTF);
		
		this.removeBtn=new JButton("Remove");
		this.removeBtn.setBounds(150,200,100,30);
		this.panel.add(removeBtn);
		
		this.cancelBtn=new JButton("Cancel");
		this.cancelBtn.setBounds(270,200,100,30);
		this.panel.add(cancelBtn);
		
		this.add(panel);
		this.setVisible(true);
	}
		
	public void actionPerformed(ActionEvent ae){
       
		String aeroplaneId = "";
		if(ae.getSource() == removeBtn){
		  if(userIdTF.getText().isEmpty() == false){
			aeroplaneId = userIdTF.getText();
 
			  // Search For the Id
		      AeroplaneRepo ar = new AeroplaneRepo();
			  Aeroplane ap = ar.searchAeroplaneByAeroplaneId(aeroplaneId); 
 
			  if(ap == null){
				 JOptionPane.showMessageDialog(null, "Provided Aeroplane Is Not Exists!!");
				 return;	
			  }
			  else{
			   boolean flag = ar.removeAeroplaneByAeroplaneId(aeroplaneId);
				if(flag){
				 JOptionPane.showMessageDialog(null, "Provided Aeroplane Removed Successful!!");
				}
				else{
				 JOptionPane.showMessageDialog(null, "Provided Aeroplane Remove Operation Failed!!");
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