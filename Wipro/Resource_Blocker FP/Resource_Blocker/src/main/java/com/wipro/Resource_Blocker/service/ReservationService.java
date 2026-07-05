package com.wipro.Resource_Blocker.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.Resource_Blocker.model.Reservation;
import com.wipro.Resource_Blocker.repository.ReservationRepo;

@Service
public class ReservationService 
{
	@Autowired
	private ReservationRepo resRepo;
	
	public List<Reservation> getAllReservations()
	{
		return (List<Reservation>) resRepo.findAll();
	}
	
	public void save(Reservation r) 
	{
		 resRepo.save(r);
	}
	
	public Reservation getById(Integer id)
	{
		Optional<Reservation> opt=resRepo.findById(id);
		if(opt.isPresent())
			return opt.get();
		return null;	
	}
	public Reservation findByres(Integer rid) 
	{
		return (Reservation) resRepo.reservation(rid);
	}
}
