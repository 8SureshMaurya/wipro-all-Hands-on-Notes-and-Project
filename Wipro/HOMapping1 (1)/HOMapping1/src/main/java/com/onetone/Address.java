package com.onetone;
import javax.persistence.*;
@Entity
public class Address {
	@Id
	private int id;
public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
private String city;

private String street;
private String state;
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;
}
public String getStreet() {
	return street;
}
public void setStreet(String street) {
	this.street = street;
}
public String getState() {
	return state;
}
public void setState(String state) {
	this.state = state;
}
public Address(int id,String city, String street, String state) {
	super();
	this.id=id;
	this.city = city;
	this.street = street;
	this.state = state;
}
public Address() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "Address [id=" + id + ", city=" + city + ", street=" + street + ", state=" + state + "]";
}


}
