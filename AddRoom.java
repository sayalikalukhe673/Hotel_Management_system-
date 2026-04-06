package Hotel;
import java.sql.*;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import java.awt.Color;

public class AddRoom extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tfroom;
	private JTextField tfprice;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddRoom frame = new AddRoom();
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
	public AddRoom() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 864, 592);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Add Rooms");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel.setBounds(273, 22, 177, 28);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Room Number");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(29, 87, 137, 28);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Available");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(29, 153, 114, 27);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Cleaning Status");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_3.setBounds(29, 219, 137, 27);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Price");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_4.setBounds(29, 283, 114, 28);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Bed Type");
		lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_5.setBounds(29, 349, 114, 27);
		contentPane.add(lblNewLabel_5);
		
		tfroom = new JTextField();
		tfroom.setBounds(212, 89, 108, 26);
		contentPane.add(tfroom);
		tfroom.setColumns(10);
		
		JComboBox availablecombo = new JComboBox();
		availablecombo.setModel(new DefaultComboBoxModel(new String[] {"Available", "Not Available"}));
		availablecombo.setBounds(212, 154, 108, 26);
		contentPane.add(availablecombo);
		
		JComboBox cleancombo = new JComboBox();
		cleancombo.setModel(new DefaultComboBoxModel(new String[] {"Clean", "Dirty", "In Progress"}));
		cleancombo.setBounds(212, 219, 108, 26);
		contentPane.add(cleancombo);
		
		tfprice = new JTextField();
		tfprice.setBounds(212, 283, 108, 26);
		contentPane.add(tfprice);
		tfprice.setColumns(10);
		
		JComboBox typecombo = new JComboBox();
		typecombo.setModel(new DefaultComboBoxModel(new String[] {"Single Bed", "Double Bed", "Twin Bed", "Queen Bed", "King Bed"}));
		typecombo.setBounds(212, 353, 103, 26);
		contentPane.add(typecombo);
		
		JButton btnNewButton = new JButton("Add Room");
		btnNewButton.setBackground(new Color(255, 255, 255));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			      String roomnumber=tfroom.getText();
			      String availability=(String) availablecombo.getSelectedItem();
			      String status=(String) cleancombo.getSelectedItem();
			      String price=tfprice.getText();
			      String type=(String) typecombo.getSelectedItem();
			    try
			    {
			     conn con=new conn();
			     String str="insert into room values('"+roomnumber+"','"+availability+"','"+status+"','"+price+"','"+type+"')";
			   con.st.executeUpdate(str);
			    JOptionPane.showMessageDialog(null,"new room added succesfully");
			       setVisible(false);
			   System.out.println("rooms add succesfully");
			    }
			    catch(Exception e1)
			     {
			      e1.printStackTrace();
			     }

			   

			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNewButton.setBounds(10, 451, 142, 32);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Back");
		btnNewButton_1.setBackground(new Color(255, 255, 255));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);   
		        new Dashboard().setVisible(true); 
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNewButton_1.setBounds(176, 451, 139, 32);
		contentPane.add(btnNewButton_1);
		
		JLabel lblNewLabel_6 = new JLabel("New label");
		lblNewLabel_6.setIcon(new ImageIcon("C:\\Users\\sayal\\Music\\jpg.png"));
		lblNewLabel_6.setBounds(375, 95, 454, 424);
		contentPane.add(lblNewLabel_6);

	}

}
