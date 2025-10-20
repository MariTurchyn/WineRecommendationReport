package boundary;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

import control.ManufacturerManagement;
import control.WineManagement;

//Maria Abergel 345210470 Rema Naamneh 318695681 
public class ManufacturerManagerSystem extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtManID, txtManName, txtPhone, txtAddress, txtEmail;
	private WineManagerSystem wineManagerSystem;
	private List<String[]> manufacturers; // List of manufacturer data as String arrays
	private int currentIndex = 0;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		ManufacturerManagerSystem frame = new ManufacturerManagerSystem();
		frame.setVisible(true);

	}

	/**
	 * Create the frame.
	 */
	public ManufacturerManagerSystem() {
	    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Only close this window
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		// Labels and Text Fields for Manufacturer
		JLabel lblTitle = new JLabel("Wine Manufacturer System");
		lblTitle.setFont(new Font("Tw Cen MT", Font.BOLD, 20));
		lblTitle.setBounds(260, 20, 300, 30);
		contentPane.add(lblTitle);

		JLabel lblManID = new JLabel("Manufacturer ID:");
		lblManID.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblManID.setBounds(30, 70, 120, 20);
		contentPane.add(lblManID);

		txtManID = new JTextField();
		txtManID.setBounds(160, 70, 150, 20);
		txtManID.setEditable(false);
		contentPane.add(txtManID);

		JLabel lblManName = new JLabel("Name:");
		lblManName.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblManName.setBounds(30, 100, 120, 20);
		contentPane.add(lblManName);

		txtManName = new JTextField();
		txtManName.setBounds(160, 100, 150, 20);
		contentPane.add(txtManName);

		JLabel lblPhone = new JLabel("Phone:");
		lblPhone.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblPhone.setBounds(30, 130, 120, 20);
		contentPane.add(lblPhone);

		txtPhone = new JTextField();
		txtPhone.setBounds(160, 130, 150, 20);
		contentPane.add(txtPhone);

		JLabel lblAddress = new JLabel("Address:");
		lblAddress.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblAddress.setBounds(30, 160, 120, 20);
		contentPane.add(lblAddress);

		txtAddress = new JTextField();
		txtAddress.setBounds(160, 160, 150, 20);
		contentPane.add(txtAddress);

		JLabel lblEmail = new JLabel("Email:");
		lblEmail.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblEmail.setBounds(30, 190, 120, 20);
		contentPane.add(lblEmail);

		txtEmail = new JTextField();
		txtEmail.setBounds(160, 190, 150, 20);
		contentPane.add(txtEmail);

		// WineManagerSystem Panel
		wineManagerSystem = new WineManagerSystem();
		wineManagerSystem.setBounds(30, 230, 720, 272);
		contentPane.add(wineManagerSystem);

		// Navigation Buttons
		JButton btnPrevious = new JButton("Previous");
		btnPrevious.setBounds(90, 528, 100, 25);
		contentPane.add(btnPrevious);

		JButton btnNext = new JButton("Next");
		btnNext.setBounds(625, 528, 100, 25);
		contentPane.add(btnNext);

		JButton btnSave = new JButton("Save");
		btnSave.setBounds(364, 528, 100, 25);
		contentPane.add(btnSave);

		JButton btnDelete = new JButton("DeleteManufacturer");
		btnDelete.setBounds(200, 528, 154, 25);
		contentPane.add(btnDelete);

		JButton btnImportGefenData = new JButton("Import Gefen Data");
		btnImportGefenData.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnImportGefenData.setBounds(425, 70, 300, 37);
		contentPane.add(btnImportGefenData);

		JButton btnGenerateInventoryReport = new JButton("Generate Inventory Report");
		btnGenerateInventoryReport.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnGenerateInventoryReport.setBounds(425, 121, 300, 37);
		contentPane.add(btnGenerateInventoryReport);

		JButton btnAddManufacturer = new JButton("Add Manufacturer");
		btnAddManufacturer.setBounds(474, 528, 141, 25);
		contentPane.add(btnAddManufacturer);
		
		JButton btnImportWeeklyPurchase = new JButton("Import Weekly Purchase Report");
		btnImportWeeklyPurchase.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnImportWeeklyPurchase.setBounds(425, 173, 300, 37);
		contentPane.add(btnImportWeeklyPurchase);
		
		
		// Event Listeners
		btnPrevious.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (currentIndex > 0) {
					currentIndex--;
					loadManufacturerData();
				}
			}
		});

		btnNext.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (currentIndex < manufacturers.size() - 1) {
					currentIndex++;
					loadManufacturerData();
				}
			}
		});

		btnSave.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					String name = txtManName.getText();
					int phone = Integer.parseInt(txtPhone.getText());
					String address = txtAddress.getText();
					String email = txtEmail.getText();
					int manufacturerID = Integer.parseInt(txtManID.getText());

					boolean success = ManufacturerManagement.getInstance().updateManufacturer(manufacturerID, name,
							phone, address, email);

					if (success) {
						JOptionPane.showMessageDialog(null, "Manufacturer updated successfully.");
						loadManufacturers();
					} else {
						JOptionPane.showMessageDialog(null, "Failed to update manufacturer.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
				}
			}
		});

		btnDelete.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					int manufacturerID = Integer.parseInt(txtManID.getText());

					boolean success = ManufacturerManagement.getInstance().deleteManufacturer(manufacturerID);

					if (success) {
						JOptionPane.showMessageDialog(null, "Manufacturer deleted successfully.");
						loadManufacturers();
					} else {
						JOptionPane.showMessageDialog(null, "Failed to delete manufacturer.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
				}
			}
		});

		btnImportGefenData.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					// Import the Gefen data
					boolean success = ManufacturerManagement.getInstance().importGefenData();

					if (success) {
						// Reload the manufacturers
						loadManufacturers();

						// Generate the report (it already gets printed to the console)
						String report = ManufacturerManagement.getInstance().getLastGeneratedReport();

						// Display the report in the GUI using a scrollable dialog
						JTextArea textArea = new JTextArea(report);
						textArea.setEditable(false);
						JScrollPane scrollPane = new JScrollPane(textArea);
						scrollPane.setPreferredSize(new java.awt.Dimension(500, 400));

						JOptionPane.showMessageDialog(null, scrollPane, "Gefen Data Report",
								JOptionPane.INFORMATION_MESSAGE);
					} else {
						JOptionPane.showMessageDialog(null, "Failed to import Gefen data.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
				}
			}
		});

		btnGenerateInventoryReport.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					// Generate the report
					String report = ManufacturerManagement.getInstance().generateInventoryReport();

					// Display the report in a scrollable dialog
					JTextArea textArea = new JTextArea(report);
					textArea.setEditable(false);
					JScrollPane scrollPane = new JScrollPane(textArea);
					scrollPane.setPreferredSize(new java.awt.Dimension(500, 400));

					JOptionPane.showMessageDialog(null, scrollPane, "Inventory Report",
							JOptionPane.INFORMATION_MESSAGE);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
				}
			}
		});

		btnAddManufacturer.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				addManufacturer(); // Call addManufacturer method when the button is clicked
				loadManufacturers(); // Refresh the manufacturers list after adding a new one
			}
		});
		
		btnImportWeeklyPurchase.addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        try {
		            String report = ManufacturerManagement.getInstance().generateRandomWeeklyPurchaseReport();

		            // Display the report in a scrollable dialog
		            JTextArea textArea = new JTextArea(report);
		            textArea.setEditable(false);
		            JScrollPane scrollPane = new JScrollPane(textArea);
		            scrollPane.setPreferredSize(new java.awt.Dimension(500, 400));

		            JOptionPane.showMessageDialog(null, scrollPane, "Weekly Purchase Report", JOptionPane.INFORMATION_MESSAGE);
		        } catch (Exception ex) {
		            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
		        }
		    }
		});

		// Load Data
		loadManufacturers();
	}

	/**
	 * Load all manufacturers from the control layer.
	 */
	private void loadManufacturers() {
		manufacturers = ManufacturerManagement.getInstance().getManufacturersAsStringList();
		if (manufacturers.isEmpty()) {
			JOptionPane.showMessageDialog(null, "No manufacturers found.");
			clearManufacturerFields();
			wineManagerSystem.clearTable();
			return;
		}
		currentIndex = 0;
		loadManufacturerData();
	}

	private void clearManufacturerFields() {
		txtManID.setText("");
		txtManName.setText("");
		txtPhone.setText("");
		txtAddress.setText("");
		txtEmail.setText("");
	}

	/**
	 * Load data of the current manufacturer and its wines.
	 */
	private void loadManufacturerData() {
		if (manufacturers.isEmpty())
			return;

		String[] manufacturer = manufacturers.get(currentIndex);
		txtManID.setText(manufacturer[0]);
		txtManName.setText(manufacturer[1]);
		txtPhone.setText(manufacturer[2]);
		txtAddress.setText(manufacturer[3]);
		txtEmail.setText(manufacturer[4]);

		// Load wines for the current manufacturer
		int manufacturerID = Integer.parseInt(manufacturer[0]);
		wineManagerSystem.loadWineData(manufacturerID);
	}

	private void addManufacturer() {
		try {
			// Prompt the user to enter ManufacturerID
			int manufacturerID = Integer.parseInt(JOptionPane.showInputDialog("Enter Manufacturer ID:"));
			if (ManufacturerManagement.getInstance().isManufacturerIDExists(manufacturerID)) {
				JOptionPane.showMessageDialog(null, "Error: Manufacturer ID already exists. Please enter a unique ID.");
				return; // Exit the method to allow the user to try again
			}

			// Prompt the user to enter Manufacturer details
			String name = JOptionPane.showInputDialog("Enter Manufacturer Name:");
			if (name == null || name.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Error: Manufacturer Name cannot be empty.");
				return;
			}

			int phone;
			try {
				phone = Integer.parseInt(JOptionPane.showInputDialog("Enter Phone Number:"));
			} catch (NumberFormatException e) {
				JOptionPane.showMessageDialog(null, "Error: Invalid Phone Number. Please enter a valid number.");
				return;
			}

			String address = JOptionPane.showInputDialog("Enter Address:");
			if (address == null || address.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Error: Address cannot be empty.");
				return;
			}

			String email = JOptionPane.showInputDialog("Enter Email:");
			if (email == null || email.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Error: Email cannot be empty.");
				return;
			}

			// Add manufacturer using ManufacturerManagement
			boolean success = ManufacturerManagement.getInstance().addManufacturer(manufacturerID, name, phone, address,
					email);

			if (success) {
				JOptionPane.showMessageDialog(null, "Manufacturer added successfully!");
			} else {
				JOptionPane.showMessageDialog(null, "Failed to add manufacturer. Please check the inputs.");
			}
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
		}
	}

}
