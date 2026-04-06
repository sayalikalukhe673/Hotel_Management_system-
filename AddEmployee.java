package Hotel;
import java.sql.*;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;

public class AddEmployee extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField Tfname;
	private JTextField Tfage;
	private JTextField Tfsalary;
	private JTextField Tfphone;
	private JTextField Tfaadhar;
	private JTextField Tfemail;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddEmployee frame = new AddEmployee();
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
	public AddEmployee() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 865, 590);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Name");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel.setBounds(30, 50, 84, 20);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Age");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(30, 101, 44, 25);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Gender");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(30, 159, 84, 20);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Job");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_3.setBounds(30, 218, 84, 20);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Salary");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_4.setBounds(30, 268, 84, 20);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Phone");
		lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_5.setBounds(30, 322, 84, 20);
		contentPane.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Aadhar");
		lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_6.setBounds(30, 378, 84, 20);
		contentPane.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("Email");
		lblNewLabel_7.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_7.setBounds(30, 436, 84, 20);
		contentPane.add(lblNewLabel_7);
		
		Tfname = new JTextField();
		Tfname.setBounds(228, 51, 96, 18);
		contentPane.add(Tfname);
		Tfname.setColumns(10);
		
		Tfage = new JTextField();
		Tfage.setBounds(228, 102, 96, 18);
		contentPane.add(Tfage);
		Tfage.setColumns(10);
		
		JRadioButton rbmale = new JRadioButton("Male");
		rbmale.setFont(new Font("Tahoma", Font.PLAIN, 17));
		rbmale.setBounds(203, 159, 67, 20);
		contentPane.add(rbmale);
		
		JRadioButton rbfemale = new JRadioButton("Female");
		rbfemale.setFont(new Font("Tahoma", Font.PLAIN, 17));
		rbfemale.setBounds(286, 161, 84, 20);
		contentPane.add(rbfemale);
		
		JComboBox cbjob = new JComboBox();
		cbjob.setModel(new DefaultComboBoxModel(new String[] {"Front Desk Clerk", "Reception", "Porter", "Bell Boy", "Housekeeping", "Housekeeping Staff", "Room Cleaner", "Kitchen Staff", "Cook", "Helper", "Room Service", "Room Service Staff", "Waiter", "Waitress", "Restaurant Staff", "Manager", "Assistant Manager", "Accountant", "Cashier", "Office Staff", "Store Keeper", "Maintenance Staff", "Security Guard"}));
		cbjob.setBounds(228, 218, 101, 20);
		contentPane.add(cbjob);
		
		Tfsalary = new JTextField();
		Tfsalary.setBounds(228, 269, 96, 18);
		contentPane.add(Tfsalary);
		Tfsalary.setColumns(10);
		
		Tfphone = new JTextField();
		Tfphone.setBounds(228, 324, 96, 18);
		contentPane.add(Tfphone);
		Tfphone.setColumns(10);
		
		Tfaadhar = new JTextField();
		Tfaadhar.setBounds(228, 379, 96, 18);
		contentPane.add(Tfaadhar);
		Tfaadhar.setColumns(10);
		
		Tfemail = new JTextField();
		Tfemail.setBounds(228, 437, 96, 18);
		contentPane.add(Tfemail);
		Tfemail.setColumns(10);
		
		JButton btnNewButton = new JButton("Submit");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String name=Tfname.getText();
				   String age=Tfage.getText();
				   String salary=Tfsalary.getText();
				   String phone=Tfphone.getText();
				   String email=Tfemail.getText();
				   String aadhar=Tfaadhar.getText();
				   
				   String  gender=null;
				   if(name.equals(""))
				    {
				      //JOptionPane.showMessageDialog(null,"name should not be empty");
				       return;
				    }
				   
				   if(rbmale.isSelected())
				    {
				     gender="MALE";
				    }
				    else if(rbfemale.isSelected())
				    {
				     gender="FEMALE";
				    }
				   
				// Mobile validation
				   if(!phone.matches("\\d{10}")) {
				       JOptionPane.showMessageDialog(null, "Mobile number must be 10 digits");
				       return;
				   }

				   // Email validation
				   if(!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
					    JOptionPane.showMessageDialog(null, "Enter valid email address");
					    return;
					}

				   // Aadhar validation
				   if(!aadhar.matches("\\d{12}")) {
				       JOptionPane.showMessageDialog(null, "Aadhar must be 12 digits");
				       return;
				   }
				   
				   
				  String job=(String) cbjob.getSelectedItem();
				  System.out.println("employee add succesfully");

				    try
				    {
				      conn conn=new conn();
				     // String query="insert into employee   values('"name+"','"+age+"','"+gender+"',"'+job+"',"'+salary+"',"'+phone+"',+email+"',"'+aadhar+"');
				      String query = "insert into employee values('"
				    	        + name + "','"
				    	        + age + "','"
				    	        + gender + "','"
				    	        + job + "','"
				    	        + salary + "','"
				    	        + phone + "','"
				    	        + email + "','"
				    	        + aadhar + "')";

				     conn.st.executeUpdate(query);
				     JOptionPane.showMessageDialog(null,"Employee Added Successfully");

				     
				     
				     }
				     catch(Exception e1)
				      {
				       e1.printStackTrace();
				        
				      }

			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton.setBounds(89, 510, 122, 33);
		contentPane.add(btnNewButton);
		
		JLabel lblNewLabel_8 = new JLabel("Add Employee Details");
		lblNewLabel_8.setForeground(new Color(0, 0, 128));
		lblNewLabel_8.setBackground(new Color(255, 255, 255));
		lblNewLabel_8.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel_8.setBounds(387, 41, 325, 33);
		contentPane.add(lblNewLabel_8);
		
		JLabel lblNewLabel_9 = new JLabel("New label");
		lblNewLabel_9.setIcon(new ImageIcon("C:\\Users\\sayal\\OneDrive\\Pictures\\210ca7aa-501d-4319-8b74-ad333da9fcbf.png"));
		lblNewLabel_9.setBounds(376, 101, 465, 408);
		contentPane.add(lblNewLabel_9);
		
		JButton btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);   
		        new Dashboard().setVisible(true); 
				
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_1.setBounds(257, 510, 110, 33);
		contentPane.add(btnNewButton_1);

	}
}
