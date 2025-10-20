package control;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import entity.Consts;
import entity.SweetnessLevel;
import entity.Wine;
//Maria Abergel 345210470 Rema Naamneh 318695681 

public class WineManagement {
	private static WineManagement _instance;

	private WineManagement() {
	}
	// Singleton pattern to get instance

	public static WineManagement getInstance() {
		if (_instance == null)
			_instance = new WineManagement();
		return _instance;
	}
	// Fetch all wines from the database

	public ArrayList<Wine> getWines() {
	    ArrayList<Wine> results = new ArrayList<>();
	    try {
	        Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
	        try (Connection conn = DriverManager.getConnection(Consts.CONN_STR);
	             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Wine")) {

	            ResultSet rs = stmt.executeQuery();

	            while (rs.next()) {
	                int i = 1;
	                String sweetnessLevelString = rs.getString(6); // Sweetness Level column
	                SweetnessLevel sweetnessLevel;

	                // Handle null or invalid values gracefully
	                try {
	                    sweetnessLevel = (sweetnessLevelString != null) 
	                            ? SweetnessLevel.fromString(sweetnessLevelString) 
	                            : SweetnessLevel.DRY; // Default value if null
	                } catch (IllegalArgumentException e) {
	                    System.err.println("Invalid Sweetness Level found in DB. Defaulting to DRY.");
	                    sweetnessLevel = SweetnessLevel.DRY; // Default value if invalid
	                }
	                
	             // Handle missing or invalid typeID
                    int typeID = rs.getInt("typeID");
                    if (rs.wasNull()) {
                        System.err.println("Warning: Null or invalid typeID for WineID " + rs.getInt("WineID"));
                        typeID = -1; // Default invalid value
                    }

                 // Add wine object to results
                    results.add(new Wine(
                        rs.getInt("WineID"), // WineID
                        rs.getString("WineName"), // WineName
                        rs.getString("Description"), // Description
                        rs.getInt("ProductionYear"), // ProductionYear
                        rs.getDouble("PricePerBottle"), // PricePerBottle
                        sweetnessLevel, // SweetnessLevel
                        null, // Manufacturer (optional)
                        null, // Inventory (optional)
                        typeID // typeID
                    ));
	            }
	        }
	    } catch (ClassNotFoundException | SQLException e) {
	        System.err.println("Error fetching wines: " + e.getMessage());
	    }
	    return results;
	}


	// Fetch wines by manufacturer ID

