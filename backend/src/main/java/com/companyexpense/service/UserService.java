package com.companyexpense.service;

import com.companyexpense.dto.User;
import com.companyexpense.repository.UserRepository;

import java.util.List;
import java.util.Optional;

public class UserService {
	private final UserRepository userRepository = new UserRepository();

	public List<User> list() { return userRepository.findAll(); }

	public Optional<User> get(Long id) { return userRepository.findById(id); }

	public long create(User u) { return userRepository.create(u); }

	public void update(User u) { userRepository.update(u); }

	public void delete(Long id) { userRepository.delete(id); }
}


