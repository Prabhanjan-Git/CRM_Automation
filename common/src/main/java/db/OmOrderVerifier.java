package db;

import java.time.Duration;
import java.time.Instant;

import model.OmOrderRecord;
import utils.LoggerUtils;

public final class OmOrderVerifier {

    private OmOrderVerifier() {
        // Prevent object creation.
    }

    public static OmOrderRecord waitForOrder(
            String orderId,
            Duration timeout,
            Duration pollingInterval) {

        if (orderId == null
                || orderId.isBlank()) {

            throw new IllegalArgumentException(
                    "Order ID cannot be blank"
            );
        }

        OmDBManager.validateOmOrderTableAccess();

        Instant deadline =
                Instant.now().plus(
                        timeout
                );

        int attempt = 0;

        while (Instant.now()
                .isBefore(deadline)) {

            attempt++;

            LoggerUtils.info(
                    "Polling OM order table"
                            + " | Attempt: "
                            + attempt
                            + " | Order ID available: true"
            );

            OmOrderRecord order =
                    PostPaidCrmDAO
                            .getOmOrderByOrderId(
                                    orderId
                            );

            if (order != null) {

                LoggerUtils.info(
                        "Matching OM order found"
                                + " | DB record ID: "
                                + order.getId()
                                + " | Status: "
                                + order.getStatus()
                );

                return order;
            }

            try {
                Thread.sleep(
                        pollingInterval.toMillis()
                );

            } catch (
                    InterruptedException exception) {

                Thread.currentThread()
                        .interrupt();

                throw new RuntimeException(
                        "OM order polling was interrupted",
                        exception
                );
            }
        }

        throw new AssertionError(
                "OM order was not created in "
                        + "ordermanagement.om_ord within "
                        + timeout.toSeconds()
                        + " seconds"
        );
    }
}
