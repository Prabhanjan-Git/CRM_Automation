package base;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import core.LoggerUtils;
import utils.ConfigReader;

public final class UserManager {

    private static List<Map<String, String>> users =
            new ArrayList<>();

    private static final ThreadLocal<Map<String, String>>
            threadUser = new ThreadLocal<>();

    static {
        users = ConfigReader.getAllUsers();
    }

    private UserManager() {
    }

    public static synchronized Map<String, String>
            getUser() {

        /*
         * If this thread already has a user,
         * return the same user instead of allocating
         * another user and losing the first assignment.
         */
        if (threadUser.get() != null) {

            return threadUser.get();
        }

        while (users.isEmpty()) {

            try {
                LoggerUtils.info(
                        "Thread: "
                                + Thread.currentThread()
                                        .getId()
                                + " waiting for available user..."
                );

                UserManager.class.wait();

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                throw new RuntimeException(
                        "Thread was interrupted while "
                                + "waiting for an available user",
                        e
                );
            }
        }

        Map<String, String> user =
                users.remove(0);

        threadUser.set(user);

        LoggerUtils.info(
                "Thread: "
                        + Thread.currentThread().getId()
                        + " | Assigned User: "
                        + user.get("username")
                        + " | Environment: "
                        + ConfigReader.getEnvironment()
        );

        return user;
    }

    public static synchronized void releaseUser() {

        Map<String, String> user =
                threadUser.get();

        if (user == null) {
            return;
        }

        users.add(user);

        threadUser.remove();

        LoggerUtils.info(
                "Thread: "
                        + Thread.currentThread().getId()
                        + " | Released User: "
                        + user.get("username")
                        + " | Environment: "
                        + ConfigReader.getEnvironment()
        );

        UserManager.class.notifyAll();
    }

    public static String getCurrentUsername() {

        Map<String, String> user =
                threadUser.get();

        if (user == null) {
            return null;
        }

        return user.get("username");
    }
}
