package com.companyexpense.dto;

import java.math.BigDecimal;

public class Department {
	private Long deptId;
	private String name;
	private BigDecimal budget;

	public Long getDeptId() { return deptId; }
	public void setDeptId(Long deptId) { this.deptId = deptId; }

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public BigDecimal getBudget() { return budget; }
	public void setBudget(BigDecimal budget) { this.budget = budget; }
}


