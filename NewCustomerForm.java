package Hotel;
import java.sql.*;
//import java.util.Date;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import java.awt.Color;
import javax.swing.ImageIcon;



public class NewCustomerForm extends JFrame {
	//Statement st;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tfnumber;
	private JTextField tfname;
	private JTextField tfcountry;
	private JTextField tfdeposite;
	private JTextField checkintime;
	//import javax.swing.JOptionPane;
	private JComboBox comboBox;



	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					NewCustomerForm frame = new NewCustomerForm();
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
	public NewCustomerForm() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 917, 573);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		comboBox = new JComboBox<>();


		
		JLabel lblNewLabel = new JLabel("New Customer Form");
		lblNewLabel.setBounds(161, 30, 250, 21);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("id");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(27, 73, 82, 21);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("number");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(27, 118, 82, 21);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Name");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_3.setBounds(27, 166, 82, 21);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Gender");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_4.setBounds(27, 210, 96, 21);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("country");
		lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_5.setBounds(27, 259, 110, 21);
		contentPane.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Allocated Room Number");
		lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_6.setBounds(27, 306, 228, 21);
		contentPane.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("Check-in-time");
		lblNewLabel_7.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_7.setBounds(27, 358, 161, 21);
		contentPane.add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel("Deposite");
		lblNewLabel_8.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_8.setBounds(27, 408, 161, 21);
		contentPane.add(lblNewLabel_8);
		
		JComboBox comboid = new JComboBox();
		comboid.setModel(new DefaultComboBoxModel(new String[] {"Aadhaar Card", "Passport", "Driving License", "Voter ID", "PAN Card"}));
		comboid.setBounds(278, 69, 80, 20);
		contentPane.add(comboid);
		
		tfnumber = new JTextField();
		tfnumber.setBounds(278, 115, 110, 18);
		contentPane.add(tfnumber);
		tfnumber.setColumns(10);
		
		tfname = new JTextField();
		tfname.setBounds(278, 163, 110, 18);
		contentPane.add(tfname);
		tfname.setColumns(10);
		
		JRadioButton rmale = new JRadioButton("Male");
		rmale.setFont(new Font("Tahoma", Font.PLAIN, 20));
		rmale.setBounds(278, 206, 80, 20);
		contentPane.add(rmale);
		
		JRadioButton rfemale = new JRadioButton("Female");
		rfemale.setFont(new Font("Tahoma", Font.PLAIN, 20));
		rfemale.setBounds(356, 206, 96, 20);
		contentPane.add(rfemale);
		
		tfcountry = new JTextField();
		tfcountry.setBounds(278, 256, 110, 18);
		contentPane.add(tfcountry);
		tfcountry.setColumns(10);
		
		tfdeposite = new JTextField();
		tfdeposite.setBounds(278, 405, 117, 18);
		contentPane.add(tfdeposite);
		tfdeposite.setColumns(10);
		
		JButton btnNewButton = new JButton("Add Customer");
		btnNewButton.setBounds(10, 455, 178, 33);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String id=(String) comboid.getSelectedItem();
			    String number=tfnumber.getText();
			    String name=tfname.getText();
			    String gender=null;

			    if(rmale.isSelected())
			     {
			       gender="MALE";
			     }
			    else
			     {
			       gender="FEMALE";
			     }
			     String country=tfcountry.getText();
			     //String room=tfroom.getText();
			     String room = (String) comboBox.getSelectedItem();

			     String time=checkintime.getText();
			     String deposite=tfdeposite.getText();
			     
			     try {
			    	    String query = "insert into customer(document, number, name, gender, country, room_number, status, deposite) "
			    	                 + "values('"+id+"','"+number+"','"+name+"','"+gender+"','"+country+"','"+room+"','"+time+"','"+deposite+"')";

			    	    String query2 = "update room set availability='Occupied' where roomnumber='"+room+"'";

			    	    conn c = new conn();
			    	    c.st.executeUpdate(query);
			    	    c.st.executeUpdate(query2);

			    	    JOptionPane.showMessageDialog(null, "New Customer Added Successfully");
			    	    setVisible(false);

			    	} catch(Exception e1) {
			    	    e1.printStackTrace();
			    	}

			     
			     
			     
				
				

			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnNewButton_1.addActionListener(new ActionListener() {
				    public void actionPerformed(ActionEvent e) {
				        setVisible(false);   // current form close

				        new Receptionist().setVisible(true);  // Reception form open
				    }
				});

			}
		});
		btnNewButton_1.setBounds(222, 455, 152, 33);
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		contentPane.add(btnNewButton_1);
		
		
		
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a");

		checkintime = new JTextField(dtf.format(now));
		checkintime.setBounds(261, 355, 150, 24);
		contentPane.add(checkintime);
		checkintime.setColumns(10);
		
		 comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"101", "102", "103", "104", "201", "202", "203", "204", "301", "302", "303", "304", ""}));
		comboBox.setBounds(278, 302, 110, 20);
		contentPane.add(comboBox);
		
		JLabel lblNewLabel_9 = new JLabel("New label");
		lblNewLabel_9.setIcon(new ImageIcon("C:\\Users\\sayal\\Music\\hotel-management-in-kolkata.png"));
		lblNewLabel_9.setBounds(480, 81, 386, 407);
		contentPane.add(lblNewLabel_9);

	}
}
