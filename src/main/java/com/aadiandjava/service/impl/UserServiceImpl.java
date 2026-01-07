package com.aadiandjava.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.aadiandjava.entity.User;
import com.aadiandjava.repo.UserRepository;
import com.aadiandjava.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository repository;
	
	
	@Autowired
	BCryptPasswordEncoder encoder;
	
	@Override
	public User createUsers(User user) {
		//
		if(user.getUsername().equals("3037")) {
			user.setRole("ADMIN");
		}
		else
		{
		user.setRole("USER");
		}
		user.setPassword(encoder.encode(user.getPassword()));
		User save = repository.save(user);
		
		return save;
	}

	
}
