package report;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public final class ModuleSummary {

	private ModuleSummary() {
		// Utility class
	}

	private static final Map<String, AtomicInteger> MODULE_COUNTS = new ConcurrentHashMap<>();

	public static void increment(String moduleName) {

		if (moduleName == null || moduleName.isBlank()) {

			return;
		}

		MODULE_COUNTS.computeIfAbsent(moduleName, key -> new AtomicInteger(0)).incrementAndGet();
	}

	public static void reset() {
		MODULE_COUNTS.clear();
	}

	public static class ModuleStats {

		private int passed;
		private int failed;
		private int skipped;

		public synchronized void incrementPassed() {
			passed++;
		}

		public synchronized void incrementFailed() {
			failed++;
		}

		public synchronized void incrementSkipped() {
			skipped++;
		}

		public int getPassed() {
			return passed;
		}

		public int getFailed() {
			return failed;
		}

		public int getSkipped() {
			return skipped;
		}

		public int getTotal() {
			return passed + failed + skipped;
		}

		public double getPassPercentage() {

			int total = getTotal();

			if (total == 0) {
				return 0;
			}

			return (passed * 100.0) / total;
		}

		public String getStatus() {

			return failed > 0 ? "FAIL" : "PASS";
		}
	}

	private static final Map<String, ModuleStats> MODULE_RESULTS = new ConcurrentHashMap<>();

	private static ModuleStats getOrCreate(String moduleName) {

		return MODULE_RESULTS.computeIfAbsent(moduleName, k -> new ModuleStats());
	}

	public static void recordPassed(String moduleName) {

		getOrCreate(moduleName).incrementPassed();
	}

	public static void recordFailed(String moduleName) {

		getOrCreate(moduleName).incrementFailed();
	}

	public static void recordSkipped(String moduleName) {

		getOrCreate(moduleName).incrementSkipped();
	}

	public static Map<String, ModuleStats> getModuleResults() {

		Map<String, ModuleStats> result = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

		result.putAll(MODULE_RESULTS);

		return Collections.unmodifiableMap(result);
	}
}
