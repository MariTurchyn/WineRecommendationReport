package boundary;
//Maria Abergel 345210470 Rema Naamneh 318695681 

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.util.Map;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import control.WineRecommendationController;

public class InputWineDetails extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				InputWineDetails frame = new InputWineDetails();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public InputWineDetails() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Only close this window
		setBounds(100, 100, 600, 400); // Set the window size to be larger
		setLocationRelativeTo(null); // Center the window on the screen

		contentPane = new JPanel();
		contentPane.setBackground(new Color(204, 204, 204));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblTitle = new JLabel("Please choose Wine preferences:");
		lblTitle.setBounds(10, 20, 400, 20);
		lblTitle.setFont(new Font("Baskerville Old Face", Font.BOLD, 20)); // Larger font
		contentPane.add(lblTitle);

		JLabel lblWineType = new JLabel("Wine Type:");
		lblWineType.setBounds(50, 60, 100, 20);
		lblWineType.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		contentPane.add(lblWineType);

		JLabel lblFoodPairing = new JLabel("Food Pairing:");
		lblFoodPairing.setBounds(50, 140, 100, 20);
		lblFoodPairing.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		contentPane.add(lblFoodPairing);

		JLabel lblOccasion = new JLabel("Occasion:");
		lblOccasion.setBounds(50, 220, 100, 20);
		lblOccasion.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		contentPane.add(lblOccasion);

		JComboBox<String> comboBoxWineType = new JComboBox<>(
				new String[] { "None", "Red", "White", "Sparkling", "Rose", "Dessert", "Fortified" });
		comboBoxWineType.setFont(new Font("Baskerville Old Face", Font.PLAIN, 14));
		comboBoxWineType.setBounds(200, 60, 250, 30);
		comboBoxWineType.setSelectedIndex(0); // Default to "None"
		contentPane.add(comboBoxWineType);

		JComboBox<String> comboBoxFoodPairing = new JComboBox<>(new String[] { "None", "Steak", "Seafood",
				"Grilled Vegetables", "Chocolate Dessert", "Cheese Platter" });
		comboBoxFoodPairing.setFont(new Font("Baskerville Old Face", Font.PLAIN, 14));
		comboBoxFoodPairing.setBounds(200, 140, 250, 30);
		comboBoxFoodPairing.setSelectedIndex(0); // Default to "None"
		contentPane.add(comboBoxFoodPairing);

		JComboBox<String> comboBoxOccasion = new JComboBox<>(
				new String[] { "None", "Casual Dinner", "Anniversary", "Birthday Party", "Wedding", "Formal Dinner" });
		comboBoxOccasion.setFont(new Font("Baskerville Old Face", Font.PLAIN, 14));
		comboBoxOccasion.setBounds(200, 220, 250, 30);
		comboBoxOccasion.setSelectedIndex(0); // Default to "None"
		contentPane.add(comboBoxOccasion);

		JButton btnGenerateReport = new JButton("Generate Wine Recommendation Report");
		btnGenerateReport.setFont(new Font("Baskerville Old Face", Font.PLAIN, 14));
		btnGenerateReport.setBounds(175, 296, 300, 30);
		contentPane.add(btnGenerateReport);

		btnGenerateReport.addActionListener(e -> {
			String wineType = "None".equals(comboBoxWineType.getSelectedItem()) ? null
					: comboBoxWineType.getSelectedItem().toString();
			String foodPairing = "None".equals(comboBoxFoodPairing.getSelectedItem()) ? null
					: comboBoxFoodPairing.getSelectedItem().toString();
			String occasion = "None".equals(comboBoxOccasion.getSelectedItem()) ? null
					: comboBoxOccasion.getSelectedItem().toString();

			WineRecommendationController controller = new WineRecommendationController();
			// Call prepareReportMethod in WineRecommendationController
			Map<String, Object> parameters = controller.prepareReportParameters(wineType, foodPairing, occasion);
			// Call generateWineReport in WineRecommendationController

			boolean success = controller.generateWineReport(parameters);

			if (!success) {
				JOptionPane.showMessageDialog(this,
						"There are no wines matching the criteria. Please refine your selection!", "No Results",
						JOptionPane.INFORMATION_MESSAGE);
			}
		});
	}
}
