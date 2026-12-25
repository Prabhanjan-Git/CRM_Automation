package base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import core.LoggerUtils;

public final class NetworkComplaintContext {

    private static final ThreadLocal<List<String>>
            CREATED_SR_NUMBERS =
            ThreadLocal.withInitial(
                    ArrayList::new
            );

    private NetworkComplaintContext() {
        // Prevent object creation.
    }

    public static void addSrNumber(
            String srNumber) {

        if (srNumber == null
                || srNumber.isBlank()) {

            throw new IllegalArgumentException(
                    "Network Complaint SR number "
                            + "cannot be blank"
            );
        }

        String normalizedSrNumber =
                srNumber.trim()
                        .toUpperCase();

        CREATED_SR_NUMBERS.get()
                .add(normalizedSrNumber);

        LoggerUtils.info(
                "Network Complaint SR number stored"
                        + " | SR number: "
                        + normalizedSrNumber
                        + " | Total captured SRs: "
                        + CREATED_SR_NUMBERS.get()
                                .size()
        );
    }

    public static List<String> getSrNumbers() {

        List<String> srNumbers =
                CREATED_SR_NUMBERS.get();

        if (srNumbers == null
                || srNumbers.isEmpty()) {

            throw new IllegalStateException(
                    "No Network Complaint SR numbers "
                            + "are available"
            );
        }

        return Collections.unmodifiableList(
                new ArrayList<>(
                        srNumbers
                )
        );
    }

    public static int getSrCount() {

        return CREATED_SR_NUMBERS.get()
                .size();
    }

    public static void clear() {

        LoggerUtils.info(
                "Clearing Network Complaint Context"
                        + " | Captured SR count: "
                        + CREATED_SR_NUMBERS.get()
                                .size()
        );

        CREATED_SR_NUMBERS.remove();
    }
    //----------------------Get the latest captured Network SR-------------------------
    public static String getLatestSrNumber() {

        List<String> srNumbers =
                CREATED_SR_NUMBERS.get();

        if (srNumbers == null
                || srNumbers.isEmpty()) {

            throw new IllegalStateException(
                    "No Network SR number is available"
            );
        }

        String latestSrNumber =
                srNumbers.get(
                        srNumbers.size() - 1
                );

        LoggerUtils.info(
                "Latest Network SR number retrieved"
                        + " | SR number: "
                        + latestSrNumber
        );

        return latestSrNumber;
    }

}
