package com.companyexpense.repository;

import com.companyexpense.dto.Expense;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ExpenseRepository {
	public Optional<Expense> findById(Long id) {
		String sql = "SELECT expense_id,title,category,amount,date,description,user_id,dept_id,payment_method FROM expenses WHERE expense_id=?";
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			JdbcUtil.setLong(ps, 1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) return Optional.of(mapRow(rs));
			}
			return Optional.empty();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	public List<Expense> list(Long userId, Long deptId, String category, java.time.LocalDate start, java.time.LocalDate end, int limit, int offset) {
		StringBuilder sql = new StringBuilder("SELECT expense_id,title,category,amount,date,description,user_id,dept_id,payment_method FROM expenses WHERE 1=1");
		List<Object> params = new ArrayList<>();
		if (userId != null) { sql.append(" AND user_id=?"); params.add(userId); }
		if (deptId != null) { sql.append(" AND dept_id=?"); params.add(deptId); }
		if (category != null && !category.isEmpty()) { sql.append(" AND category=?"); params.add(category); }
		if (start != null) { sql.append(" AND date>=?"); params.add(java.sql.Date.valueOf(start)); }
		if (end != null) { sql.append(" AND date<=?"); params.add(java.sql.Date.valueOf(end)); }
		sql.append(" ORDER BY date DESC LIMIT ? OFFSET ?");
		params.add(limit);
		params.add(offset);
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql.toString())) {
			for (int i = 0; i < params.size(); i++) {
				Object p = params.get(i);
				if (p instanceof java.sql.Date) ps.setDate(i + 1, (java.sql.Date) p);
				else if (p instanceof Long) ps.setLong(i + 1, (Long) p);
				else if (p instanceof Integer) ps.setInt(i + 1, (Integer) p);
				else ps.setString(i + 1, p.toString());
			}
			List<Expense> list = new ArrayList<>();
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) list.add(mapRow(rs));
			}
			return list;
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	public long create(Expense e) {
		String sql = "INSERT INTO expenses(title,category,amount,date,description,user_id,dept_id,payment_method) VALUES(?,?,?,?,?,?,?,?)";
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {
			JdbcUtil.setString(ps, 1, e.getTitle());
			JdbcUtil.setString(ps, 2, e.getCategory());
			JdbcUtil.setBigDecimal(ps, 3, e.getAmount());
			JdbcUtil.setLocalDate(ps, 4, e.getDate());
			JdbcUtil.setString(ps, 5, e.getDescription());
			JdbcUtil.setLong(ps, 6, e.getUserId());
			JdbcUtil.setLong(ps, 7, e.getDeptId());
			JdbcUtil.setString(ps, 8, e.getPaymentMethod());
			ps.executeUpdate();
			try (ResultSet rs = ps.getGeneratedKeys()) {
				return rs.next() ? rs.getLong(1) : -1;
			}
		} catch (Exception ex) {
			throw new RuntimeException(ex);
		}
	}

	public void update(Expense e) {
		String sql = "UPDATE expenses SET title=?,category=?,amount=?,date=?,description=?,user_id=?,dept_id=?,payment_method=? WHERE expense_id=?";
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			JdbcUtil.setString(ps, 1, e.getTitle());
			JdbcUtil.setString(ps, 2, e.getCategory());
			JdbcUtil.setBigDecimal(ps, 3, e.getAmount());
			JdbcUtil.setLocalDate(ps, 4, e.getDate());
			JdbcUtil.setString(ps, 5, e.getDescription());
			JdbcUtil.setLong(ps, 6, e.getUserId());
			JdbcUtil.setLong(ps, 7, e.getDeptId());
			JdbcUtil.setString(ps, 8, e.getPaymentMethod());
			JdbcUtil.setLong(ps, 9, e.getExpenseId());
			ps.executeUpdate();
		} catch (Exception ex) {
			throw new RuntimeException(ex);
		}
	}

	public void delete(Long id) {
		String sql = "DELETE FROM expenses WHERE expense_id=?";
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			JdbcUtil.setLong(ps, 1, id);
			ps.executeUpdate();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	private Expense mapRow(ResultSet rs) throws Exception {
		Expense e = new Expense();
		e.setExpenseId(rs.getLong("expense_id"));
		e.setTitle(rs.getString("title"));
		e.setCategory(rs.getString("category"));
		e.setAmount(rs.getBigDecimal("amount"));
		e.setDate(rs.getDate("date").toLocalDate());
		e.setDescription(rs.getString("description"));
		e.setUserId(rs.getLong("user_id"));
		e.setDeptId(rs.getLong("dept_id"));
		e.setPaymentMethod(rs.getString("payment_method"));
		return e;
	}
}


