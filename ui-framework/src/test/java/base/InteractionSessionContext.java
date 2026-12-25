package base;

public final class InteractionSessionContext {

    private static final ThreadLocal<String> interactionId =
            new ThreadLocal<>();

    private InteractionSessionContext() {
    }

    public static void setInteractionId(String value) {
        interactionId.set(value);
    }

    public static String getInteractionId() {
        return interactionId.get();
    }

    public static void clear() {
        interactionId.remove();
    }
}
