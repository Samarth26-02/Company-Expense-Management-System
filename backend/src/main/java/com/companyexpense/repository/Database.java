package com.companyexpense.repository;

import com.companyexpense.service.config.AppConfig;

import java.sql.Connection;
import java.sql.DriverManager;

public final class Database {
	private static volatile boolean driverLoaded = false;

	private Database() {}

	private static void ensureDriver() {
		if (!driverLoaded) {
			synchronized (Database.class) {
				if (!driverLoaded) {
					try {
						Class.forName(AppConfig.get("db.driver"));
						driverLoaded = true;
					} catch (ClassNotFoundException e) {
						throw new RuntimeException("JDBC Driver not found", e);
					}
				}
			}
		}
	}

	public static Connection getConnection() {
		ensureDriver();
		try {
			String url = AppConfig.get("db.url");
			String user = AppConfig.get("db.username");
			String pass = AppConfig.get("db.password");
			return DriverManager.getConnection(url, user, pass);
		} catch (Exception e) {
			throw new RuntimeException("Unable to obtain DB connection", e);
		}
	}
}


