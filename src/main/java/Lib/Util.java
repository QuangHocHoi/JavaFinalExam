package Lib;

import java.security.SecureRandom;

public class Util {
	public static final String CHARS = "QWERTYUIOPASDFGHJKLZXCVBNM0123456789";
	public static final int MAX_LENGTH = 8;
	public static final SecureRandom random = new SecureRandom();
	
	public static String generateShortId() {
		StringBuilder sb = new StringBuilder();
		for (int i=0;i<MAX_LENGTH;i++) {
			sb.append(CHARS.charAt(random.nextInt(CHARS.length())));
		}
		return sb.toString();
	}
}
