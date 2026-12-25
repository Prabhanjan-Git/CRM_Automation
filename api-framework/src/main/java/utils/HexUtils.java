package utils;

import java.nio.charset.StandardCharsets;

public final class HexUtils {

	private HexUtils() {
	}

	/**
	 * Converts plain UTF-8 text to lowercase hexadecimal.
	 *
	 * Example: Mujeeb -> 4d756a656562
	 */
	public static String encode(String plainText) {

		if (plainText == null) {
			return null;
		}

		byte[] bytes = plainText.getBytes(StandardCharsets.UTF_8);

		StringBuilder hexadecimal = new StringBuilder(bytes.length * 2);

		for (byte currentByte : bytes) {

			hexadecimal.append(String.format("%02x", currentByte & 0xFF));
		}

		return hexadecimal.toString();
	}

	/**
	 * Converts hexadecimal text back to plain UTF-8 text. Useful for debugging and
	 * assertions.
	 */
	public static String decode(String hexadecimal) {

		if (hexadecimal == null) {
			return null;
		}

		String normalized = hexadecimal.trim();

		if (normalized.length() % 2 != 0) {
			throw new IllegalArgumentException("Invalid hexadecimal value. " + "Length must be even: " + normalized);
		}

		if (!normalized.matches("^[0-9a-fA-F]*$")) {
			throw new IllegalArgumentException("Value contains non-hexadecimal characters: " + normalized);
		}

		byte[] decodedBytes = new byte[normalized.length() / 2];

		for (int index = 0; index < normalized.length(); index += 2) {

			decodedBytes[index / 2] = (byte) Integer.parseInt(normalized.substring(index, index + 2), 16);
		}

		return new String(decodedBytes, StandardCharsets.UTF_8);
	}

	/**
	 * Checks whether a value looks like valid hexadecimal.
	 */
	public static boolean isHexadecimal(String value) {

		if (value == null || value.isEmpty() || value.length() % 2 != 0) {

			return false;
		}

		return value.matches("^[0-9a-fA-F]+$");
	}
}
