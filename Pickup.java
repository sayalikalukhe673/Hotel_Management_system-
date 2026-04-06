package Hotel;
import java.sql.*;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import net.proteanit.sql.DbUtils;

import javax.swing.JScrollPane;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.AbstractButton;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JCheckBox;
import java.awt.Color;

public class Pickup extends JFrame {
	ResultSet rs;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	



	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Pickup frame = new Pickup();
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
	public Pickup() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 985, 562);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnNewButton = new JButton("submit");
		btnNewButton.setBounds(184, 488, 114, 27);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);   // current Room form close
		        new Receptionist().setVisible(true);  // Reception form open
			}
		});
		btnNewButton_1.setBounds(346, 488, 105, 27);
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		contentPane.add(btnNewButton_1);
		
		JLabel lblNewLabel = new JLabel("Pickup Service");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel.setBounds(319, 27, 223, 21);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("car type");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_1.setBounds(40, 79, 94, 21);
		contentPane.add(lblNewLabel_1);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Sedan", "Swift", "Dzire", "Baleno", "Ertiga", "Creta", "Venue", "i20", "Verna", "Alcaza", "Brezza", "SUV", "Hatchback", "MiniLuxury", "Convertible", "Van", "Tempo", " Traveller", "ElectricHybrid", "swift"}));
		comboBox.setBounds(184, 83, 94, 20);
		contentPane.add(comboBox);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(40, 121, 853, 190);
		contentPane.add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null, null, null, null},
				{null, null, null, null, null, null, null},
				{null, null, null, null, null, null, null},
			},
			new String[] {
				"name", "Age", "Gender", "company", "Brand", "Availability", "Location"
			}
		));
		
		JLabel lblNewLabel_2 = new JLabel("Only display available");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_2.setBounds(446, 79, 269, 27);
		contentPane.add(lblNewLabel_2);
		
		JCheckBox chckbxNewCheckBox = new JCheckBox("New check box");
		chckbxNewCheckBox.setBounds(417, 81, 23, 20);
		contentPane.add(chckbxNewCheckBox);
		
		JButton btnNewButton_2 = new JButton("Pickup");
		btnNewButton_2.addActionListener(new ActionListener() {
		

		

			public void actionPerformed(ActionEvent e) {
				
				try {
				    conn c = new conn();

				    String carType = comboBox.getSelectedItem().toString();

				    String query = "select * from driver where brand = '"+carType+"'";

				    ResultSet rs = c.st.executeQuery(query);

				    if(rs != null) {
				        table.setModel(DbUtils.resultSetToTableModel(rs));
				    } else {
				        JOptionPane.showMessageDialog(null, "No Data Found");
				    }

				} catch(Exception ex) {
				    ex.printStackTrace();
				}

			    }
				
				
				
			
		});
		btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_2.setBounds(28, 488, 114, 27);
		contentPane.add(btnNewButton_2);

	}
}
