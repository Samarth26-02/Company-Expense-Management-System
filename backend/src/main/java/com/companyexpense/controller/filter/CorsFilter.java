package com.companyexpense.controller.filter;

import com.companyexpense.service.config.AppConfig;
import javax.servlet.*;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class CorsFilter implements Filter {
	private String allowedOrigin;

	@Override
	public void init(FilterConfig filterConfig) {
		allowedOrigin = AppConfig.get("cors.origin");
	}

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		HttpServletResponse httpResp = (HttpServletResponse) response;
		httpResp.setHeader("Access-Control-Allow-Origin", allowedOrigin);
		httpResp.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
		httpResp.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
		httpResp.setHeader("Access-Control-Allow-Credentials", "true");
		chain.doFilter(request, response);
	}

	@Override
	public void destroy() {}
}


