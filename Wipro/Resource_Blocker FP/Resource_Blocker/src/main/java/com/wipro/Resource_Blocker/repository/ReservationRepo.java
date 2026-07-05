package com.wipro.Resource_Blocker.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.wipro.Resource_Blocker.model.Reservation;

public interface ReservationRepo extends CrudRepository<Reservation, Integer> 
{
	
	@Query("from com.wipro.Resource_Blocker.model.Reservation where res.rid like ?1 ")
    public  ReservationRepo reservation(Integer rid);

}
