package BLL;

import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;

public class TextHashCalculator {
	public static String calculateHash(String text) throws Exception {
		MessageDigest md = MessageDigest.getInstance("SHA-256");
		byte[] textBytes = text.getBytes(StandardCharsets.UTF_8);
		md.update(textBytes);
		byte[] hashBytes = md.digest();
		String hexHash = bytesToHex(hashBytes);
		return hexHash;
	}

	private static String bytesToHex(byte[] bytes) {
		StringBuilder hexString = new StringBuilder(2 * bytes.length);
		for (int i = 0; i < bytes.length; i++) {
			String hex = Integer.toHexString(0xff & bytes[i]);
			if (hex.length() == 1) {
				hexString.append('0');
			}
			hexString.append(hex);
		}
		return hexString.toString();
	}
}