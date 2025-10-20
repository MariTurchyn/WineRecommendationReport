package entity;

import java.util.Objects;
//Maria Abergel 345210470 Rema Naamneh 318695681 

public class StorageLocation {
    private int locationID;
    private String locationName;

    // Constructor
    public StorageLocation(int locationID, String locationName) {
        this.locationID = locationID;
        this.locationName = locationName;
    }

    // Getters and Setters
    public int getLocationID() {
        return locationID;
    }

    public void setLocationID(int locationID) {
        this.locationID = locationID;
    }

    public String getLocationName() {
        return locationName;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }

    // Equals and HashCode for object comparison
    @Override
    public int hashCode() {
        return Objects.hash(locationID, locationName);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        StorageLocation that = (StorageLocation) obj;
        return locationID == that.locationID && Objects.equals(locationName, that.locationName);
    }

    @Override
    public String toString() {
        return "StorageLocation [locationID=" + locationID + ", locationName=" + locationName + "]";
    }
}
