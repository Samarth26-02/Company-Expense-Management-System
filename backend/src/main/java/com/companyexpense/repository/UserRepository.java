package com.companyexpense.repository;

import com.companyexpense.dto.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepository {
	public Optional<User> findByEmail(String email) {
		String sql = "SELECT user_id,name,email,password_hash,role,department FROM users WHERE email=?";
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			JdbcUtil.setString(ps, 1, email);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) return Optional.of(mapRow(rs));
			}
			return Optional.empty();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	public Optional<User> findById(Long id) {
		String sql = "SELECT user_id,name,email,password_hash,role,department FROM users WHERE user_id=?";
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

	public List<User> findAll() {
		String sql = "SELECT user_id,name,email,password_hash,role,department FROM users";
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			List<User> users = new ArrayList<>();
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) users.add(mapRow(rs));
			}
			return users;
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	public long create(User u) {
		String sql = "INSERT INTO users(name,email,password_hash,role,department) VALUES(?,?,?,?,?)";
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {
			JdbcUtil.setString(ps, 1, u.getName());
			JdbcUtil.setString(ps, 2, u.getEmail());
			JdbcUtil.setString(ps, 3, u.getPasswordHash());
			JdbcUtil.setString(ps, 4, u.getRole());
			JdbcUtil.setLong(ps, 5, u.getDepartmentId());
			ps.executeUpdate();
			try (ResultSet rs = ps.getGeneratedKeys()) {
				return rs.next() ? rs.getLong(1) : -1;
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	public void update(User u) {
		String sql = "UPDATE users SET name=?, email=?, password_hash=?, role=?, department=? WHERE user_id=?";
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			JdbcUtil.setString(ps, 1, u.getName());
			JdbcUtil.setString(ps, 2, u.getEmail());
			JdbcUtil.setString(ps, 3, u.getPasswordHash());
			JdbcUtil.setString(ps, 4, u.getRole());
			JdbcUtil.setLong(ps, 5, u.getDepartmentId());
			JdbcUtil.setLong(ps, 6, u.getUserId());
			ps.executeUpdate();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	public void delete(Long id) {
		String sql = "DELETE FROM users WHERE user_id=?";
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			JdbcUtil.setLong(ps, 1, id);
			ps.executeUpdate();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	private User mapRow(ResultSet rs) throws Exception {
		User u = new User();
		u.setUserId(rs.getLong("user_id"));
		u.setName(rs.getString("name"));
		u.setEmail(rs.getString("email"));
		u.setPasswordHash(rs.getString("password_hash"));
		u.setRole(rs.getString("role"));
		u.setDepartmentId(rs.getLong("department"));
		return u;
	}
}


