package com.example.demo.ServiceIMPL;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.Person;
import com.example.demo.Repo.PersonRepo;

import jakarta.transaction.Transactional;

@Service
public class PersonIMPL {

	@Autowired
	PersonRepo personRepo;

	public PersonIMPL() {
		// TODO Auto-generated constructor stub
	}

	
	//this is not working  here becouse break the  mysql rule
	//same time we are going to select and delete operarion that is read write problem
	//using sub query that  is not possible
	
//	@Transactional
//	public void deletePersonsByFriends(List<String> friendNames) {
//		personRepo.deletePersonsByFriendNames(friendNames);
//	}

	
	
	//so we can take another  methof and repo already i changed 
	//first we need to select all id who is matched with friends list
//	and store in one varibale
	//after that we can perform delete by ids we can do that
	
	
	@Transactional
	public String deletePersonsByFriends(List<String> friendNames) {
		System.out.println("PersonIMPL.deletePersonsByFriends()");
	    List<Long> idsToDelete = personRepo.findPersonIdsByFriendNames(friendNames);

	    if (idsToDelete.isEmpty()) {
	        return "No matching persons found.";
	    }

	    
	    personRepo.deleteAllById(idsToDelete);
	    return "Deleted " + idsToDelete.size() + " persons.";
	}

	
	
//first we need to  insert some record 

	public String insertRecord(String name, List<String> friends) {
		Person p = new Person();
		p.setFriends(friends);
		p.setName(name);

		Person save = personRepo.save(p);

		return "Data inserted succesfully..." + "Id:" + save.getId() + "Name:" + save.getName() + "FriendList"
				+ save.getFriends();
	}

}
