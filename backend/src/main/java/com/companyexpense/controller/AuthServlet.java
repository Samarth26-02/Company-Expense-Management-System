package com.companyexpense.controller;

import com.companyexpense.dto.User;
import com.companyexpense.service.AuthService;
import com.companyexpense.service.util.JsonUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "AuthServlet", urlPatterns = {"/api/auth/*"})
public class AuthServlet extends HttpServlet {
	private final AuthService authService = new AuthService();

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("application/json");
		String path = req.getPathInfo() == null ? "" : req.getPathInfo();
		if ("/login".equals(path)) {
			Credentials c = parseCredentials(req);
			authService.login(c.email, c.password)
				.map(JsonUtil::toJson)
				.ifPresentOrElse(json -> write(resp, json), () -> unauthorized(resp));
			return;
		}
		if ("/register".equals(path)) {
			Registration r = parseRegistration(req);
			long id = authService.register(r.name, r.email, r.password, r.role, r.departmentId);
			write(resp, "{\"userId\":" + id + "}");
			return;
		}
		write(resp, JsonUtil.message("message", "Unknown endpoint"));
	}

	private void write(HttpServletResponse resp, String body) {
		try {
			PrintWriter out = resp.getWriter();
			out.print(body);
			out.flush();
		} catch (IOException e) {
			resp.setStatus(500);
		}
	}

	private void unauthorized(HttpServletResponse resp) {
		resp.setStatus(401);
		write(resp, JsonUtil.message("error", "Invalid credentials"));
	}

	private Credentials parseCredentials(HttpServletRequest req) throws IOException {
		String raw = readBody(req);
		String email = extract(raw, "email");
		String password = extract(raw, "password");
		Credentials c = new Credentials();
		c.email = email; c.password = password;
		return c;
	}

	private Registration parseRegistration(HttpServletRequest req) throws IOException {
		String raw = readBody(req);
		Registration r = new Registration();
		r.name = extract(raw, "name");
		r.email = extract(raw, "email");
		r.password = extract(raw, "password");
		r.role = extract(raw, "role");
		String dept = extract(raw, "departmentId");
		r.departmentId = dept == null || dept.isEmpty() ? null : Long.parseLong(dept);
		return r;
	}

	private String readBody(HttpServletRequest req) throws IOException {
		StringBuilder sb = new StringBuilder();
		try (BufferedReader br = req.getReader()) {
			String line;
			while ((line = br.readLine()) != null) sb.append(line);
		}
		return sb.toString();
	}

	private String extract(String json, String key) {
		String needle = "\"" + key + "\":";
		int idx = json.indexOf(needle);
		if (idx < 0) return null;
		int start = idx + needle.length();
		if (start < json.length() && json.charAt(start) == '"') {
			int end = json.indexOf('"', start + 1);
			return end > start ? json.substring(start + 1, end) : null;
		} else {
			int end = json.indexOf(',', start);
			if (end < 0) end = json.indexOf('}', start);
			return end > start ? json.substring(start, end).trim() : null;
		}
	}

	private static class Credentials { String email; String password; }
	private static class Registration { String name; String email; String password; String role; Long departmentId; }
}



