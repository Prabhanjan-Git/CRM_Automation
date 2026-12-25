package db;

import java.time.Duration;
import java.time.Instant;

import utils.LoggerUtils;
import model.SmsNotificationAudit;

public final class NotificationVerifier {

    private NotificationVerifier() {
    }

    public static SmsNotificationAudit waitForSmsNotification(
            String srNumber,
            String templateId,
            Duration timeout,
            Duration pollingInterval) {

        NotificationDBManager.validateNotificationTableAccess();
        Instant deadline =
                Instant.now().plus(timeout);

        int attempt = 0;

        while (Instant.now().isBefore(deadline)) {

            attempt++;

            LoggerUtils.info(
                    "Polling SMS notification audit"
                            + " | Attempt: "
                            + attempt
                            + " | SR available: "
                            + (srNumber != null)
                            + " | Template: "
                            + templateId
            );

            SmsNotificationAudit audit =
                    PostPaidCrmDAO
                            .getLatestSmsNotificationAudit(
                                    srNumber,
                                    templateId
                            );

            if (audit != null) {

                LoggerUtils.info(
                        "Matching SMS notification audit found"
                                + " | Audit ID: "
                                + audit.getId()
                                + " | Status: "
                                + audit.getStatus()
                );

                return audit;
            }

            try {
                Thread.sleep(
                        pollingInterval.toMillis()
                );

            } catch (InterruptedException e) {

                Thread.currentThread()
                        .interrupt();

                throw new RuntimeException(
                        "SMS notification polling was interrupted",
                        e
                );
            }
        }

        throw new AssertionError(
                "SMS notification audit was not created within "
                        + timeout.toSeconds()
                        + " seconds"
        );
    }
}
