package report;


public class ModuleStats {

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

        return failed > 0
                ? "FAIL"
                : "PASS";
    }
}
