package com.onetone;
import javax.persistence.*;
@Entity
public class Employee {
	@Id
private int eid;
private String ename;
@OneToOne(targetEntity=Address.class,cascade=CascadeType.ALL)
private Address address;
public int getEid() {
	return eid;
}
public void setEid(int eid) {
	this.eid = eid;
}
public Employee() {
	super();
	// TODO Auto-generated constructor stub
}
public Employee(int eid, String ename, Address address) {
	super();
	this.eid = eid;
	this.ename = ename;
	this.address = address;
}
public String getEname() {
	return ename;
}
public void setEname(String ename) {
	this.ename = ename;
}
public Address getAddress() {
	return address;
}
public void setAddress(Address address) {
	this.address = address;
}


}
