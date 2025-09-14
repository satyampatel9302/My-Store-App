package com.store.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.store.entities.UserApp;
import com.store.entityRoles.Role;
import com.store.repository.UserAppRepository;

@Service
public class UserAppService {
	
	
	@Autowired
	private UserAppRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
	public UserApp registerUser(UserApp user) {
    	user.setEmail(user.getEmail());
    	user.setName(user.getName());
    	user.setPassword(passwordEncoder.encode(user.getPassword()));
    	user.setRole(Role.USER);
        return userRepository.save(user);
    }
    
    public UserApp getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }
    
    public void deleteById(Long id) {
    	userRepository.deleteById(id);
    }

    public List<UserApp> getAllUsers() {
        return userRepository.findAll();
    }
}




