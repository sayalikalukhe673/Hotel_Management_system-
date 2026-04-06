package Hotel;
import java.sql.*;
import java.util.EventObject;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import net.proteanit.sql.DbUtils;

import javax.swing.JScrollPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.AbstractButton;
import javax.swing.DefaultComboBoxModel;
import java.awt.Color;
import javax.swing.JCheckBox;

public class SearchRoom extends JFrame {
	

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;

	protected JComboBox bed_type;

	protected AbstractButton available;
	


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SearchRoom frame = new SearchRoom();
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
	public SearchRoom() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 907, 588);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(21, 156, 827, 93);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setFont(new Font("Tahoma", Font.BOLD, 10));
		scrollPane.setViewportView(table);
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null, null},
				{null, null, null, null, null},
				{null, null, null, null, null},
			},
			new String[] {
				"Room Number", "Availability", "status", "price", "bed type"
			}
		));
		
		JButton btnNewButton = new JButton("Search");
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try
				{
				  conn c=new conn();
				  String selectedBed = bed_type.getSelectedItem().toString();

				  String query = "SELECT * FROM room WHERE bed_type = '"+selectedBed+"'";

				  ResultSet rs = c.st.executeQuery(query);
				  //ResultSet rs=c.st.executeQuery("select * from Room");
				  
				  table.setModel(DbUtils.resultSetToTableModel(rs));
				 
				}
				catch(Exception e1)
				{
				 e1.printStackTrace();
				}

			}
		});
		btnNewButton.setBounds(21, 474, 135, 27);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_2 = new JButton("Back");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);   // current Room form close
		        new Receptionist().setVisible(true);  // Reception form open
			}
		});
		btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_2.setBounds(375, 474, 145, 27);
		contentPane.add(btnNewButton_2);
		
		JLabel lblNewLabel = new JLabel("Search For Rooms");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel.setBounds(200, 21, 241, 20);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Bed type");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_1.setBounds(35, 89, 121, 20);
		contentPane.add(lblNewLabel_1);
		
		
		bed_type = new JComboBox();
		bed_type.setModel(new DefaultComboBoxModel(
		    new String[] {"single bed", "Double bed", "king bed", "queen bed", "Twin bed"}));
		bed_type.setBounds(186, 93, 92, 20);
		contentPane.add(bed_type);

		
		JLabel lblNewLabel_2 = new JLabel("Only display available");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_2.setBounds(630, 91, 206, 20);
		contentPane.add(lblNewLabel_2);
		
		JButton btnNewButton_1 = new JButton("submit");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				
				try {
		            String query1 = "select * from room where bed_type = '"+bed_type.getSelectedItem()+"'";
		            String query2 = "select * from room where availability = 'Available' AND bed_type = '"+bed_type.getSelectedItem()+"'";
		            
		            conn conn = new conn();
		            ResultSet rs;
		            
		            if(available.isSelected()) {
		                rs = conn.st.executeQuery(query2);
		            } else {
		                rs = conn.st.executeQuery(query1);
		            }
		            table.setModel(DbUtils.resultSetToTableModel(rs));
		        } catch(Exception e1) {
		            e1.printStackTrace();
		        }
				
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_1.setBounds(181, 474, 152, 27);
		contentPane.add(btnNewButton_1);
		
		JCheckBox checkBox = new JCheckBox("New check box");
		checkBox.setBounds(576, 93, 32, 20);
		contentPane.add(checkBox);

	}
}
