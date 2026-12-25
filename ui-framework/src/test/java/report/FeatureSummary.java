package report;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public final class FeatureSummary {

    private FeatureSummary() {
        // Utility class
    }

    public static final class FeatureStats {

        private final AtomicInteger passed =
                new AtomicInteger(0);

        private final AtomicInteger failed =
                new AtomicInteger(0);

        private final AtomicInteger skipped =
                new AtomicInteger(0);

        public void incrementPassed() {
            passed.incrementAndGet();
        }

        public void incrementFailed() {
            failed.incrementAndGet();
        }

        public void incrementSkipped() {
            skipped.incrementAndGet();
        }

        public int getPassed() {
            return passed.get();
        }

        public int getFailed() {
            return failed.get();
        }

        public int getSkipped() {
            return skipped.get();
        }

        public int getTotal() {

            return getPassed()
                    + getFailed()
                    + getSkipped();
        }

        public double getPassPercentage() {

            int total = getTotal();

            if (total == 0) {
                return 0.0;
            }

            return getPassed()
                    * 100.0
                    / total;
        }

        public String getStatus() {

            if (getFailed() > 0) {
                return "FAIL";
            }

            if (getSkipped() > 0) {
                return "PARTIAL";
            }

            return "PASS";
        }
    }

    private static final Map<String, FeatureStats>
            FEATURE_RESULTS =
            new ConcurrentHashMap<>();

    public static void recordPassed(
            String featureName) {

        getOrCreate(featureName)
                .incrementPassed();
    }

    public static void recordFailed(
            String featureName) {

        getOrCreate(featureName)
                .incrementFailed();
    }

    public static void recordSkipped(
            String featureName) {

        getOrCreate(featureName)
                .incrementSkipped();
    }

    public static Map<String, FeatureStats>
            getFeatureResults() {

        Map<String, FeatureStats> sortedResult =
                new TreeMap<>(
                        String.CASE_INSENSITIVE_ORDER);

        sortedResult.putAll(FEATURE_RESULTS);

        return Collections.unmodifiableMap(
                sortedResult);
    }

    private static FeatureStats getOrCreate(
            String featureName) {

        String safeFeatureName =
                featureName == null
                        || featureName.isBlank()
                        ? "Unknown Feature"
                        : featureName.trim();

        return FEATURE_RESULTS.computeIfAbsent(
                safeFeatureName,
                key -> new FeatureStats());
    }

    public static void reset() {
        FEATURE_RESULTS.clear();
    }
}
