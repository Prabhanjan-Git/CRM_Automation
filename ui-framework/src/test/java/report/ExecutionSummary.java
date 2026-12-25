package report;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ExecutionSummary {

    private ExecutionSummary() {
        // Prevent object creation
    }

    public static final long START_TIME =
            System.currentTimeMillis();

    public static int passed = 0;
    public static int failed = 0;
    public static int skipped = 0;

    public static int manualPassed = 0;
    public static int manualFailed = 0;

    public static int totalManualTCs = 700;
    public static int coveredManualTCs = 540;

    public static final List<String> failedScenarios =
            Collections.synchronizedList(
                    new ArrayList<>());

    public static synchronized void pass() {
        passed++;
    }

    public static synchronized void fail(
            String scenarioName) {

        failed++;

        if (scenarioName != null
                && !scenarioName.isBlank()) {

            failedScenarios.add(scenarioName);
        }
    }

    public static synchronized void skip() {
        skipped++;
    }

    /*
     * Getters required by ManagementPdfReport
     */

    public static int getPassed() {
        return passed;
    }

    public static int getFailed() {
        return failed;
    }

    public static int getSkipped() {
        return skipped;
    }

    public static int getManualPassed() {
        return manualPassed;
    }

    public static int getManualFailed() {
        return manualFailed;
    }

    public static int getTotalManualTCs() {
        return totalManualTCs;
    }

    public static int getCoveredManualTCs() {
        return coveredManualTCs;
    }

    public static List<String> getFailedScenarios() {

        synchronized (failedScenarios) {
            return new ArrayList<>(failedScenarios);
        }
    }

    public static int getTotalAutomation() {

        return passed
                + failed
                + skipped;
    }

    public static double getAutomationPassPercentage() {

        int totalAutomation =
                getTotalAutomation();

        if (totalAutomation == 0) {
            return 0.0;
        }

        return passed
                * 100.0
                / totalAutomation;
    }

    public static double getCoveragePercentage() {

        if (totalManualTCs == 0) {
            return 0.0;
        }

        return coveredManualTCs
                * 100.0
                / totalManualTCs;
    }

    public static double getManualPassPercentage() {

        int executedManualTests =
                manualPassed
                        + manualFailed;

        if (executedManualTests == 0) {
            return 0.0;
        }

        return manualPassed
                * 100.0
                / executedManualTests;
    }

    /*
     * Update manual coverage once the Excel mapping is read.
     */

    public static synchronized void setManualResults(
            int passedCount,
            int failedCount,
            int coveredCount,
            int totalCount) {

        manualPassed =
                Math.max(passedCount, 0);

        manualFailed =
                Math.max(failedCount, 0);

        coveredManualTCs =
                Math.max(coveredCount, 0);

        totalManualTCs =
                Math.max(totalCount, 0);
    }

    public static synchronized void reset() {

        passed = 0;
        failed = 0;
        skipped = 0;

        manualPassed = 0;
        manualFailed = 0;

        failedScenarios.clear();
    }
}
