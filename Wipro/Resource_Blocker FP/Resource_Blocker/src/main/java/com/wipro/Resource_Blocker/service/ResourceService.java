package com.wipro.Resource_Blocker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.Resource_Blocker.model.Resource;
import com.wipro.Resource_Blocker.repository.ResourceRepository;

@Service
public class ResourceService 
{
	@Autowired
	ResourceRepository resourcerepo;
	
	public void saveResource(Resource resource) 
	{
		resourcerepo.save(resource);
	}
	
	public List<Resource> getAllResources()
	{
		List<Resource> lists= (List<Resource>) resourcerepo.findAll();
		return lists;
	}
	public Resource getById(Integer rid) 
	{
		return resourcerepo.findById(rid).get();
	}
	
	public void deleteresource(Integer rid)
	{
		resourcerepo.deleteById(rid);
	}

}