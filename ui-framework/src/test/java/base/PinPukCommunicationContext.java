package base;

import java.time.LocalDateTime;

import core.LoggerUtils;

public final class PinPukCommunicationContext {

    private static final ThreadLocal<LocalDateTime>
            NEGATIVE_FLOW_START_TIME =
            new ThreadLocal<>();

    private PinPukCommunicationContext() {
        // Prevent object creation
    }

    public static void setNegativeFlowStartTime(
            LocalDateTime startTime) {

        if (startTime == null) {
            throw new IllegalArgumentException(
                    "PIN/PUK negative-flow start time "
                            + "cannot be null"
            );
        }

        NEGATIVE_FLOW_START_TIME.set(
                startTime
        );

        LoggerUtils.info(
                "PIN/PUK negative-flow start time stored"
                        + " | Timestamp available: true"
        );
    }

    public static LocalDateTime getNegativeFlowStartTime() {

        LocalDateTime startTime =
                NEGATIVE_FLOW_START_TIME.get();

        if (startTime == null) {

            throw new IllegalStateException(
                    "PIN/PUK negative-flow start time "
                            + "was not recorded for the "
                            + "current scenario"
            );
        }

        return startTime;
    }

    public static boolean hasNegativeFlowStartTime() {

        return NEGATIVE_FLOW_START_TIME.get()
                != null;
    }

    public static void clear() {

        NEGATIVE_FLOW_START_TIME.remove();

        LoggerUtils.info(
                "PIN/PUK communication context cleared"
        );
    }
}