	public ArrayList<Wine> getWines(int manufacturerID) {
		ArrayList<Wine> results = new ArrayList<>();
		try {
			Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
			try (Connection conn = DriverManager.getConnection(Consts.CONN_STR);
					PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Wine WHERE ManufacturerID = ?")) {

				stmt.setInt(1, manufacturerID);
				ResultSet rs = stmt.executeQuery();

				while (rs.next()) {
					int i = 1;
					int typeID = rs.getInt("typeID");
                    if (rs.wasNull()) {
                        System.err.println("Warning: Null or invalid typeID for WineID " + rs.getInt("WineID"));
                        typeID = -1;
                    }
					results.add(new Wine(
	                        rs.getInt(i++), // WineID
	                        rs.getString(i++), // WineName
	                        rs.getString(i++), // Description
	                        rs.getInt(i++), // ProductionYear
	                        rs.getDouble(i++), // PricePerBottle
	                        SweetnessLevel.fromString(rs.getString(i++)), // SweetnessLevel
	                        null, // Manufacturer (optional)
	                        null, // Inventory (optional)
	                        typeID // typeID
	                ));}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return results;
	}

	// Add a new wine to the database

	public boolean addWine(String wineName, String description, int productionYear, double price, SweetnessLevel sweetnessLevel,
			int manufacturerID, int inventoryID) {
		try (Connection conn = DriverManager.getConnection(Consts.CONN_STR)) {
			conn.setAutoCommit(false);

// Insert wine
			try (PreparedStatement stmt = conn.prepareStatement(Consts.SQL_INS_WINE)) {
				int wineID = getNextWineID();
				int wineTypeID = getDefaultWineTypeID();
				if (wineTypeID == -1) {
					System.err.println("No valid WineTypeID found. Cannot add wine.");
					return false;
				}

				stmt.setInt(1, wineID);
				stmt.setString(2, wineName);
				stmt.setString(3, description);
				stmt.setInt(4, productionYear);
				stmt.setDouble(5, price);
				stmt.setString(6, sweetnessLevel.getLabel()); // Store enum label as string
				stmt.setInt(7, manufacturerID);
				stmt.setInt(8, inventoryID);
				stmt.setInt(9, wineTypeID);

				stmt.executeUpdate();
			}

// Update inventory quantity
			try (PreparedStatement checkStmt = conn
					.prepareStatement("SELECT Quantity FROM Inventory WHERE InventoryID = ?")) {
				checkStmt.setInt(1, inventoryID);
				ResultSet rs = checkStmt.executeQuery();

				if (rs.next()) {
					int currentQuantity = rs.getInt("Quantity");

					try (PreparedStatement updateStmt = conn
							.prepareStatement("UPDATE Inventory SET Quantity = ? WHERE InventoryID = ?")) {
						updateStmt.setInt(1, currentQuantity + 1); // Increment quantity
						updateStmt.setInt(2, inventoryID);
						updateStmt.executeUpdate();
					}
				} else {
					try (PreparedStatement insertStmt = conn.prepareStatement(Consts.SQL_INS_INVENTORY)) {
						insertStmt.setInt(1, inventoryID);
						insertStmt.setInt(2, 1); // Initialize quantity
						insertStmt.executeUpdate();
					}
				}
			}

			conn.commit();
			return true;
		} catch (SQLException e) {
			System.err.println("Error adding wine: " + e.getMessage());
			return false;
		}
	}
	// Get the next WineID

	private int getNextWineID() {
		int nextID = 1; // Default to 1 if the table is empty
		try (Connection conn = DriverManager.getConnection(Consts.CONN_STR);
				PreparedStatement stmt = conn.prepareStatement("SELECT MAX(WineID) AS MaxID FROM Wine");
				ResultSet rs = stmt.executeQuery()) {

			if (rs.next()) {
				nextID = rs.getInt("MaxID") + 1; // Increment the maximum ID by 1
			}
		} catch (SQLException e) {
			System.err.println("Error fetching next WineID: " + e.getMessage());
		}
		return nextID;
	}

	// Deletes a wine from the database by ID.

	public boolean deleteWine(int wineID) {
		try {
			Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
			try (Connection conn = DriverManager.getConnection(Consts.CONN_STR);
					CallableStatement stmt = conn.prepareCall(Consts.SQL_DEL_WINE)) {

				stmt.setInt(1, wineID);
				stmt.executeUpdate();
				return true;
			} catch (SQLException e) {
				e.printStackTrace();
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return false;
	}

	// Update wine details

	public boolean updateWine(int wineID, String wineName, String description, int productionYear, double price,
			String sweetnessLevel, int manufacturerID, int inventoryID) {
		try (Connection conn = DriverManager.getConnection(Consts.CONN_STR);
				PreparedStatement stmt = conn.prepareStatement(
						"UPDATE Wine SET WineName = ?, Description = ?, ProductionYear = ?, PricePerBottle = ?, SweetnessLevel = ?, ManufacturerID = ?, InventoryID = ? WHERE WineID = ?")) {

			stmt.setString(1, wineName);
			stmt.setString(2, description);
			stmt.setInt(3, productionYear);
			stmt.setDouble(4, price);
			stmt.setString(5, sweetnessLevel);
			stmt.setInt(6, manufacturerID);

			if (inventoryID > 0) {
				stmt.setInt(7, inventoryID);
			} else {
				stmt.setNull(7, java.sql.Types.INTEGER);
			}

			stmt.setInt(8, wineID);
			stmt.executeUpdate();
			System.out.println("Wine updated successfully: " + wineName);
			return true;
		} catch (SQLException e) {
			System.err.println("Error updating wine: " + e.getMessage());
			return false;
		}
	}

	// Check if a wine exists

	public boolean checkWineExists(String wineName, int productionYear) {
		ArrayList<Wine> wines = getWines();
		return wines.stream().anyMatch(
				wine -> wine.getWineName().equalsIgnoreCase(wineName) && wine.getProductionYear() == productionYear);
	}
	// Validate inventory ID

	public boolean isValidInventoryID(int inventoryID) {
		try (Connection conn = DriverManager.getConnection(Consts.CONN_STR);
				PreparedStatement stmt = conn
						.prepareStatement("SELECT COUNT(*) FROM Inventory WHERE InventoryID = ?")) {
			stmt.setInt(1, inventoryID);
			try (ResultSet rs = stmt.executeQuery()) {
				return rs.next() && rs.getInt(1) > 0;
			}
		} catch (SQLException e) {
			System.err.println("Error validating InventoryID: " + e.getMessage());
			return false;
		}
	}
	// Get all inventory IDs

	public String[] getInventoryIDs() {
		try (Connection conn = DriverManager.getConnection(Consts.CONN_STR);
				PreparedStatement stmt = conn.prepareStatement("SELECT InventoryID FROM Inventory");
				ResultSet rs = stmt.executeQuery()) {

			ArrayList<String> inventoryList = new ArrayList<>();
			while (rs.next()) {
				inventoryList.add(String.valueOf(rs.getInt("InventoryID")));
			}
			return inventoryList.toArray(new String[0]);
		} catch (SQLException e) {
			System.err.println("Error fetching Inventory IDs: " + e.getMessage());
			return new String[0];
		}
	}
	// Get default wine type ID

	private int getDefaultWineTypeID() {
		try (Connection conn = DriverManager.getConnection(Consts.CONN_STR);
				PreparedStatement stmt = conn.prepareStatement("SELECT TOP 1 TypeID FROM WineType WHERE TypeID > 0")) {

			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				return rs.getInt("TypeID");
			} else {
				System.err.println("No valid WineTypeID found in WineType table.");
			}
		} catch (SQLException e) {
			System.err.println("Error fetching default WineTypeID: " + e.getMessage());
		}
		return -1; // Return -1 if no valid TypeID is found
	}

}
