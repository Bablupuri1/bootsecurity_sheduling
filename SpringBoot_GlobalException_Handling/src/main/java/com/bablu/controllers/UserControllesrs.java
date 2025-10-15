package com.bablu.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bablu.ApiResponse.ApiResponse;
import com.bablu.Model.User;
import com.bablu.UserServices.UserServiceIMPL;



@RestController
@RequestMapping("/user/api")
public class UserControllesrs {

	@Autowired
	private UserServiceIMPL userServices;

	@PostMapping("/insert")
	public ResponseEntity<ApiResponse<User>> insertRecord(@RequestBody User user) {
		User insertRecord = userServices.insertRecord(user);

		ApiResponse<User> response = new ApiResponse<>("Record is Inserted", insertRecord, HttpStatus.CREATED.value(),
				true

		);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
}
