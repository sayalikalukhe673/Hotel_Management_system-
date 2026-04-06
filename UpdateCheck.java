package Hotel;
import java.sql.*;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;
import java.awt.Color;
import javax.swing.ImageIcon;

public class UpdateCheck extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField ccustomer;
	private JTextField tfname;
	private JTextField tfcheckin;
	private JTextField tfpaid;
	private JTextField tfpending;
	protected Object check;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UpdateCheck frame = new UpdateCheck();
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
	public UpdateCheck() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 897, 584);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Update Status");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 27));
		lblNewLabel.setBounds(227, 10, 266, 26);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("customer id");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(27, 96, 111, 26);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Room Number");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(27, 150, 154, 26);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Name");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_3.setBounds(27, 206, 111, 26);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Checkin Time");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_4.setBounds(27, 264, 154, 26);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Amount Paid");
		lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_5.setBounds(27, 322, 141, 26);
		contentPane.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Pending Amount");
		lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_6.setBounds(27, 378, 186, 26);
		contentPane.add(lblNewLabel_6);
		
		JComboBox customer = new JComboBox();
		customer.setModel(new DefaultComboBoxModel(new String[] {"Aadhaar Card", "", "", "Passport", "", "", "Driving License", "", "", "Voter ID", "", "", "PAN Card"}));
		customer.setBounds(223, 99, 96, 20);
		contentPane.add(customer);
		
		ccustomer = new JTextField();
		ccustomer.setBounds(223, 147, 96, 18);
		contentPane.add(ccustomer);
		ccustomer.setColumns(10);
		
		tfname = new JTextField();
		tfname.setBounds(223, 203, 96, 18);
		contentPane.add(tfname);
		tfname.setColumns(10);
		
		tfcheckin = new JTextField();
		tfcheckin.setBounds(223, 261, 96, 18);
		contentPane.add(tfcheckin);
		tfcheckin.setColumns(10);
		
		tfpaid = new JTextField();
		tfpaid.setBounds(223, 319, 96, 18);
		contentPane.add(tfpaid);
		tfpaid.setColumns(10);
		
		tfpending = new JTextField();
		tfpending.setBounds(223, 375, 96, 18);
		contentPane.add(tfpending);
		tfpending.setColumns(10);
		
		JButton btnNewButton = new JButton("Check");
		btnNewButton.addActionListener(new ActionListener() {
			private JLabel tfroom;
			private Object update;
			private String deposit;

			public void actionPerformed(ActionEvent e) {
				
				if(e.getSource() == check) {

				    String id = ccustomer.getSelectedTextColor().toString();
				    String query = "select * from customer where number='" + id + "'";

				    try {
				        conn c = new conn();
				        ResultSet rs = c.st.executeQuery(query);

				        while(rs.next()) {

				            tfroom.setText(rs.getString("room"));
				            tfname.setText(rs.getString("name"));
				            tfcheckin.setText(rs.getString("check"));
				            tfpaid.setText(rs.getString("deposite"));

				        }

				        ResultSet rs2 = c.st.executeQuery("select * from room where roomnumber ='"+ tfroom.getText() +"'");

				        while(rs2.next()) {

				            String price = rs2.getString("price");
				            int amountPaid = Integer.parseInt(price) - Integer.parseInt(tfpaid.getText());
				            tfpending.setText("" + amountPaid);

				        }

				    } catch(Exception e1) {
				        e1.printStackTrace();
				    }

				} else if(e.getSource() == update) {
					String number=ccustomer.getSelectedText();
					String room=tfroom.getText();
					String name=tfname.getText();
					String checkin=tfcheckin.getText();
					String deposite=tfpaid.getText();
					try {
						conn c=new conn() ;
						c.st.executeUpdate("update customer set room ='"+room+"',name ='"+name+"',checkintime ='"+checkin+"',deposit ='"+deposit+"'");
						JOptionPane.showMessageDialog(null,"Data update successfully");
						setVisible(false);
					}catch(Exception e1){
						e1.printStackTrace();
						
					}

				} else {

				}

				

			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 21));
		btnNewButton.setBounds(27, 491, 111, 27);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Update");
		btnNewButton_1.addActionListener(new ActionListener() {
			private JLabel tfroom;
			private Object update;
			private JLabel tname;

			public void actionPerformed(ActionEvent e) {
				
				if(e.getSource() == check)
				{
				    String id = customer.getSelectedItem().toString();
				    String query = "select * from customer where number='" + id + "'";

				    try
				    {
				        conn c = new conn();
				        ResultSet rs = c.st.executeQuery(query);

				        while(rs.next())
				        {
				            tfroom.setText(rs.getString("room"));
				            tname.setText(rs.getString("name"));
				            tfcheckin.setText(rs.getString("checkintime"));
				            tfpaid.setText(rs.getString("deposite"));
				        }

				        ResultSet rs2 = c.st.executeQuery(
				            "select * from room where roomnumber='" + tfroom.getText() + "'"
				        );

				        while(rs2.next())
				        {
				            String price = rs2.getString("price");
				            int amountPaid = Integer.parseInt(price) - Integer.parseInt(tfpaid.getText());
				            tfpending.setText("" + amountPaid);
				        }
				    }
				    catch(Exception e2)
				    {
				        e2.printStackTrace();
				    }
				}

				else if(e.getSource() == update)
				{
				    String number = ccustomer.getSelectedText().toString();
				    String room = tfroom.getText();
				    String name = tfname.getText();
				    String checkin = tfcheckin.getText();
				    String deposite = tfpaid.getText();

				    try
				    {
				        conn c = new conn();

				        c.st.executeUpdate(
				            "update customer set room='" + room +
				            "', name='" + name +
				            "', checkintime='" + checkin +
				            "', deposite='" + deposite +
				            "' where number='" + number + "'"
				        );

				        JOptionPane.showMessageDialog(null, "Data updated successfully");
				        setVisible(false);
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
		btnNewButton_1.setBounds(191, 491, 111, 27);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Back");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);   // current Room form close
		        new Receptionist().setVisible(true);  // Reception form open
			}
		});
		btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_2.setBounds(358, 491, 124, 27);
		contentPane.add(btnNewButton_2);
		
		JLabel lblNewLabel_7 = new JLabel("New label");
		lblNewLabel_7.setIcon(new ImageIcon("C:\\Users\\sayal\\Music\\images.png"));
		lblNewLabel_7.setBounds(397, 53, 462, 411);
		contentPane.add(lblNewLabel_7);

	}
}
