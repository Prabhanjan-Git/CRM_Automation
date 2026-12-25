package utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PayloadUtils {

	private static final ObjectMapper MAPPER = new ObjectMapper();

	private static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("\\$\\{[^}]+}");

	private PayloadUtils() {
	}

	public static String replace(String payload, Map<String, String> values) {

		if (payload == null || payload.trim().isEmpty()) {
			throw new IllegalArgumentException("Payload cannot be empty");
		}

		String updatedPayload = payload;

		for (Map.Entry<String, String> entry : values.entrySet()) {

			String placeholder = "${" + entry.getKey() + "}";

			String value = entry.getValue();

			if (value == null) {
				throw new IllegalArgumentException("Replacement value cannot be null: " + entry.getKey());
			}

			updatedPayload = updatedPayload.replace(placeholder, value);
		}

		validateNoUnresolvedPlaceholders(updatedPayload);

		validateJson(updatedPayload);

		return updatedPayload;
	}

	public static void validateNoUnresolvedPlaceholders(String payload) {

		Matcher matcher = PLACEHOLDER_PATTERN.matcher(payload);

		if (matcher.find()) {
			throw new IllegalStateException("Unresolved payload placeholder: " + matcher.group());
		}
	}

	public static void validateJson(String payload) {

		try {
			MAPPER.readTree(payload);
		} catch (Exception exception) {
			throw new IllegalStateException("Generated payload is not valid JSON", exception);
		}
	}
}
