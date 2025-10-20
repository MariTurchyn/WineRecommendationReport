package control;

import java.io.InputStream;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import entity.Consts;
import entity.Inventory;
import entity.Manufacturer;
import entity.StorageLocation;
//Maria Abergel 345210470 Rema Naamneh 318695681 
import entity.SweetnessLevel;

public class ManufacturerManagement {
	private static ManufacturerManagement _instance;
	// Private constructor for singleton pattern

	private ManufacturerManagement() {
	}
	// Get the singleton instance of ManufacturerManagement

	public static ManufacturerManagement getInstance() {
		if (_instance == null)
			_instance = new ManufacturerManagement();
		return _instance;
	}
	// Fetch all manufacturers from the database

	public ArrayList<Manufacturer> getManufacturers() {
		ArrayList<Manufacturer> results = new ArrayList<>();
		try {
			Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
			try (Connection conn = DriverManager.getConnection(Consts.CONN_STR);
					PreparedStatement stmt = conn.prepareStatement(Consts.SQL_SEL_MANUFACTURER);
					ResultSet rs = stmt.executeQuery()) {

				while (rs.next()) {
					int i = 1;
					results.add(new Manufacturer(rs.getInt(i++), rs.getString(i++), rs.getInt(i++), rs.getString(i++),
							rs.getString(i++)));
				}
			}
		} catch (ClassNotFoundException | SQLException e) {
			System.err.println("Error fetching manufacturers: " + e.getMessage());
		}
		return results;
	}
	// Get manufacturers as a list of string arrays for UI purposes

	public List<String[]> getManufacturersAsStringList() {
		List<String[]> results = new ArrayList<>();
		ArrayList<Manufacturer> manufacturers = getManufacturers();

		for (Manufacturer manufacturer : manufacturers) {
			results.add(new String[] { String.valueOf(manufacturer.getManID()), // Manufacturer ID
					manufacturer.getManName(), // Manufacturer Name
					String.valueOf(manufacturer.getPhone()), // Phone
					manufacturer.getAddress(), // Address
					manufacturer.getEmail() // Email
			});
		}

		return results;
	}
	// Add a new manufacturer to the database

	public boolean addManufacturer(int manufacturerID, String name, int phone, String address, String email) {
		try {
			// Validate inputs at the backend level
			if (name == null || name.isEmpty() || address == null || address.isEmpty() || email == null
					|| email.isEmpty()) {
				System.err.println("Error: Missing fields for the manufacturer.");
				return false;
			}

			if (isManufacturerIDExists(manufacturerID)) {
				System.err.println("Error: ManufacturerID " + manufacturerID + " already exists.");
				return false;
			}

			Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
			try (Connection conn = DriverManager.getConnection(Consts.CONN_STR);
					CallableStatement stmt = conn.prepareCall(Consts.SQL_INS_MANUFACTURER)) {

				stmt.setInt(1, manufacturerID); // ManufacturerID
				stmt.setString(2, name); // Name
				stmt.setInt(3, phone); // Phone
				stmt.setString(4, address); // Address
				stmt.setString(5, email); // Email
				stmt.executeUpdate();

				System.out.println("Manufacturer added successfully: " + name);
				return true;
			}
		} catch (ClassNotFoundException | SQLException e) {
			System.err.println("Error adding manufacturer: " + e.getMessage());
		}
		return false;
	}
	// Delete a manufacturer from the database

	public boolean deleteManufacturer(int manufacturerID) {
		try {
			Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
			try (Connection conn = DriverManager.getConnection(Consts.CONN_STR);
					CallableStatement stmt = conn.prepareCall(Consts.SQL_DEL_MANUFACTURER)) {

				stmt.setInt(1, manufacturerID);
				stmt.executeUpdate();
				return true; // Deletion successful
			}
		} catch (ClassNotFoundException | SQLException e) {
			System.err.println("Error deleting manufacturer: " + e.getMessage());
		}
		return false; // Deletion failed
	}
	// Generate an inventory report

	public String generateInventoryReport() {
		StringBuilder report = new StringBuilder();
		report.append("Inventory Report:\n");

		try (Connection conn = DriverManager.getConnection(Consts.CONN_STR)) {
			String query = "SELECT i.InventoryID, i.LocationID, s.LocationName, i.Quantity " + "FROM Inventory i "
					+ "JOIN StorageLocation s ON i.LocationID = s.LocationID";

			try (PreparedStatement stmt = conn.prepareStatement(query); ResultSet rs = stmt.executeQuery()) {

				while (rs.next()) {
					report.append("Inventory ID: ").append(rs.getInt("InventoryID")).append("\n")
							.append("Location ID: ").append(rs.getInt("LocationID")).append("\n")
							.append("Location Name: ").append(rs.getString("LocationName")).append("\n")
							.append("Quantity: ").append(rs.getInt("Quantity")).append("\n\n");
				}
			}
		} catch (SQLException e) {
			System.err.println("Error generating inventory report: " + e.getMessage());
		}

		return report.toString();
	}
	// Fetch inventory details with associated storage locations

