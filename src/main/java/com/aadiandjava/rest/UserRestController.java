package com.aadiandjava.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.aadiandjava.entity.User;
import com.aadiandjava.service.UserService;

@RestController
public class UserRestController {

	@Autowired
	UserService service;
	
	@PostMapping("/create")
	public ResponseEntity<User> createUser(@RequestBody User user)
	{
		User savedUser = service.createUsers(user);
		
		return new ResponseEntity<User>(savedUser,HttpStatus.CREATED);
	}
}
