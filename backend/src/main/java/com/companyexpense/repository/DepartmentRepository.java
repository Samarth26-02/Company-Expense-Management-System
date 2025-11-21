package com.companyexpense.repository;

import com.companyexpense.dto.Department;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DepartmentRepository {
	public Optional<Department> findById(Long id) {
		String sql = "SELECT dept_id,name,budget FROM departments WHERE dept_id=?";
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

	public List<Department> findAll() {
		String sql = "SELECT dept_id,name,budget FROM departments";
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			List<Department> list = new ArrayList<>();
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) list.add(mapRow(rs));
			}
			return list;
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	public long create(Department d) {
		String sql = "INSERT INTO departments(name,budget) VALUES(?,?)";
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {
			JdbcUtil.setString(ps, 1, d.getName());
			JdbcUtil.setBigDecimal(ps, 2, d.getBudget());
			ps.executeUpdate();
			try (ResultSet rs = ps.getGeneratedKeys()) {
				return rs.next() ? rs.getLong(1) : -1;
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	public void update(Department d) {
		String sql = "UPDATE departments SET name=?, budget=? WHERE dept_id=?";
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			JdbcUtil.setString(ps, 1, d.getName());
			JdbcUtil.setBigDecimal(ps, 2, d.getBudget());
			JdbcUtil.setLong(ps, 3, d.getDeptId());
			ps.executeUpdate();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	public void delete(Long id) {
		String sql = "DELETE FROM departments WHERE dept_id=?";
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			JdbcUtil.setLong(ps, 1, id);
			ps.executeUpdate();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	private Department mapRow(ResultSet rs) throws Exception {
		Department d = new Department();
		d.setDeptId(rs.getLong("dept_id"));
		d.setName(rs.getString("name"));
		d.setBudget(rs.getBigDecimal("budget"));
		return d;
	}
}


