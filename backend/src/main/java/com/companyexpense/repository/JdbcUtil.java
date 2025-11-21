package com.companyexpense.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public final class JdbcUtil {
	private JdbcUtil() {}

	public static void setString(PreparedStatement ps, int idx, String value) throws SQLException {
		if (value == null) ps.setNull(idx, java.sql.Types.VARCHAR); else ps.setString(idx, value);
	}

	public static void setLong(PreparedStatement ps, int idx, Long value) throws SQLException {
		if (value == null) ps.setNull(idx, java.sql.Types.BIGINT); else ps.setLong(idx, value);
	}

	public static void setBigDecimal(PreparedStatement ps, int idx, java.math.BigDecimal value) throws SQLException {
		if (value == null) ps.setNull(idx, java.sql.Types.DECIMAL); else ps.setBigDecimal(idx, value);
	}

	public static void setLocalDate(PreparedStatement ps, int idx, LocalDate value) throws SQLException {
		if (value == null) ps.setNull(idx, java.sql.Types.DATE); else ps.setDate(idx, java.sql.Date.valueOf(value));
	}

	public static LocalDate getLocalDate(ResultSet rs, String column) throws SQLException {
		java.sql.Date date = rs.getDate(column);
		return date == null ? null : date.toLocalDate();
	}
}


