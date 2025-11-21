package com.companyexpense.service.util;

import com.companyexpense.dto.Expense;
import com.companyexpense.dto.User;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;

public final class JsonUtil {
	private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ISO_DATE;

	private JsonUtil() {}

	public static String toJson(User u) {
		if (u == null) return "null";
		StringBuilder sb = new StringBuilder();
		sb.append("{")
			.append("\"userId\":").append(u.getUserId()).append(",")
			.append("\"name\":\"").append(escape(u.getName())).append("\",")
			.append("\"email\":\"").append(escape(u.getEmail())).append("\",")
			.append("\"role\":\"").append(escape(u.getRole())).append("\",")
			.append("\"departmentId\":").append(u.getDepartmentId())
			.append("}");
		return sb.toString();
	}

	public static String toJson(Expense e) {
		if (e == null) return "null";
		StringBuilder sb = new StringBuilder();
		sb.append("{")
			.append("\"expenseId\":").append(e.getExpenseId()).append(",")
			.append("\"title\":\"").append(escape(e.getTitle())).append("\",")
			.append("\"category\":\"").append(escape(e.getCategory())).append("\",")
			.append("\"amount\":").append(formatDecimal(e.getAmount())).append(",")
			.append("\"date\":\"").append(e.getDate() == null ? "" : e.getDate().format(DATE_FMT)).append("\",")
			.append("\"description\":\"").append(escape(e.getDescription())).append("\",")
			.append("\"userId\":").append(e.getUserId()).append(",")
			.append("\"deptId\":").append(e.getDeptId()).append(",")
			.append("\"paymentMethod\":\"").append(escape(e.getPaymentMethod())).append("\"")
			.append("}");
		return sb.toString();
	}

	public static String toJsonArray(List<String> itemsJson) {
		StringBuilder sb = new StringBuilder();
		sb.append("[");
		for (int i = 0; i < itemsJson.size(); i++) {
			if (i > 0) sb.append(',');
			sb.append(itemsJson.get(i));
		}
		sb.append("]");
		return sb.toString();
	}

	public static String message(String key, String value) {
		return "{\"" + escape(key) + "\":\"" + escape(value) + "\"}";
	}

	private static String formatDecimal(BigDecimal d) {
		return d == null ? "0" : d.stripTrailingZeros().toPlainString();
	}

	private static String escape(String s) {
		if (s == null) return "";
		return s.replace("\\", "\\\\").replace("\"", "\\\"");
	}
}


