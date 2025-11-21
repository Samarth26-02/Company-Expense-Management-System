package com.companyexpense.service;

import com.companyexpense.dto.Expense;
import com.companyexpense.repository.ExpenseRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class ExpenseService {
	private final ExpenseRepository expenseRepository = new ExpenseRepository();

	public Optional<Expense> getById(Long id) { return expenseRepository.findById(id); }

	public List<Expense> list(Long userId, Long deptId, String category, LocalDate start, LocalDate end, int limit, int offset) {
		return expenseRepository.list(userId, deptId, category, start, end, limit, offset);
	}

	public long create(Expense e) { return expenseRepository.create(e); }

	public void update(Expense e) { expenseRepository.update(e); }

	public void delete(Long id) { expenseRepository.delete(id); }
}


