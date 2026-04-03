package com.finance.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finance.backend.model.User;
import com.finance.backend.repo.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository uRepo;
	
	public User createUser(User u) {
		return uRepo.save(u);
	}
	public User getUser(Long id) {
		return uRepo.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
	}
}
