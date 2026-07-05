package com.wipro.Resource_Blocker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wipro.Resource_Blocker.model.User;
import com.wipro.Resource_Blocker.repository.UserRepository;

@Service
@Transactional
public class UserService 
{
	@Autowired
	UserRepository userrepo;
	
	public void saveUser(User user) 
	{
		userrepo.save(user);
	}
	public boolean findByusername(String username)
	{
		List <User> users = userrepo.findByusername(username);
		if(users.size()==0)
		{
			return true;
		}
		return false;
	}
	
	public User checkUser(String username,String password) 
	{
		User u=userrepo.user(username, password);
		if(u!=null)
			return u;
		return null;
	}
}
