package com.companyexpense.service.config;

import java.util.Properties;

public final class AppConfig {
	private static Properties properties;

	private AppConfig() {}

	public static synchronized void initialize(Properties props) {
		properties = new Properties();
		properties.putAll(props);
	}

	public static String get(String key) {
		if (properties == null) {
			throw new IllegalStateException("AppConfig not initialized");
		}
		return properties.getProperty(key);
	}
}


