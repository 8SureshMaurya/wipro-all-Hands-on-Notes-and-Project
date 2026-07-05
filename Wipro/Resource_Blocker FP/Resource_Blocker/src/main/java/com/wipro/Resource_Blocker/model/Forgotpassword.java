package com.wipro.Resource_Blocker.model;

public class Forgotpassword 
{
	private String username;
	private String password;
	private String confirmpassword;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getConfirmpassword() {
		return confirmpassword;
	}
	public void setConfirmpassword(String confirmpassword) {
		this.confirmpassword = confirmpassword;
	}
	public Forgotpassword() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Forgotpassword(String username, String password, String confirmpassword) {
		super();
		this.username = username;
		this.password = password;
		this.confirmpassword = confirmpassword;
	}
	
}
