package com.companyexpense.controller;

import com.companyexpense.dto.Expense;
import com.companyexpense.service.ExpenseService;
import com.companyexpense.service.util.JsonUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "ExpenseServlet", urlPatterns = {"/api/expenses/*"})
public class ExpenseServlet extends HttpServlet {
	private final ExpenseService expenseService = new ExpenseService();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("application/json");
		String idParam = req.getParameter("id");
		if (idParam != null) {
			Expense e = expenseService.getById(Long.parseLong(idParam)).orElse(null);
			write(resp, JsonUtil.toJson(e));
			return;
		}
		Long userId = parseLong(req.getParameter("userId"));
		Long deptId = parseLong(req.getParameter("deptId"));
		String category = req.getParameter("category");
		LocalDate start = parseDate(req.getParameter("start"));
		LocalDate end = parseDate(req.getParameter("end"));
		int limit = parseInt(req.getParameter("limit"), 20);
		int offset = parseInt(req.getParameter("offset"), 0);
		List<String> items = new ArrayList<>();
		for (Expense e : expenseService.list(userId, deptId, category, start, end, limit, offset)) {
			items.add(JsonUtil.toJson(e));
		}
		write(resp, JsonUtil.toJsonArray(items));
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("application/json");
		Expense e = parseExpense(readBody(req));
		long id = expenseService.create(e);
		write(resp, "{\"expenseId\":" + id + "}");
	}

	@Override
	protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("application/json");
		Expense e = parseExpense(readBody(req));
		expenseService.update(e);
		write(resp, JsonUtil.message("status", "updated"));
	}

	@Override
	protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("application/json");
		Long id = parseLong(req.getParameter("id"));
		if (id != null) expenseService.delete(id);
		write(resp, JsonUtil.message("status", "deleted"));
	}

	private void write(HttpServletResponse resp, String body) throws IOException { PrintWriter out = resp.getWriter(); out.print(body); out.flush(); }

	private String readBody(HttpServletRequest req) throws IOException { StringBuilder sb = new StringBuilder(); try (BufferedReader br = req.getReader()) { String line; while ((line = br.readLine()) != null) sb.append(line); } return sb.toString(); }

	private Expense parseExpense(String json) {
		Expense e = new Expense();
		e.setExpenseId(parseLong(extract(json, "expenseId")));
		e.setTitle(extract(json, "title"));
		e.setCategory(extract(json, "category"));
		String amount = extract(json, "amount");
		e.setAmount(amount == null ? null : new BigDecimal(amount));
		String date = extract(json, "date");
		e.setDate(date == null ? null : LocalDate.parse(date));
		e.setDescription(extract(json, "description"));
		e.setUserId(parseLong(extract(json, "userId")));
		e.setDeptId(parseLong(extract(json, "deptId")));
		e.setPaymentMethod(extract(json, "paymentMethod"));
		return e;
	}

	private Long parseLong(String s) { try { return s == null || s.isEmpty() ? null : Long.parseLong(s); } catch (Exception e) { return null; } }
	private int parseInt(String s, int def) { try { return s == null || s.isEmpty() ? def : Integer.parseInt(s); } catch (Exception e) { return def; } }
	private LocalDate parseDate(String s) { try { return s == null || s.isEmpty() ? null : LocalDate.parse(s); } catch (Exception e) { return null; } }
	private String extract(String json, String key) { String needle = "\"" + key + "\":"; int idx = json.indexOf(needle); if (idx < 0) return null; int start = idx + needle.length(); if (start < json.length() && json.charAt(start) == '"') { int end = json.indexOf('"', start + 1); return end > start ? json.substring(start + 1, end) : null; } else { int end = json.indexOf(',', start); if (end < 0) end = json.indexOf('}', start); return end > start ? json.substring(start, end).trim() : null; } }
}



