package Hotel;
import java.sql.*;
import Hotel.conn;


import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
//import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;

public class Login extends JFrame  {
	ResultSet rs;
	//PreparedStatement p;
	//Statement st;
	


	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField username;
	private JTextField passward;



	protected Object st;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login frame = new Login();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Login() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 928, 579);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setForeground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Login Here");
		lblNewLabel.setBounds(320, 52, 151, 31);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Username");
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setBounds(193, 178, 151, 25);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 23));
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Passward");
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setBounds(180, 246, 164, 25);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 23));
		contentPane.add(lblNewLabel_2);
		
		username = new JTextField();
		username.setBounds(388, 182, 164, 25);
		contentPane.add(username);
		username.setColumns(10);
		
		passward = new JTextField();
		passward.setBounds(388, 250, 164, 25);
		contentPane.add(passward);
		passward.setColumns(10);
		
		JButton Login = new JButton("Login");
		Login.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String user=username.getText();
			       String pass=passward.getText();
			      try
			      {
			       conn c=new conn();
			         String query="select * from login where username = '"+user +"' and passward = '"+ pass +"'";
			       ResultSet rs= c.st.executeQuery(query);
			         
			    
			       if(rs.next()) {

			    	    JOptionPane.showMessageDialog(null,"Login Successful");

			    	    setVisible(false);
			    	    new Dashboard().setVisible(true);

			    	} else {

			    	    JOptionPane.showMessageDialog(null,"Invalid Username or Password");
			    	}

			      }
			      catch(Exception e1)
			      {
			       e1.printStackTrace();
			       }
			       
			    	 
			    	   
			    	       
			      
			    	  



			}
		});
		Login.setBounds(155, 316, 126, 25);
		Login.setFont(new Font("Tahoma", Font.BOLD, 20));
		contentPane.add(Login);
		
		JButton Cancel = new JButton("Cancel");
		Cancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Cancel.addActionListener(new ActionListener() {
				    public void actionPerformed(ActionEvent e) {
				        dispose();
				    }
				});
			}
		});
		Cancel.setBounds(320, 316, 115, 25);
		Cancel.setFont(new Font("Tahoma", Font.BOLD, 20));
		contentPane.add(Cancel);
		
		JLabel lblNewLabel_3 = new JLabel("New label");
		lblNewLabel_3.setIcon(new ImageIcon("C:\\Users\\sayal\\Music\\login2.jpg"));
		lblNewLabel_3.setBounds(0, 0, 904, 542);
		contentPane.add(lblNewLabel_3);

	}
}

