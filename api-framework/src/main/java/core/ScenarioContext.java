package core;

import java.util.HashMap;
import java.util.Map;

public final class ScenarioContext {

	private static final ThreadLocal<Map<String, Object>> DATA = ThreadLocal.withInitial(HashMap::new);

	private ScenarioContext() {
	}

	public static void put(String key, Object value) {

		if (key == null || key.trim().isEmpty()) {
			throw new IllegalArgumentException("Scenario context key cannot be empty");
		}

		DATA.get().put(key, value);
	}

	public static Object get(String key) {
		return DATA.get().get(key);
	}

	public static String getString(String key) {

		Object value = get(key);

		return value == null ? null : String.valueOf(value);
	}

	public static String getRequiredString(String key) {

		String value = getString(key);

		if (value == null || value.trim().isEmpty()) {
			throw new IllegalStateException("Required scenario data is missing: " + key);
		}

		return value.trim();
	}

	public static boolean contains(String key) {
		return DATA.get().containsKey(key);
	}

	public static void clear() {
		DATA.remove();
	}
}
