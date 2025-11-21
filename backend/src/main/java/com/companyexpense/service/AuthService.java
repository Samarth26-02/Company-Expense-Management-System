package com.companyexpense.service;

import com.companyexpense.dto.User;
import com.companyexpense.repository.UserRepository;
import com.companyexpense.service.security.PasswordHasher;

import java.util.Optional;

public class AuthService {
	private final UserRepository userRepository = new UserRepository();

	public Optional<User> login(String email, String password) {
		Optional<User> userOpt = userRepository.findByEmail(email);
		if (!userOpt.isPresent()) return Optional.empty();
		User user = userOpt.get();
		return PasswordHasher.verify(password, user.getPasswordHash()) ? Optional.of(user) : Optional.empty();
	}

	public long register(String name, String email, String rawPassword, String role, Long departmentId) {
		User u = new User();
		u.setName(name);
		u.setEmail(email);
		u.setPasswordHash(PasswordHasher.hash(rawPassword));
		u.setRole(role);
		u.setDepartmentId(departmentId);
		return userRepository.create(u);
	}
}


