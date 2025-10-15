package com.example.demo.Controllers;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.ServiceIMPL.PersonIMPL;

@RestController
public class PersonControllers {

	@Autowired
	PersonIMPL personIMPL;
	
	public PersonControllers() {
		// TODO Auto-generated constructor stub
	}

	//here we dont need to specify the name  with help of pathvaribale becouse friends and by passing the 
	
	
//	@PostMapping("/delete-by-friends")
//	public ResponseEntity<String> deleteByFriends(@PathVariable List<String> friendNames) {
//		personIMPL.deletePersonsByFriends(friendNames);
//	    return ResponseEntity.ok("Deleted persons with matching friends");
//	}
	
	
//	
	
	
	@DeleteMapping("/delete-by-friends/{friendNames}")
	public ResponseEntity<String> deleteByFriends(@PathVariable String friendNames) {
		System.out.println("PersonControllers.deleteByFriends()");
	    // Split comma-separated string into List<String>
	    List<String> friendList = Arrays.asList(friendNames.split(","));

		personIMPL.deletePersonsByFriends(friendList);
		
	    return ResponseEntity.ok("Deleted persons with matching friends: " + friendList);
	}

	
	
	@PostMapping("/insertrecord/{name}/{friends}")
	public String insertRecord(@PathVariable String name, @PathVariable List<String>friends)
	{
		System.out.println("PersonControllers.insertRecord()");
		
		String insertRecord = personIMPL.insertRecord(name, friends);
		
		return insertRecord;
	}
	
	
	
}
