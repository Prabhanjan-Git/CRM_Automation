package core;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoggerUtils {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void info(String message) {
        System.out.println("[INFO] " + LocalDateTime.now().format(FORMATTER) + " - " + message);
    }

    public static void error(String message) {
        System.out.println("[ERROR] " + LocalDateTime.now().format(FORMATTER) + " - " + message);
    }
    
    public static void warn(String message) {
        System.out.println("[WARN] " + LocalDateTime.now().format(FORMATTER) + " - " + message);
    }
}
