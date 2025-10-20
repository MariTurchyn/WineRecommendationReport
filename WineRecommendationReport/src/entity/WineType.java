package entity;
//Maria Abergel 345210470 Rema Naamneh 318695681 

import java.util.Objects;

public class WineType {
	private int typeID;
	private String typeName;
	private String suitableOccasion;
	private String foodPairing;

	public WineType(int typeID, String typeName, String suitableOccasion, String foodPairing) {
		super();
		this.typeID = typeID;
		this.typeName = typeName;
		this.suitableOccasion = suitableOccasion;
		this.foodPairing = foodPairing;
	}

	public int getTypeID() {
		return typeID;
	}

	public void setTypeID(int typeID) {
		this.typeID = typeID;
	}

	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	public String getSuitableOccasion() {
		return suitableOccasion;
	}

	public void setSuitableOccasion(String suitableOccasion) {
		this.suitableOccasion = suitableOccasion;
	}

	public String getFoodPairing() {
		return foodPairing;
	}

	public void setFoodPairing(String foodPairing) {
		this.foodPairing = foodPairing;
	}

	@Override
	public int hashCode() {
		return Objects.hash(foodPairing, suitableOccasion, typeID, typeName);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		WineType other = (WineType) obj;
		return Objects.equals(foodPairing, other.foodPairing)
				&& Objects.equals(suitableOccasion, other.suitableOccasion) && typeID == other.typeID
				&& Objects.equals(typeName, other.typeName);
	}

	@Override
	public String toString() {
		return "WineType [typeID=" + typeID + ", typeName=" + typeName + ", suitableOccasion=" + suitableOccasion
				+ ", foodPairing=" + foodPairing + "]";
	}

}
