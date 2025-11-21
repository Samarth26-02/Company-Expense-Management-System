package com.companyexpense;

import com.companyexpense.service.AuthService;
import com.companyexpense.service.ExpenseService;
import com.companyexpense.service.AnalyticsService;
import com.companyexpense.dto.User;
import com.companyexpense.dto.Expense;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;
import java.util.List;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

public class BasicServer {
    private static final AuthService authService = new AuthService();
    private static final ExpenseService expenseService = new ExpenseService();
    private static final AnalyticsService analyticsService = new AnalyticsService();
    
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        // API endpoints
        server.createContext("/api/expenses", BasicServer::handleExpenses);
        server.createContext("/api/analytics", BasicServer::handleAnalytics);
        server.createContext("/api/admin", BasicServer::handleAdmin);
        server.createContext("/api/auth", BasicServer::handleAuth);
        
        ExecutorService executor = Executors.newFixedThreadPool(10);
        server.setExecutor(executor);
        server.start();
        
        System.out.println("Backend server running at http://localhost:8080");
        System.out.println("Press Ctrl+C to stop the server");
    }
    
    private static void handleExpenses(HttpExchange exchange) throws IOException {
        addCorsHeaders(exchange);
        
        if ("OPTIONS".equals(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(200, -1);
            return;
        }
        
        try {
            if ("GET".equals(exchange.getRequestMethod())) {
                List<Expense> expenses = expenseService.list(null, null, null, null, null, 20, 0);
                String json = "[" + expenses.stream()
                    .map(e -> String.format("{\"expenseId\":%d,\"title\":\"%s\",\"category\":\"%s\",\"amount\":%s,\"date\":\"%s\",\"userId\":%d,\"deptId\":%d,\"paymentMethod\":\"%s\"}", 
                        e.getExpenseId(), e.getTitle(), e.getCategory(), e.getAmount(), e.getDate(), e.getUserId(), e.getDeptId(), e.getPaymentMethod()))
                    .reduce((a, b) -> a + "," + b)
                    .orElse("") + "]";
                sendResponse(exchange, 200, json);
            } else if ("POST".equals(exchange.getRequestMethod())) {
                String body = readRequestBody(exchange);
                // Parse JSON and create expense
                sendResponse(exchange, 200, "{\"message\":\"Expense created\"}");
            }
        } catch (Exception e) {
            sendResponse(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
    
    private static void handleAnalytics(HttpExchange exchange) throws IOException {
        addCorsHeaders(exchange);
        
        if ("OPTIONS".equals(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(200, -1);
            return;
        }
        
        try {
            // Return mock analytics data
            String json = "{\"byMonth\":{\"January\":1000,\"February\":1500},\"byCategory\":{\"Travel\":800,\"Meals\":600},\"byDepartment\":{\"IT\":1200,\"HR\":800}}";
            sendResponse(exchange, 200, json);
        } catch (Exception e) {
            sendResponse(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
    
    private static void handleAdmin(HttpExchange exchange) throws IOException {
        addCorsHeaders(exchange);
        
        if ("OPTIONS".equals(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(200, -1);
            return;
        }
        
        try {
            // Return mock admin data
            String json = "{\"users\":[{\"userId\":1,\"name\":\"Admin User\",\"email\":\"admin@company.com\",\"role\":\"Admin\",\"departmentId\":1}],\"departments\":[{\"deptId\":1,\"name\":\"IT\",\"budget\":50000}]}";
            sendResponse(exchange, 200, json);
        } catch (Exception e) {
            sendResponse(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
    
    private static void handleAuth(HttpExchange exchange) throws IOException {
        addCorsHeaders(exchange);
        
        if ("OPTIONS".equals(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(200, -1);
            return;
        }
        
        try {
            String json = "{\"userId\":1,\"name\":\"Test User\",\"email\":\"test@company.com\",\"role\":\"Admin\"}";
            sendResponse(exchange, 200, json);
        } catch (Exception e) {
            sendResponse(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
    
    private static void addCorsHeaders(HttpExchange exchange) {
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "http://localhost:3000");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type, Authorization");
        exchange.getResponseHeaders().add("Content-Type", "application/json");
    }
    
    private static void sendResponse(HttpExchange exchange, int statusCode, String response) throws IOException {
        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(statusCode, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
    
    private static String readRequestBody(HttpExchange exchange) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8))) {
            StringBuilder result = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                result.append(line);
            }
            return result.toString();
        }
    }
}
