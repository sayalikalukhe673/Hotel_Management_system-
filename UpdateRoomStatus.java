package Hotel;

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

public class UpdateRoomStatus extends JFrame {
	ResultSet rs;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tfroom;
	private JTextField tfavaila;
	private JTextField tfstatus;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UpdateRoomStatus frame = new UpdateRoomStatus();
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
	public UpdateRoomStatus() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 910, 596);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Update Room Status");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel.setBounds(100, 26, 362, 27);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("customer id");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(38, 122, 115, 19);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Room Number");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(38, 201, 152, 19);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Availability");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_3.setBounds(38, 275, 104, 19);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Cleaning status");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_4.setBounds(49, 347, 141, 27);
		contentPane.add(lblNewLabel_4);
		
		JComboBox ccustomer = new JComboBox();
		ccustomer.setModel(new DefaultComboBoxModel(new String[] {"Aadhar card", "pan card", "voting card"}));
		ccustomer.setBounds(229, 125, 91, 20);
		contentPane.add(ccustomer);
		
		tfroom = new JTextField();
		tfroom.setBounds(229, 202, 96, 18);
		contentPane.add(tfroom);
		tfroom.setColumns(10);
		
		tfavaila = new JTextField();
		tfavaila.setBounds(229, 279, 96, 18);
		contentPane.add(tfavaila);
		tfavaila.setColumns(10);
		
		tfstatus = new JTextField();
		tfstatus.setBounds(229, 355, 96, 18);
		contentPane.add(tfstatus);
		tfstatus.setColumns(10);
		
		JButton btnNewButton = new JButton("check");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton.setBounds(25, 494, 134, 27);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Update");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//if(e.getSource()==check)
				if(e.getSource()==btnNewButton)

			     {
			       
					String id = (String) ccustomer.getSelectedItem();
					String query = "select * from customer where number='" + id + "'";

				   try
			        {
			          conn c=new conn();
			          
			          ResultSet rs = c.st.executeQuery(query);

			           while(rs.next())
			           {
			             tfroom.setText(rs.getString("room"));
			             
			           }
			           ResultSet rs2=c.st.executeQuery("select * from room where roomnumber='"+tfroom.getText()+"'");
			           while(rs2.next())
			           {
			             tfavaila.setText(rs2.getString("availability"));
			             tfstatus.setText(rs2.getString("cleaning_status"));
			           }
			        }
			         catch(Exception e4)
			           {
			             e4.printStackTrace();
			           }
			        }
			       //else if(e.getSource()==Update)
				   else if(e.getSource()==btnNewButton_1)

			        {
			          //String number=ccustomer.getSelected();
			    	   String number = (String) ccustomer.getSelectedItem();
			          String room=tfroom.getText();
			          String available=tfavaila.getText();
			          String status=tfstatus.getText();
			           
			           try
			           {
			              conn c=new conn();
			              c.st.executeUpdate("update room set availability='"+available+"' , availability='"+status+"'where roomnumber='"+room+"'");
			             JOptionPane.showMessageDialog(null,"Data update succesfully");
			             setVisible(false);
			             //new Reception();
			      
			           }
			            catch(Exception e1)
			             {
			               e1.printStackTrace();
			             }
			 
			        }
			       else
			        {
			        }
			     }

			
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_1.setBounds(230, 494, 127, 27);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Back");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);   // current Room form close
		        new Receptionist().setVisible(true);  // Reception form open
			}
		});
		btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_2.setBounds(430, 494, 119, 27);
		contentPane.add(btnNewButton_2);
		
		JLabel lblNewLabel_5 = new JLabel("New label");
		lblNewLabel_5.setIcon(new ImageIcon("C:\\Users\\sayal\\Music\\Hotel-Distribution-Channels.png"));
		lblNewLabel_5.setBounds(391, 36, 471, 391);
		contentPane.add(lblNewLabel_5);

	}

}
