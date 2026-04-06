package Hotel;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import java.awt.Color;
import javax.swing.ImageIcon;

public class CheckOut extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField lblroomnumber;
	private JTextField lblcheckin;
	private JTextField textField_2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CheckOut frame = new CheckOut();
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
	public CheckOut() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 911, 584);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("CheckOut");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel.setBounds(162, 39, 173, 28);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Customer id");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(35, 126, 112, 22);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Room Number");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(29, 195, 138, 22);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Checkin time");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_3.setBounds(29, 265, 138, 22);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("CheckOut Time");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_4.setBounds(29, 337, 138, 22);
		contentPane.add(lblNewLabel_4);
		
		JComboBox ccustomer = new JComboBox();
		ccustomer.setModel(new DefaultComboBoxModel(new String[] {"100001", "100245", "100389", "100567", "100890", "101234", "102345", "103456", "104567", "105678"}));
		ccustomer.setBounds(227, 131, 129, 20);
		contentPane.add(ccustomer);
		
		lblroomnumber = new JTextField();
		lblroomnumber.setBounds(227, 211, 129, 18);
		contentPane.add(lblroomnumber);
		lblroomnumber.setColumns(10);
		
		lblcheckin = new JTextField();
		lblcheckin.setBounds(227, 270, 129, 22);
		contentPane.add(lblcheckin);
		lblcheckin.setColumns(10);
		
		textField_2 = new JTextField();
		textField_2.setBounds(227, 342, 129, 22);
		contentPane.add(textField_2);
		textField_2.setColumns(10);
		
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a");
		textField_2.setText(dtf.format(now));

		
		JButton btnNewButton = new JButton("CheckOut");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String Query1 = "delete from customer where number = '"+ccustomer.getSelectedItem()+"'";

				String query2 = "update room set availability ='Available' where roomnumber = '"+lblroomnumber.getText()+"'";
				try {
					conn c=new conn();
					c.st.executeUpdate(Query1);
					c.st.executeUpdate(query2);
					JOptionPane.showMessageDialog(null,"Checkout done");
					
					
				}catch(Exception e3) {
					e3.printStackTrace();
					
				}
			
				
				

					}
					
					
				
		
				
			
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton.setBounds(35, 402, 156, 33);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);   // current Room form close
		        new Receptionist().setVisible(true);  // Reception form open
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_1.setBounds(214, 402, 121, 33);
		contentPane.add(btnNewButton_1);
		
		try {
			conn c=new conn();
			ResultSet rs = c.st.executeQuery("select * from customer");
			while(rs.next()) {
				
				ccustomer.addItem(rs.getString("number"));

			lblroomnumber.setText(rs.getString("room_number"));
			lblcheckin.setText(rs.getString("status"));
			}
		}
			catch(Exception e7) {
				e7.printStackTrace();
				}
		
		JLabel lblNewLabel_5 = new JLabel("New label");
		lblNewLabel_5.setIcon(new ImageIcon("C:\\Users\\sayal\\Music\\images (1).jpg"));
		lblNewLabel_5.setBounds(383, 53, 487, 413);
		contentPane.add(lblNewLabel_5);

	}
}
