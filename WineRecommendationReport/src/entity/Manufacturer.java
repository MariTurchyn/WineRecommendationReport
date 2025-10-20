package entity;

import java.util.Objects;
//Maria Abergel 345210470 Rema Naamneh 318695681 

public class Manufacturer {
	private int manID;
	private String manName;
	private int phone;
	private String address;
	private String email;

	public Manufacturer(int manID, String manName, int phone, String address, String email) {
		super();
		this.manID = manID;
		this.manName = manName;
		this.phone = phone;
		this.address = address;
		this.email = email;
	}

	public int getManID() {
		return manID;
	}

	public void setManID(int manID) {
		this.manID = manID;
	}

	public String getManName() {
		return manName;
	}

	public void setManName(String manName) {
		this.manName = manName;
	}

	public int getPhone() {
		return phone;
	}

	public void setPhone(int phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public int hashCode() {
		return Objects.hash(address, email, manID, manName, phone);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Manufacturer other = (Manufacturer) obj;
		return Objects.equals(address, other.address) && Objects.equals(email, other.email) && manID == other.manID
				&& Objects.equals(manName, other.manName) && phone == other.phone;
	}

	@Override
	public String toString() {
		return "Manufacturer [manID=" + manID + ", manName=" + manName + ", phone=" + phone + ", address=" + address
				+ ", email=" + email + "]";
	}

}
