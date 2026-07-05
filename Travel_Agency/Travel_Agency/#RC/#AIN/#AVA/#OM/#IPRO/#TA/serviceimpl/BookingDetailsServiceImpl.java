package com.wipro.ata.serviceimpl;

import java.util.List;

import javax.websocket.server.ServerEndpoint;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.ata.model.BookingDetails;
import com.wipro.ata.repositary.BookingDetailsRepo;

@Service
public class BookingDetailsServiceImpl {
	
	
	@Autowired
	BookingDetailsRepo repo;

	
	
	public List<BookingDetails> getAllBookings(){
		return repo.findAll();
	}
	
}
