package entity;

import java.net.URLDecoder;
//Maria Abergel 345210470 Rema Naamneh 318695681 

public final class Consts {
	private Consts() {
		throw new AssertionError();
	}

	// Path to the Access database file
	protected static final String DB_FILEPATH = getDBPath();

	// Connection string for UCanAccess
	public static final String CONN_STR = "jdbc:ucanaccess://" + DB_FILEPATH + ";COLUMNORDER=DISPLAY";

	static {
		System.out.println("Resolved DB Path: " + DB_FILEPATH);
	}
	// Queries for the Wine table
	public static final String SQL_SEL_WINE = "SELECT * FROM Wine";
	public static final String SQL_INS_WINE = "INSERT INTO Wine (WineID, WineName, Description, ProductionYear, PricePerBottle, SweetnessLevel, ManufacturerID, InventoryID, TypeID) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

	public static final String SQL_UPD_WINE = "UPDATE Wine SET WineName = ?, Description = ?, ProductionYear = ?, PricePerBottle = ?, SweetnessLevel = ?, ManufacturerID = ?, InventoryID = ? WHERE WineID = ?";
	public static final String SQL_DEL_WINE = "DELETE FROM Wine WHERE WineID = ?";

	// Queries for the Manufacturer table
	public static final String SQL_SEL_MANUFACTURER = "SELECT * FROM Manufacturer";
	public static final String SQL_INS_MANUFACTURER = "INSERT INTO Manufacturer (ManufacturerID ,ManufacturerName, Phone, Address, Email) VALUES (?, ?, ?, ?)";
	public static final String SQL_UPD_MANUFACTURER = "UPDATE Manufacturer SET ManufacturerName = ?, Phone = ?, Address = ?, Email = ? WHERE ManufacturerID = ?";
	public static final String SQL_DEL_MANUFACTURER = "DELETE FROM Manufacturer WHERE ManufacturerID = ?";

	// Queries for the Inventory table
	public static final String SQL_SEL_INVENTORY = "SELECT * FROM Inventory";
	public static final String SQL_INS_INVENTORY = "INSERT INTO Inventory (LocationID, Quantity) VALUES (?, ?)";
	public static final String SQL_UPD_INVENTORY = "UPDATE Inventory SET LocationID = ?, Quantity = ? WHERE InventoryID = ?";
	public static final String SQL_DEL_INVENTORY = "DELETE FROM Inventory WHERE InventoryID = ?";

	// Helper method to determine the database path
    private static String getDBPath() {
        try {
            // Get project root directory
            String projectRoot = System.getProperty("user.dir");

            // Use your new data folder instead of src/entity
            String dbPath = projectRoot + "/data/Database_ex1_2025_MariaRema.accdb";

            System.out.println("Resolved DB Path: " + dbPath);
            return dbPath;
        } catch (Exception e) {
            System.err.println("Error resolving database path: " + e.getMessage());
            e.printStackTrace();
            return "INVALID_PATH";
        }
    }




}
