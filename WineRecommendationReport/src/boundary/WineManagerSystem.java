package boundary;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import control.WineManagement;
import entity.SweetnessLevel;
//Maria Abergel 345210470 Rema Naamneh 318695681 

public class WineManagerSystem extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTable table;
	private int manufacturerID;

	public WineManagerSystem() {
		setLayout(new BorderLayout(10, 10)); // Use BorderLayout for scalable design

		// Title
		JLabel lblTitle = new JLabel("Wines List");
		lblTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
		add(lblTitle, BorderLayout.NORTH);

		// Table
		table = new JTable();
		table.setFillsViewportHeight(true);
		table.setModel(new DefaultTableModel(new Object[][] {},
				new String[] { "Name", "Wine ID", "Description", "Production Year", "Price", "Sweetness Level" }) {
			Class[] columnTypes = new Class[] { String.class, Integer.class, String.class, Integer.class, Double.class,
					String.class };

			@Override
			public Class getColumnClass(int columnIndex) {
				return columnTypes[columnIndex];
			}

			@Override
			public boolean isCellEditable(int row, int column) {
				return false; // Disable cell editing
			}
		});

		JScrollPane scrollPane = new JScrollPane(table);
		add(scrollPane, BorderLayout.CENTER);

		// Buttons Panel
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

		JButton btnAddWine = new JButton("Add Wine");
		btnAddWine.setFont(new Font("Tahoma", Font.PLAIN, 14));
		buttonPanel.add(btnAddWine);

		JButton btnUpdateWine = new JButton("Update Wine");
		btnUpdateWine.setFont(new Font("Tahoma", Font.PLAIN, 14));
		buttonPanel.add(btnUpdateWine);

		JButton btnDeleteWine = new JButton("Delete Wine");
		btnDeleteWine.setFont(new Font("Tahoma", Font.PLAIN, 14));
		buttonPanel.add(btnDeleteWine);

		add(buttonPanel, BorderLayout.SOUTH);

		// Add functionality
		btnAddWine.addActionListener(e -> addWine());
		btnUpdateWine.addActionListener(e -> updateWine());
		btnDeleteWine.addActionListener(e -> deleteWine());
	}

	private void addWine() {
	    try {
	        String wineName = JOptionPane.showInputDialog("Enter Wine Name:");
	        if (wineName == null || wineName.isEmpty()) return;

	        String description = JOptionPane.showInputDialog("Enter Wine Description:");
	        if (description == null || description.isEmpty()) return;

	        int productionYear = Integer.parseInt(JOptionPane.showInputDialog("Enter Production Year:"));
	        double price = Double.parseDouble(JOptionPane.showInputDialog("Enter Price:"));

	        // Sweetness Level ComboBox
	        JComboBox<SweetnessLevel> comboBox = new JComboBox<>(SweetnessLevel.values());
	        comboBox.setSelectedIndex(0); // Default selection

	        int result = JOptionPane.showConfirmDialog(null, comboBox, "Select Sweetness Level",
	                JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

	        if (result != JOptionPane.OK_OPTION) return; // User canceled
	        SweetnessLevel sweetnessLevel = (SweetnessLevel) comboBox.getSelectedItem();

	        // Inventory Selection
	        String[] inventoryOptions = WineManagement.getInstance().getInventoryIDs();
	        JComboBox<String> inventoryComboBox = new JComboBox<>(inventoryOptions);

	        result = JOptionPane.showConfirmDialog(null, inventoryComboBox, "Select Inventory ID",
	                JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

	        if (result != JOptionPane.OK_OPTION) return; // User canceled
	        int inventoryID = Integer.parseInt((String) inventoryComboBox.getSelectedItem());

	        // Call WineManagement.addWine with correct parameters
	        boolean success = WineManagement.getInstance().addWine(
	                wineName, description, productionYear, price, sweetnessLevel, manufacturerID, inventoryID);

	        if (success) {
	            JOptionPane.showMessageDialog(null, "Wine added successfully!");
	            loadWineData(manufacturerID);
	        } else {
	            JOptionPane.showMessageDialog(null, "Failed to add wine.");
	        }
	    } catch (Exception ex) {
	        JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
	    }
	}


	// Update the selected wine entry

	private void updateWine() {
	    try {
	        int selectedRow = table.getSelectedRow();
	        if (selectedRow == -1) {
	            JOptionPane.showMessageDialog(null, "No wine selected.");
	            return;
	        }

	        DefaultTableModel model = (DefaultTableModel) table.getModel();
	        int wineID = Integer.parseInt(model.getValueAt(selectedRow, 1).toString());

	        // Fetch existing data from the table
	        String wineName = JOptionPane.showInputDialog("Enter new Wine Name:", model.getValueAt(selectedRow, 0));
	        if (wineName == null || wineName.isEmpty()) return;

	        String description = JOptionPane.showInputDialog("Enter new Description:", model.getValueAt(selectedRow, 2));
	        if (description == null || description.isEmpty()) return;

	        int productionYear = Integer.parseInt(
	            JOptionPane.showInputDialog("Enter new Production Year:", model.getValueAt(selectedRow, 3))
	        );

	        double price = Double.parseDouble(
	            JOptionPane.showInputDialog("Enter new Price:", model.getValueAt(selectedRow, 4))
	        );

	        // Sweetness Level ComboBox
	        JComboBox<SweetnessLevel> comboBox = new JComboBox<>(SweetnessLevel.values());
	        SweetnessLevel currentLevel = SweetnessLevel.fromString(model.getValueAt(selectedRow, 5).toString());
	        comboBox.setSelectedItem(currentLevel);

	        int result = JOptionPane.showConfirmDialog(null, comboBox, "Select New Sweetness Level",
	                JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

	        if (result != JOptionPane.OK_OPTION) return; // User canceled
	        SweetnessLevel sweetnessLevel = (SweetnessLevel) comboBox.getSelectedItem();

	        // Inventory Selection (Optional, not tied to the table)
	        String[] inventoryOptions = WineManagement.getInstance().getInventoryIDs();
	        JComboBox<String> inventoryComboBox = new JComboBox<>(inventoryOptions);

	        result = JOptionPane.showConfirmDialog(null, inventoryComboBox, "Select New Inventory ID",
	                JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

	        if (result != JOptionPane.OK_OPTION) return; // User canceled
	        int inventoryID = Integer.parseInt((String) inventoryComboBox.getSelectedItem());

	        // Update the wine in the database
	        boolean success = WineManagement.getInstance().updateWine(
	            wineID, wineName, description, productionYear, price, sweetnessLevel.getLabel(), manufacturerID, inventoryID
	        );

	        if (success) {
	            JOptionPane.showMessageDialog(null, "Wine updated successfully!");
	            loadWineData(manufacturerID);
	        } else {
	            JOptionPane.showMessageDialog(null, "Failed to update wine.");
	        }
	    } catch (Exception ex) {
	        JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
	    }
	}




	// Delete the selected wine entry

	private void deleteWine() {
		try {
			int selectedRow = table.getSelectedRow();
			if (selectedRow == -1) {
				JOptionPane.showMessageDialog(null, "No wine selected.");
				return;
			}

			DefaultTableModel model = (DefaultTableModel) table.getModel();
			int wineID = Integer.parseInt(model.getValueAt(selectedRow, 1).toString());

			boolean success = WineManagement.getInstance().deleteWine(wineID);

			if (success) {
				JOptionPane.showMessageDialog(null, "Wine deleted successfully!");
				loadWineData(manufacturerID);
			} else {
				JOptionPane.showMessageDialog(null, "Failed to delete wine.");
			}
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
		}
	}
	// Load wine data for a given manufacturer ID

	public void loadWineData(int manufacturerID) {
		this.manufacturerID = manufacturerID;
		clearTable();
		WineManagement.getInstance().getWines(manufacturerID).forEach(wine -> {
			DefaultTableModel model = (DefaultTableModel) table.getModel();
			model.addRow(new Object[] { wine.getWineName(), wine.getWineID(), wine.getDescription(),
					wine.getProductionYear(), wine.getPricePerBottle(), wine.getSweetnessLevel() });
		});
	}
	// Clear all rows from the wine table

	public void clearTable() {
		DefaultTableModel model = (DefaultTableModel) table.getModel();
		model.setRowCount(0);
	}
	// Get the table component

	public JTable getTable() {
		return table;
	}
}
