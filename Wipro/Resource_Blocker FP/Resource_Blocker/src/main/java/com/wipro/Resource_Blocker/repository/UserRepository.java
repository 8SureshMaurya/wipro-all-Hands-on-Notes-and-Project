package com.wipro.Resource_Blocker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.wipro.Resource_Blocker.model.User;

public interface UserRepository extends CrudRepository<User, Integer> 
{
	public List<User> findByusername(String username);
	
	@Query("from com.wipro.Resource_Blocker.model.User where username like ?1 and password like ?2")
	
      public  User user(String password,String username);
	
}
