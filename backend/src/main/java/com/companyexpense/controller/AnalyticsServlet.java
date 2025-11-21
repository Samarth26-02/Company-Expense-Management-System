package com.companyexpense.controller;

import com.companyexpense.service.AnalyticsService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.Map;

@WebServlet(name = "AnalyticsServlet", urlPatterns = {"/api/analytics/*"})
public class AnalyticsServlet extends HttpServlet {
	private final AnalyticsService analyticsService = new AnalyticsService();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("application/json");
		String path = req.getPathInfo() == null ? "" : req.getPathInfo();
		if ("/by-category".equals(path)) { write(resp, toJson(analyticsService.totalByCategory(parseDate(req.getParameter("start")), parseDate(req.getParameter("end"))))); return; }
		if ("/by-department".equals(path)) { write(resp, toJson(analyticsService.totalByDepartment(parseDate(req.getParameter("start")), parseDate(req.getParameter("end"))))); return; }
		if ("/by-month".equals(path)) { int year = Integer.parseInt(req.getParameter("year")); write(resp, toJson(analyticsService.totalByMonth(year))); return; }
		write(resp, "{\"status\":\"ok\"}");
	}

	private void write(HttpServletResponse resp, String body) throws IOException { PrintWriter out = resp.getWriter(); out.print(body); out.flush(); }
	private LocalDate parseDate(String s) { try { return s == null || s.isEmpty() ? LocalDate.now().minusMonths(12) : LocalDate.parse(s); } catch (Exception e) { return LocalDate.now().minusMonths(12);} }
	private String toJson(Map<String, Double> map) { StringBuilder sb = new StringBuilder(); sb.append("{"); boolean first=true; for (Map.Entry<String, Double> e: map.entrySet()) { if (!first) sb.append(','); first=false; sb.append("\"").append(e.getKey().replace("\"","\\\"")).append("\":").append(String.format(java.util.Locale.US, "%.2f", e.getValue())); } sb.append("}"); return sb.toString(); }
}



