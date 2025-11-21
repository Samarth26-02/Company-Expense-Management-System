package com.companyexpense.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Expense {
	private Long expenseId;
	private String title;
	private String category;
	private BigDecimal amount;
	private LocalDate date;
	private String description;
	private Long userId;
	private Long deptId;
	private String paymentMethod;

	public Long getExpenseId() { return expenseId; }
	public void setExpenseId(Long expenseId) { this.expenseId = expenseId; }

	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }

	public String getCategory() { return category; }
	public void setCategory(String category) { this.category = category; }

	public BigDecimal getAmount() { return amount; }
	public void setAmount(BigDecimal amount) { this.amount = amount; }

	public LocalDate getDate() { return date; }
	public void setDate(LocalDate date) { this.date = date; }

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }

	public Long getUserId() { return userId; }
	public void setUserId(Long userId) { this.userId = userId; }

	public Long getDeptId() { return deptId; }
	public void setDeptId(Long deptId) { this.deptId = deptId; }

	public String getPaymentMethod() { return paymentMethod; }
	public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
}