	public ArrayList<Inventory> getInventoryWithStorageDetails() {
		ArrayList<Inventory> results = new ArrayList<>();
		try {
			Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
			try (Connection conn = DriverManager.getConnection(Consts.CONN_STR);
					PreparedStatement stmt = conn
							.prepareStatement("SELECT i.InventoryID, i.LocationID, i.Quantity, s.LocationName "
									+ "FROM Inventory i " + "JOIN StorageLocation s ON i.LocationID = s.LocationID")) {

				ResultSet rs = stmt.executeQuery();
				while (rs.next()) {
					int locationID = rs.getInt("LocationID");
					StorageLocation storage = new StorageLocation(locationID, rs.getString("LocationName"));
					results.add(new Inventory(rs.getInt("InventoryID"), locationID, storage, rs.getInt("Quantity")));
				}
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return results;
	}

	// Import data from XML and update manufacturers and wines

	public boolean importGefenData() {
		try {
			// Load the XML file as a resource
			InputStream xmlStream = getClass().getResourceAsStream("/resources/GefenData.xml");

			if (xmlStream == null) {
				System.err.println("Error: XML file not found in resources.");
				return false;
			} else {
				System.out.println("XML file loaded successfully.");
			}

			// Parse the XML file
			DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
			Document doc = dBuilder.parse(xmlStream);
			doc.getDocumentElement().normalize();

			// Process the XML content
			NodeList manufacturerList = doc.getElementsByTagName("Manufacturer");
			for (int i = 0; i < manufacturerList.getLength(); i++) {
				Node manufacturerNode = manufacturerList.item(i);
				if (manufacturerNode.getNodeType() == Node.ELEMENT_NODE) {
					Element manufacturerElement = (Element) manufacturerNode;

					// Get Manufacturer fields
					String idStr = getTagValue(manufacturerElement, "ManufacturerID"); // Check if ManufacturerID is
																						// provided
					String name = getTagValue(manufacturerElement, "ManufacturerName");
					String phoneStr = getTagValue(manufacturerElement, "Phone");
					String address = getTagValue(manufacturerElement, "Address");
					String email = getTagValue(manufacturerElement, "Email");

					// Validate all fields
					if (name == null || name.isEmpty() || phoneStr == null || phoneStr.isEmpty() || address == null
							|| address.isEmpty() || email == null || email.isEmpty()) {
						System.err.println("Invalid manufacturer data. Skipping entry.");
						continue;
					}

					int manufacturerID;
					int phone;

					try {
						// Use provided ManufacturerID or generate a unique one
						if (idStr != null && !idStr.isEmpty()) {
							manufacturerID = Integer.parseInt(idStr);
							if (isManufacturerIDExists(manufacturerID)) {
								System.err.println("ManufacturerID " + manufacturerID + " already exists. Skipping.");
								continue;
							}
						} else {
							manufacturerID = generateUniqueManufacturerID();
						}

						// Parse phone number
						phone = Integer.parseInt(phoneStr);
					} catch (NumberFormatException e) {
						System.err.println("Invalid number format for ManufacturerID or Phone. Skipping entry.");
						continue;
					}

					// Add manufacturer to the database if it doesn't already exist
					if (!checkManufacturerExists(name, phone, address, email)) {
						boolean success = addManufacturer(manufacturerID, name, phone, address, email);
						if (!success) {
							System.err.println("Failed to add manufacturer: " + name);
							continue;
						}
					}

					// Get or verify the ManufacturerID
					int existingManufacturerID = getManufacturerID(name);
					if (existingManufacturerID == -1) {
						System.err.println("Failed to find manufacturer ID for " + name);
						continue;
					}

					// Process associated Wines
					NodeList wineList = manufacturerElement.getElementsByTagName("Wine");
					for (int j = 0; j < wineList.getLength(); j++) {
						Node wineNode = wineList.item(j);
						if (wineNode.getNodeType() == Node.ELEMENT_NODE) {
							Element wineElement = (Element) wineNode;

							String wineName = getTagValue(wineElement, "WineName");
							String description = getTagValue(wineElement, "Description");
							String productionYearStr = getTagValue(wineElement, "ProductionYear");
							String priceStr = getTagValue(wineElement, "PricePerBottle");
							String sweetnessLevelStr = getTagValue(wineElement, "SweetnessLevel");
							SweetnessLevel sweetnessLevel = SweetnessLevel.fromString(sweetnessLevelStr);
							String inventoryIDStr = getTagValue(wineElement, "InventoryID");

							// Validate Wine fields
							if (wineName == null || productionYearStr == null || priceStr == null
									|| sweetnessLevel == null) {
								System.err.println("Invalid wine data. Skipping entry.");
								continue;
							}

							int productionYear;
							double price;
							int inventoryID = 0; // Default to 0 (null equivalent)

							try {
								productionYear = Integer.parseInt(productionYearStr);
								price = Double.parseDouble(priceStr);

								if (inventoryIDStr != null) {
									inventoryID = Integer.parseInt(inventoryIDStr);
								}
							} catch (NumberFormatException e) {
								System.err.println("Invalid number format in wine data. Skipping entry.");
								continue;
							}

							// Add wine to the database
							if (!WineManagement.getInstance().checkWineExists(wineName, productionYear)) {
								int validInventoryID = WineManagement.getInstance().isValidInventoryID(inventoryID)
										? inventoryID
										: 0;

								boolean success = WineManagement.getInstance().addWine(wineName, description,
										productionYear, price, sweetnessLevel, existingManufacturerID,
										validInventoryID);

								if (!success) {
									System.err.println("Failed to add wine: " + wineName);
								} else {
									System.out.println("Successfully added wine: " + wineName);
								}
							}
						}
					}
				}
			}

			// Generate and display the report after importing the data
			generateAndDisplayReport();

			System.out.println("XML data imported successfully.");
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			System.err.println("Error during XML import.");
			return false;
		}
	}
	// Generate a unique ManufacturerID by incrementing existing IDs

	private int generateUniqueManufacturerID() {
		int newID = 1; // Start with 1 or any base ID
		while (isManufacturerIDExists(newID)) {
			newID++;
		}
		return newID;
	}

	private String lastGeneratedReport; // Store the last generated report
	// Generate and display a report of manufacturers and their wines

	private void generateAndDisplayReport() {
		StringBuilder report = new StringBuilder();
		report.append("Manufacturers and Wines Report:\n");

		// Fetch manufacturers with their wines
		try (Connection conn = DriverManager.getConnection(Consts.CONN_STR)) {
			String query = "SELECT m.ManufacturerID, m.ManufacturerName, m.Phone, m.Address, m.Email, "
					+ "w.WineName, w.Description, w.ProductionYear, w.PricePerBottle, w.SweetnessLevel "
					+ "FROM Manufacturer m " + "LEFT JOIN Wine w ON m.ManufacturerID = w.ManufacturerID "
					+ "ORDER BY m.ManufacturerID";

			try (PreparedStatement stmt = conn.prepareStatement(query); ResultSet rs = stmt.executeQuery()) {

				int currentManufacturerId = -1;
				while (rs.next()) {
					int manufacturerId = rs.getInt("ManufacturerID");

					// New manufacturer entry
					if (manufacturerId != currentManufacturerId) {
						if (currentManufacturerId != -1) {
							report.append("\n");
						}

						report.append("Manufacturer ID: ").append(manufacturerId).append("\n").append("Name: ")
								.append(rs.getString("ManufacturerName")).append("\n").append("Phone: ")
								.append(rs.getInt("Phone")).append("\n").append("Address: ")
								.append(rs.getString("Address")).append("\n").append("Email: ")
								.append(rs.getString("Email")).append("\n").append("Wines:\n");

						currentManufacturerId = manufacturerId;
					}

					String wineName = rs.getString("WineName");
					if (wineName != null) {
						report.append("  - Name: ").append(wineName).append("\n").append("    Description: ")
								.append(rs.getString("Description")).append("\n").append("    Production Year: ")
								.append(rs.getInt("ProductionYear")).append("\n").append("    Price per Bottle: ")
								.append(rs.getDouble("PricePerBottle")).append("\n").append("    Sweetness Level: ")
								.append(rs.getString("SweetnessLevel")).append("\n");
					} else {
						report.append("  - No wines available for this manufacturer.\n");
					}
				}
			}
		} catch (SQLException e) {
			System.err.println("Error generating report: " + e.getMessage());
		}

		// Save the report for GUI display
		lastGeneratedReport = report.toString();

		// Optionally, print to the console for debugging
		System.out.println(lastGeneratedReport);
	}

	// Method to retrieve the last generated report
	public String getLastGeneratedReport() {
		return lastGeneratedReport != null ? lastGeneratedReport : "No report generated.";
	}

	private String getTagValue(Element element, String tagName) {
		NodeList nodeList = element.getElementsByTagName(tagName);
		if (nodeList.getLength() > 0 && nodeList.item(0).getNodeType() == Node.ELEMENT_NODE) {
			return nodeList.item(0).getTextContent();
		}
		return null;
	}

//Check if Manufacturer exists
	private boolean checkManufacturerExists(String name, int phone, String address, String email) {
		try (Connection conn = DriverManager.getConnection(Consts.CONN_STR);
				PreparedStatement stmt = conn.prepareStatement(
						"SELECT COUNT(*) FROM Manufacturer WHERE LOWER(ManufacturerName) = LOWER(?) AND Phone = ? AND LOWER(Address) = LOWER(?) AND LOWER(Email) = LOWER(?)")) {
			stmt.setString(1, name);
			stmt.setInt(2, phone);
			stmt.setString(3, address);
			stmt.setString(4, email);
			ResultSet rs = stmt.executeQuery();
			return rs.next() && rs.getInt(1) > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	private int getManufacturerID(String name) {
		return getManufacturers().stream().filter(manufacturer -> manufacturer.getManName().equalsIgnoreCase(name))
				.findFirst().map(Manufacturer::getManID).orElse(-1);
	}

//update Manufacturer
	public boolean updateManufacturer(int manufacturerID, String name, int phone, String address, String email) {
		try {
			Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
			try (Connection conn = DriverManager.getConnection(Consts.CONN_STR)) {
				conn.setAutoCommit(true); // Enable auto-commit

				try (CallableStatement stmt = conn.prepareCall(Consts.SQL_UPD_MANUFACTURER)) {
					int i = 1;
					stmt.setString(i++, name); // Name
					stmt.setInt(i++, phone); // Phone
					stmt.setString(i++, address); // Address
					stmt.setString(i++, email); // Email
					stmt.setInt(i++, manufacturerID); // Manufacturer ID

					stmt.executeUpdate();
					System.out.println("Manufacturer updated successfully in the database.");
					return true; // Update successful
				}
			}
		} catch (ClassNotFoundException e) {
			System.err.println("Error loading UCanAccess driver: " + e.getMessage());
		} catch (SQLException e) {
			System.err.println("SQL Error updating manufacturer: " + e.getMessage());
		}
		return false; // Update failed
	}

//Check if Manufacturer exists
	public boolean isManufacturerIDExists(int manufacturerID) {
		try (Connection conn = DriverManager.getConnection(Consts.CONN_STR);
				PreparedStatement stmt = conn
						.prepareStatement("SELECT COUNT(*) FROM Manufacturer WHERE ManufacturerID = ?")) {

			stmt.setInt(1, manufacturerID);
			ResultSet rs = stmt.executeQuery();

			if (rs.next() && rs.getInt(1) > 0) {
				return true; // ManufacturerID already exists
			}
		} catch (SQLException e) {
			System.err.println("Error checking ManufacturerID: " + e.getMessage());
		}
		return false; // ManufacturerID does not exist
	}

	public String generateRandomWeeklyPurchaseReport() {
		StringBuilder report = new StringBuilder();
		report.append("Weekly Purchase Report (Random Data):\n\n");

		try (Connection conn = DriverManager.getConnection(Consts.CONN_STR)) {
			// Query to fetch all wines and their manufacturers
			String query = "SELECT m.ManufacturerName, w.WineName, i.Quantity " + "FROM Manufacturer m "
					+ "JOIN Wine w ON m.ManufacturerID = w.ManufacturerID "
					+ "LEFT JOIN Inventory i ON w.WineID = i.InventoryID";

			try (PreparedStatement stmt = conn.prepareStatement(query); ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					String manufacturerName = rs.getString("ManufacturerName");
					String wineName = rs.getString("WineName");
					int currentQuantity = rs.getInt("Quantity");

					// Generate a random purchased quantity
					int purchasedQuantity = (int) (Math.random() * 50) + 1; // Random value between 1 and 50

					// Update the report
					report.append("Manufacturer: ").append(manufacturerName).append("\n").append("  - Wine: ")
							.append(wineName).append("\n").append("    Quantity Purchased: ").append(purchasedQuantity)
							.append("\n");
				}
			}
		} catch (SQLException e) {
			System.err.println("Error generating random weekly purchase report: " + e.getMessage());
		}

		return report.toString();
	}

}
