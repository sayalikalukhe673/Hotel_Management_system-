package Hotel;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Color;

public class Receptionist extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Receptionist frame = new Receptionist();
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
	public Receptionist() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 892, 592);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnNewButton = new JButton("Room");
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Room().setVisible(true);
			}
		});
		btnNewButton.setBounds(10, 63, 218, 32);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Department");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Department().setVisible(true);
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnNewButton_1.setBounds(10, 105, 218, 32);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("New button");
		btnNewButton_2.setBounds(10, 115, 84, 0);
		contentPane.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("All Employee Info");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new EmployeeInfo().setVisible(true);
			}
		});
		btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnNewButton_3.setBounds(10, 148, 218, 32);
		contentPane.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("Customer Info");
		btnNewButton_4.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new customerInfo().setVisible(true);
			}
		});
		btnNewButton_4.setBounds(10, 192, 218, 32);
		contentPane.add(btnNewButton_4);
		
		JButton btnNewButton_5 = new JButton("Manager Info");
		btnNewButton_5.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new ManagerInfo().setVisible(true);
			}
		});
		btnNewButton_5.setBounds(10, 235, 218, 32);
		contentPane.add(btnNewButton_5);
		
		JButton btnNewButton_6 = new JButton("Check Out");
		btnNewButton_6.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new CheckOut().setVisible(true);
			}
		});
		btnNewButton_6.setBounds(10, 283, 218, 32);
		contentPane.add(btnNewButton_6);
		
		JButton btnNewButton_7 = new JButton("Updete Status");
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new UpdateCheck().setVisible(true);
			}
		});
		btnNewButton_7.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnNewButton_7.setBounds(10, 328, 218, 32);
		contentPane.add(btnNewButton_7);
		
		JButton btnNewButton_8 = new JButton("Update Room Status");
		btnNewButton_8.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnNewButton_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new UpdateRoomStatus().setVisible(true);
			}
		});
		btnNewButton_8.setBounds(10, 375, 218, 32);
		contentPane.add(btnNewButton_8);
		
		JButton btnNewButton_9 = new JButton("Pick Up Service");
		btnNewButton_9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Pickup().setVisible(true);
			}
		});
		btnNewButton_9.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnNewButton_9.setBounds(10, 428, 218, 32);
		contentPane.add(btnNewButton_9);
		
		JButton btnNewButton_10 = new JButton("Serach Room");
		btnNewButton_10.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new SearchRoom().setVisible(true);
			}
		});
		btnNewButton_10.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnNewButton_10.setBounds(10, 472, 218, 32);
		contentPane.add(btnNewButton_10);
		
		JButton btnNewButton_11 = new JButton("Logout");
		btnNewButton_11.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new CheckOut().setVisible(true);
			}
		});
		btnNewButton_11.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnNewButton_11.setBounds(10, 514, 218, 31);
		contentPane.add(btnNewButton_11);
		
		JLabel lblNewLabel = new JLabel("New label");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\sayal\\Music\\chinese-asian-reception-team-hotel-front-desk-luxury-welcoming-guests-typical-gesture-sign-good-service-37385031.jpg"));
		lblNewLabel.setBounds(290, 33, 564, 485);
		contentPane.add(lblNewLabel);
		
		JButton btnNewButton_12 = new JButton("New customer form");
		btnNewButton_12.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				new NewCustomerForm().setVisible(true);

		    }
			
		});
		btnNewButton_12.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnNewButton_12.setBounds(10, 21, 211, 32);
		contentPane.add(btnNewButton_12);

	}
}
