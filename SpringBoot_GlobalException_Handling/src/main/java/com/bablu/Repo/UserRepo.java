package com.bablu.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bablu.Model.User;

public interface UserRepo   extends JpaRepository<User, Long>{
	
	// here we can defined our finder  method means custom method
	//as well as we can  write hql query and we can write also
	//nativae sql querry
	
	
	
	
	
	//but here we need to  remember whenever we are trying to perform 
	//operation other than  select operation then we need to add 
	//@Modify annottaion and
	// add @Transactional but this is opational
	
	
	
	
	//when we are trying to write hql then use @Query annottaion
//	@Query("select from user")//here ne need to mention  select
	
	//when native sql then we can do that
	//@Query(value="select * from user", nativeSQl=true) i think is  correct
	
	
	

}
