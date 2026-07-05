package com.wipro.Resource_Blocker.model;

import javax.persistence.*;

@Entity
public class User 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer uid;
	@Column(unique = true)
	private String username;
	private String password;
	private String role="user";
	private String designation;
	private String  location;
	
	public String getDesignation() 
	{
		return designation;
	}
	public void setDesignation(String designation)
	{
		this.designation = designation;
	}
	public String getLocation() 
	{
		return location;
	}
	public void setLocation(String location) 
	{
		this.location = location;
	}
	public String getRole()
	{
		return role;
	}
	public void setRole(String role) 
	{
		this.role = role;
	}
	public Integer getUid() 
	{
		return uid;
	}
	public void setUid(Integer uid)
	{
		this.uid = uid;
	}
	public String getUsername() 
	{
		return username;
	}
	public void setUsername(String username) 
	{
		this.username = username;
	}
	public String getPassword() 
	{
		return password;
	}
	public void setPassword(String password) 
	{
		this.password = password;
	}
	
	public User(Integer uid, String username, String password, String role, String designation, String location) 
	{
		super();
		this.uid = uid;
		this.username = username;
		this.password = password;
		this.role = role;
		this.designation = designation;
		this.location = location;
	}
	
	public User() 
	{
		super();
	}
	
	@Override
	public String toString() {
		return "User [uid=" + uid + ", username=" + username + ", password=" + password + ", role=" + role
				+ ", designation=" + designation + ", location=" + location + "]";
	}
	
}
