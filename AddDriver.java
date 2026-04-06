package Hotel;
import java.sql.*;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import java.awt.Color;

public class AddDriver extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tfname;
	private JTextField tfcompany;
	private JTextField tfage;
	private JTextField tfmodel;
	private JTextField tflocation;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddDriver frame = new AddDriver();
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
	public AddDriver() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 884, 586);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Add Drivers");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel.setBounds(278, 10, 188, 25);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Name");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(33, 55, 95, 25);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Age");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(33, 114, 95, 25);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Gender");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_3.setBounds(33, 178, 95, 25);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Car Company");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_4.setBounds(33, 249, 135, 25);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Car Model");
		lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_5.setBounds(33, 312, 95, 25);
		contentPane.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Available");
		lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_6.setBounds(33, 379, 95, 25);
		contentPane.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("Location");
		lblNewLabel_7.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_7.setBounds(33, 429, 95, 25);
		contentPane.add(lblNewLabel_7);
		
		tfname = new JTextField();
		tfname.setBounds(218, 59, 95, 25);
		contentPane.add(tfname);
		tfname.setColumns(10);
		
		tfcompany = new JTextField();
		tfcompany.setBounds(218, 253, 96, 25);
		contentPane.add(tfcompany);
		tfcompany.setColumns(10);
		
		JComboBox gendercombo = new JComboBox();
		gendercombo.setModel(new DefaultComboBoxModel(new String[] {"Male", "Female", ""}));
		gendercombo.setBounds(218, 182, 96, 25);
		contentPane.add(gendercombo);
		
		tfage = new JTextField();
		tfage.setBounds(218, 118, 96, 25);
		contentPane.add(tfage);
		tfage.setColumns(10);
		
		tfmodel = new JTextField();
		tfmodel.setBounds(218, 316, 96, 25);
		contentPane.add(tfmodel);
		tfmodel.setColumns(10);
		
		JComboBox availablecombo = new JComboBox();
		availablecombo.setModel(new DefaultComboBoxModel(new String[] {"Available", "On Duty", "Unavailable"}));
		availablecombo.setBounds(218, 366, 90, 25);
		contentPane.add(availablecombo);
		
		tflocation = new JTextField();
		tflocation.setBounds(218, 433, 95, 25);
		contentPane.add(tflocation);
		tflocation.setColumns(10);
		
		JButton btnNewButton = new JButton("Add Driver");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
			      String name=tfname.getText();
			      String age=tfage.getText();
			      String gender=(String) gendercombo.getSelectedItem();
			      String company=tfcompany.getText();
			      String brand=tfmodel.getText();
			      String available=(String) availablecombo.getSelectedItem();
			      String location=tflocation.getText();
			    try
			    {
			     conn con=new conn();
			     
			     String query = "INSERT INTO driver VALUES ('"
			    	        + name + "','"
			    	        + age + "','"
			    	        + gender + "','"
			    	        + company + "','"
			    	        + brand + "','"
			    	        + available + "','"
			    	        + location + "')";
			     conn c = new conn();
			     c.st.executeUpdate(query);


			   //conn.st.executeUpdate(query);
			    JOptionPane.showMessageDialog(null,"new driver added succesfully");
			       //setVisible(False);
			     System.out.println("Driver added succesfully");
			    }
			    catch(Exception e1)
			     {
			      e1.printStackTrace();
			     }

			    }
			   

			
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton.setBounds(33, 506, 163, 33);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);   
		        new Dashboard().setVisible(true); 
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_1.setBounds(218, 506, 135, 33);
		contentPane.add(btnNewButton_1);
		
		JLabel lblNewLabel_8 = new JLabel("New label");
		lblNewLabel_8.setIcon(new ImageIcon("C:\\Users\\sayal\\Music\\luxury.jpg"));
		lblNewLabel_8.setBounds(377, 65, 450, 447);
		contentPane.add(lblNewLabel_8);

	}
}
