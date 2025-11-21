package com.companyexpense.service;

import com.companyexpense.repository.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

public class AnalyticsService {
	public Map<String, Double> totalByCategory(LocalDate start, LocalDate end) {
		String sql = "SELECT category, SUM(amount) AS total FROM expenses WHERE date BETWEEN ? AND ? GROUP BY category ORDER BY total DESC";
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setDate(1, java.sql.Date.valueOf(start));
			ps.setDate(2, java.sql.Date.valueOf(end));
			Map<String, Double> result = new LinkedHashMap<>();
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					result.put(rs.getString("category"), rs.getBigDecimal("total").doubleValue());
				}
			}
			return result;
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	public Map<String, Double> totalByDepartment(LocalDate start, LocalDate end) {
		String sql = "SELECT d.name AS dept, SUM(e.amount) AS total FROM expenses e JOIN departments d ON e.dept_id=d.dept_id WHERE e.date BETWEEN ? AND ? GROUP BY d.name ORDER BY total DESC";
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setDate(1, java.sql.Date.valueOf(start));
			ps.setDate(2, java.sql.Date.valueOf(end));
			Map<String, Double> result = new LinkedHashMap<>();
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					result.put(rs.getString("dept"), rs.getBigDecimal("total").doubleValue());
				}
			}
			return result;
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	public Map<String, Double> totalByMonth(int year) {
		String sql = "SELECT DATE_FORMAT(date,'%Y-%m') AS ym, SUM(amount) AS total FROM expenses WHERE YEAR(date)=? GROUP BY ym ORDER BY ym";
		try (Connection conn = Database.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, year);
			Map<String, Double> result = new LinkedHashMap<>();
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) result.put(rs.getString("ym"), rs.getBigDecimal("total").doubleValue());
			}
			return result;
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
}


