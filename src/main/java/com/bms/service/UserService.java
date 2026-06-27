package com.bms.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bms.entity.User;
import com.bms.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	public User login(String email,String password) {
		Optional<User> userOpt=userRepository.findByEmail(email);
		
		if(userOpt.isPresent()) {
			User user=userOpt.get();
			
			if(user.getPassword().equals(password)) {
				return user;
			}
		}
		return null;
	}
	public User save(User user) {
	    return userRepository.save(user);
	}
	
}
