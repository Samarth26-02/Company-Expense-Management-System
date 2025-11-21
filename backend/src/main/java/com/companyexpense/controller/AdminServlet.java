package com.companyexpense.controller;

import com.companyexpense.dto.Department;
import com.companyexpense.dto.User;
import com.companyexpense.repository.DepartmentRepository;
import com.companyexpense.service.UserService;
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
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "AdminServlet", urlPatterns = {"/api/admin/*"})
public class AdminServlet extends HttpServlet {
	private final UserService userService = new UserService();
	private final DepartmentRepository departmentRepository = new DepartmentRepository();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("application/json");
		String role = String.valueOf(req.getAttribute("role"));
		if (!"Admin".equalsIgnoreCase(role)) { resp.setStatus(403); write(resp, JsonUtil.message("error","Forbidden")); return; }
		String path = req.getPathInfo() == null ? "" : req.getPathInfo();
		if ("/users".equals(path)) {
			List<String> items = new ArrayList<>();
			for (User u : userService.list()) items.add(JsonUtil.toJson(u));
			write(resp, JsonUtil.toJsonArray(items));
			return;
		}
		if ("/departments".equals(path)) {
			List<String> items = new ArrayList<>();
			for (Department d : departmentRepository.findAll()) items.add(toJson(d));
			write(resp, JsonUtil.toJsonArray(items));
			return;
		}
		write(resp, JsonUtil.message("message","Unknown endpoint"));
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("application/json");
		String role = String.valueOf(req.getAttribute("role"));
		if (!"Admin".equalsIgnoreCase(role)) { resp.setStatus(403); write(resp, JsonUtil.message("error","Forbidden")); return; }
		String path = req.getPathInfo() == null ? "" : req.getPathInfo();
		String raw = readBody(req);
		if ("/department".equals(path)) {
			Department d = new Department();
			d.setName(extract(raw, "name"));
			String b = extract(raw, "budget");
			d.setBudget(b == null ? null : new BigDecimal(b));
			long id = departmentRepository.create(d);
			write(resp, "{\"deptId\":" + id + "}");
			return;
		}
		write(resp, JsonUtil.message("message","Unknown endpoint"));
	}

	@Override
	protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("application/json");
		String role = String.valueOf(req.getAttribute("role"));
		if (!"Admin".equalsIgnoreCase(role)) { resp.setStatus(403); write(resp, JsonUtil.message("error","Forbidden")); return; }
		String path = req.getPathInfo() == null ? "" : req.getPathInfo();
		String raw = readBody(req);
		if ("/department".equals(path)) {
			Department d = new Department();
			d.setDeptId(parseLong(extract(raw, "deptId")));
			d.setName(extract(raw, "name"));
			String b = extract(raw, "budget");
			d.setBudget(b == null ? null : new BigDecimal(b));
			departmentRepository.update(d);
			write(resp, JsonUtil.message("status","updated"));
			return;
		}
		write(resp, JsonUtil.message("message","Unknown endpoint"));
	}

	private void write(HttpServletResponse resp, String body) throws IOException { PrintWriter out = resp.getWriter(); out.print(body); out.flush(); }
	private String readBody(HttpServletRequest req) throws IOException { StringBuilder sb = new StringBuilder(); try (BufferedReader br = req.getReader()) { String line; while ((line = br.readLine()) != null) sb.append(line); } return sb.toString(); }
	private String extract(String json, String key) { String needle = "\"" + key + "\":"; int idx = json.indexOf(needle); if (idx < 0) return null; int start = idx + needle.length(); if (start < json.length() && json.charAt(start) == '"') { int end = json.indexOf('"', start + 1); return end > start ? json.substring(start + 1, end) : null; } else { int end = json.indexOf(',', start); if (end < 0) end = json.indexOf('}', start); return end > start ? json.substring(start, end).trim() : null; } }
	private String toJson(Department d) { return "{\"deptId\":" + d.getDeptId() + ",\"name\":\"" + (d.getName()==null?"":d.getName().replace("\"","\\\"")) + "\",\"budget\":" + (d.getBudget()==null?0:d.getBudget().stripTrailingZeros().toPlainString()) + "}"; }
	private Long parseLong(String s) { try { return s == null || s.isEmpty() ? null : Long.parseLong(s); } catch (Exception e) { return null; } }
}


