package boundary;
//Maria Abergel 345210470 Rema Naamneh 318695681 

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainScreen extends JFrame {

	private static final long serialVersionUID = 1L;

	public MainScreen() {
		setTitle("Wine Management System");
		setSize(725, 640);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null); // Center the window
		getContentPane().setLayout(new BorderLayout(10, 10));

		JPanel backgroundPanel = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				ImageIcon originalIcon = new ImageIcon(getClass().getResource("/resources/background2.jpg"));
				if (originalIcon.getImage() != null) {
					// Get image and panel dimensions
					int panelWidth = getWidth();
					int panelHeight = getHeight();

					// Draw the image scaled to fit the panel
					g.drawImage(originalIcon.getImage(), 0, 0, panelWidth, panelHeight, this);
				} else {
					System.err.println("Background image not found or invalid path!");
				}
			}
		};

		backgroundPanel.setLayout(null); // Set layout for absolute positioning
		setContentPane(backgroundPanel);

		// Buttons Panel (Placed on top of the image)
		JPanel buttonPanel = new JPanel();
		buttonPanel.setOpaque(false); // Make panel transparent
		backgroundPanel.add(buttonPanel);
		buttonPanel.setBounds(0, 0, 725, 640); // Set bounds relative to the background
		buttonPanel.setLayout(null);

		// Buttons
		JButton btnManufacturerManager = new JButton("Manage Manufacturer System");
		btnManufacturerManager.setBackground(new Color(255, 255, 255));
		btnManufacturerManager.setBounds(193, 425, 366, 85);
		btnManufacturerManager.setFont(new Font("Baskerville Old Face", Font.PLAIN, 20));
		buttonPanel.add(btnManufacturerManager);

		JButton btnWineInputDetails = new JButton("Generate Wine Recommendation Report");
		btnWineInputDetails.setBackground(new Color(255, 255, 255));
		btnWineInputDetails.setBounds(193, 319, 366, 85);
		btnWineInputDetails.setFont(new Font("Baskerville Old Face", Font.PLAIN, 20));
		buttonPanel.add(btnWineInputDetails);

		// Title
		JLabel lblTitle = new JLabel("Welcome to the Wine Management System");
		lblTitle.setBackground(SystemColor.desktop);
		lblTitle.setForeground(new Color(255, 255, 255));
		lblTitle.setBounds(10, 40, 711, 34);
		lblTitle.setFont(new Font("Baskerville Old Face", Font.BOLD, 26));
		lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
		buttonPanel.add(lblTitle);

		// Event Listeners
		btnManufacturerManager.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// Open Manufacturer Manager System
				ManufacturerManagerSystem manufacturerManagerSystem = new ManufacturerManagerSystem();
				manufacturerManagerSystem.setVisible(true);
			}
		});

		btnWineInputDetails.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// Open Wine Input Details Screen
				InputWineDetails inputWineDetails = new InputWineDetails();
				inputWineDetails.setVisible(true);
			}
		});
	}

	// Main method to run the application
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			MainScreen mainScreen = new MainScreen();
			mainScreen.setVisible(true);
		});
	}
}
