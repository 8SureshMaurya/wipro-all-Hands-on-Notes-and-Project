package com.wipro.Resource_Blocker.model;

import java.time.LocalDate;

import javax.persistence.*;

@Entity
public class Reservation 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private  Integer resid;
	private LocalDate startdate;
	private String duration;
	private String status;
	@ManyToOne
	@JoinColumn(name="userid")
	public User user;
	@OneToOne
	@JoinColumn(name="rid")
	private Resource res;
	
	public Integer getResid() {
		return resid;
	}
	public void setResid(Integer resid) {
		this.resid = resid;
	}
	public LocalDate getStartdate() {
		return startdate;
	}
	public void setStartdate(LocalDate startdate) {
		this.startdate = startdate;
	}
	public String getDuration() {
		return duration;
	}
	public void setDuration(String duration) {
		this.duration = duration;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public Resource getRes() {
		return res;
	}
	public void setRes(Resource res) {
		this.res = res;
	}
	public Reservation() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Reservation(Integer resid, LocalDate startdate, String duration, String status, User user, Resource res) {
		super();
		this.resid = resid;
		this.startdate = startdate;
		this.duration = duration;
		this.status = status;
		this.user = user;
		this.res = res;
	}
	@Override
	public String toString() {
		return "Reservation [resid=" + resid + ", startdate=" + startdate + ", duration=" + duration + ", status="
				+ status + ", user=" + user + ", res=" + res + "]";
	}
	
}
