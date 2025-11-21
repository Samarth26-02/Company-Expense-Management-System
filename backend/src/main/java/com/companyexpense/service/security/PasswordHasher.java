package com.companyexpense.service.security;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

public final class PasswordHasher {
	private static final String HASH_ALGO = "SHA-256";
	private static final int SALT_LEN = 16;

	private PasswordHasher() {}

	public static String hash(String password) {
		byte[] salt = new byte[SALT_LEN];
		new SecureRandom().nextBytes(salt);
		byte[] digest = digest(password, salt);
		return Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(digest);
	}

	public static boolean verify(String password, String stored) {
		if (stored == null || !stored.contains(":")) return false;
		String[] parts = stored.split(":", 2);
		byte[] salt = Base64.getDecoder().decode(parts[0]);
		byte[] expected = Base64.getDecoder().decode(parts[1]);
		byte[] actual = digest(password, salt);
		return slowEquals(expected, actual);
	}

	private static byte[] digest(String password, byte[] salt) {
		try {
			MessageDigest md = MessageDigest.getInstance(HASH_ALGO);
			md.update(salt);
			return md.digest(password.getBytes(StandardCharsets.UTF_8));
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	private static boolean slowEquals(byte[] a, byte[] b) {
		if (a == null || b == null || a.length != b.length) return false;
		int diff = 0;
		for (int i = 0; i < a.length; i++) diff |= a[i] ^ b[i];
		return diff == 0;
	}
}


