package base;

public final class AgentSessionContext {

    private static final ThreadLocal<String> loggedInAgentName =
            new ThreadLocal<>();

    private AgentSessionContext() {
    }

    public static void setLoggedInAgentName(String agentName) {
        loggedInAgentName.set(agentName);
    }

    public static String getLoggedInAgentName() {
        return loggedInAgentName.get();
    }

    public static void clear() {
        loggedInAgentName.remove();
    }
}
