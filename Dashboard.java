package Hotel;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JMenuBar;
import javax.swing.JPopupMenu;
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JMenuItem;
import javax.swing.JMenu;
import javax.swing.JCheckBoxMenuItem;

public class Dashboard extends JFrame {

	private static final long serialVersionUID = 1L;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Dashboard frame = new Dashboard();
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
	public Dashboard() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 742, 573);
		getContentPane().setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("HEARTLY WELCOME'S TO OUR SEVEN STAR ROYAL HOTEL");
		lblNewLabel_1.setBounds(59, 60, 645, 72);
		lblNewLabel_1.setForeground(new Color(0, 0, 0));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		getContentPane().add(lblNewLabel_1);
		
		
		
		JLabel lblNewLabel = new JLabel("New label");
		lblNewLabel.setBounds(10, 0, 708, 536);
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\sayal\\OneDrive\\Pictures\\new dashboard.jpg"));
		getContentPane().add(lblNewLabel);
		
		/*JMenuBar mb=new JMenuBar();
		mb.setBounds(0,0,1550,30);
		image.add(mb);



		JMenu hotel =new JMenu("HOTEL MANAGEMENT");
		hotel.setForeground(Color.red);
		mb.add(hotel);

		JMenu reception=new JMenu("RECEPTION");
		hotel.add(reception);

		JMenu  admin=new JMenu("ADMIN");
		admin.setForeground(Color.blue);
		mb.add(admin);



		JMenuItem addemployee=new JMenuItem("ADD EMPLOYEE");
		admin.add(addemployee);


		JMenuItem addriver=new JMenuItem("ADD DRIVER");
		admin.add(addriver);


		JMenuItem addroom=new JMenuItem("ADD ROOM");
		admin.add(addroom);*/
		JMenuBar mb = new JMenuBar();
		setJMenuBar(mb);

		JMenu hotel = new JMenu("HOTEL MANAGEMENT");
		hotel.setForeground(Color.red);
		mb.add(hotel);

		
		
		JMenu reception = new JMenu("RECEPTION");
		hotel.add(reception);

		JMenuItem receptionForm = new JMenuItem("RECEPTION FORM");
		reception.add(receptionForm);

		receptionForm.addActionListener(e -> {
		    new Receptionist().setVisible(true);
		});


		JMenu admin = new JMenu("ADMIN");
		admin.setForeground(Color.blue);
		mb.add(admin);

		JMenuItem addemployee = new JMenuItem("ADD EMPLOYEE");
		admin.add(addemployee);
		
		addemployee.addActionListener(e -> {
		    new AddEmployee().setVisible(true);
		});

		JMenuItem addriver = new JMenuItem("ADD DRIVER");
		admin.add(addriver);
		
		addriver.addActionListener(e -> {
		    new AddDriver().setVisible(true);
		});

		JMenuItem addroom = new JMenuItem("ADD ROOM");
		admin.add(addroom);
		addroom.addActionListener(e -> {
		    new AddRoom().setVisible(true);
		});






	}
	private static void addPopup(Component component, final JPopupMenu popup) {
	}
}
