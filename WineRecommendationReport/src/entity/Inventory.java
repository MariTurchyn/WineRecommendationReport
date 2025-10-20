package entity;

import java.util.Objects;
//Maria Abergel 345210470 Rema Naamneh 318695681 

public class Inventory {
    private int inventoryID;
    private int locationID; // Explicit LocationID field
    private StorageLocation storageLocation; // Linked StorageLocation
    private int quantity;

    public Inventory(int inventoryID, int locationID, StorageLocation storageLocation, int quantity) {
        this.inventoryID = inventoryID;
        this.locationID = locationID;
        this.storageLocation = storageLocation;
        this.quantity = quantity;
    }

    // Getters and Setters
    public int getInventoryID() {
        return inventoryID;
    }

    public void setInventoryID(int inventoryID) {
        this.inventoryID = inventoryID;
    }

    public int getLocationID() {
        return locationID;
    }

    public void setLocationID(int locationID) {
        this.locationID = locationID;
    }

    public StorageLocation getStorageLocation() {
        return storageLocation;
    }

    public void setStorageLocation(StorageLocation storageLocation) {
        this.storageLocation = storageLocation;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Equals and HashCode
    @Override
    public int hashCode() {
        return Objects.hash(inventoryID, locationID, storageLocation, quantity);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Inventory other = (Inventory) obj;
        return inventoryID == other.inventoryID && locationID == other.locationID
                && Objects.equals(storageLocation, other.storageLocation) && quantity == other.quantity;
    }

    @Override
    public String toString() {
        return "Inventory [inventoryID=" + inventoryID + ", locationID=" + locationID + ", storageLocation="
                + storageLocation + ", quantity=" + quantity + "]";
    }
}
