package com.companyexpense.dto;

public class User {
	private Long userId;
	private String name;
	private String email;
	private String passwordHash;
	private String role; // Admin or Employee
	private Long departmentId;

	public Long getUserId() { return userId; }
	public void setUserId(Long userId) { this.userId = userId; }

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public String getPasswordHash() { return passwordHash; }
	public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

	public String getRole() { return role; }
	public void setRole(String role) { this.role = role; }

	public Long getDepartmentId() { return departmentId; }
	public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }
}


