package com.companyexpense.controller.listener;

import com.companyexpense.service.config.AppConfig;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.io.InputStream;
import java.util.Properties;

@WebListener
public class AppContextListener implements ServletContextListener {
	@Override
	public void contextInitialized(ServletContextEvent sce) {
		ServletContext context = sce.getServletContext();
		String configPath = context.getInitParameter("configLocation");
		Properties properties = new Properties();
		try (InputStream inputStream = context.getResourceAsStream(configPath)) {
			if (inputStream != null) {
				properties.load(inputStream);
			}
			AppConfig.initialize(properties);
		} catch (Exception e) {
			throw new RuntimeException("Failed to load application configuration", e);
		}
	}

	@Override
	public void contextDestroyed(ServletContextEvent sce) {}
}


