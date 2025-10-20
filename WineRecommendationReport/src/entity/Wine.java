package entity;

import java.util.Objects;
//Maria Abergel 345210470 Rema Naamneh 318695681 

public class Wine {
	private int wineID;
	private String wineName;
	private String description;
	private int productionYear;
	private double pricePerBottle;
	private SweetnessLevel sweetnessLevel; // Updated to enum
	private Manufacturer manufacturer;
	private Inventory inventory;
	private int typeID; // New field for WineType relationship

	public Wine(int wineID, String wineName, String description, int productionYear, double pricePerBottle,
			SweetnessLevel sweetnessLevel, Manufacturer manufacturer, Inventory inventory, int typeID) {
		super();
		this.wineID = wineID;
		this.wineName = wineName;
		this.description = description;
		this.productionYear = productionYear;
		this.pricePerBottle = pricePerBottle;
		this.sweetnessLevel = sweetnessLevel;
		this.manufacturer = manufacturer;
		this.inventory = inventory;
		this.typeID = typeID; // Assign typeID
	}

	// Getter and setter for typeID
	public int getTypeID() {
		return typeID;
	}

	public void setTypeID(int typeID) {
		this.typeID = typeID;
	}

	public int getWineID() {
		return wineID;
	}

	public int setWineID(int wineID) {
		return wineID = wineID;
	}

	public String getWineName() {
		return wineName;
	}

	public void setWineName(String wineName) {
		this.wineName = wineName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getProductionYear() {
		return productionYear;
	}

	public void setProductionYear(int productionYear) {
		this.productionYear = productionYear;
	}

	public double getPricePerBottle() {
		return pricePerBottle;
	}

	public void setPricePerBottle(double pricePerBottle) {
		this.pricePerBottle = pricePerBottle;
	}

	// Getters and setters
	public SweetnessLevel getSweetnessLevel() {
		return sweetnessLevel;
	}

	public void setSweetnessLevel(SweetnessLevel sweetnessLevel) {
		this.sweetnessLevel = sweetnessLevel;
	}

	public Manufacturer getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(Manufacturer manufacturer) {
		this.manufacturer = manufacturer;
	}

	public Inventory getInventory() {
		return inventory;
	}

	public void setInventory(Inventory inventory) {
		this.inventory = inventory;
	}

	@Override
	public int hashCode() {
		return Objects.hash(description, inventory, manufacturer, pricePerBottle, productionYear, sweetnessLevel,
				typeID, wineID, wineName);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Wine other = (Wine) obj;
		return Objects.equals(description, other.description) && Objects.equals(inventory, other.inventory)
				&& Objects.equals(manufacturer, other.manufacturer)
				&& Double.doubleToLongBits(pricePerBottle) == Double.doubleToLongBits(other.pricePerBottle)
				&& productionYear == other.productionYear && sweetnessLevel == other.sweetnessLevel
				&& typeID == other.typeID && wineID == other.wineID && Objects.equals(wineName, other.wineName);
	}

	@Override
	public String toString() {
		return "Wine [wineID=" + wineID + ", wineName=" + wineName + ", description=" + description
				+ ", productionYear=" + productionYear + ", pricePerBottle=" + pricePerBottle + ", sweetnessLevel="
				+ sweetnessLevel + ", manufacturer=" + manufacturer + ", inventory=" + inventory + ", typeID=" + typeID
				+ "]";
	}

}
