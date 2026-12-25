package base;

public final class CustomerMoodContext {

    private static final ThreadLocal<String> selectedMood =
            new ThreadLocal<>();

    private CustomerMoodContext() {
    }

    public static void setSelectedMood(String mood) {
        selectedMood.set(mood);
    }

    public static String getSelectedMood() {
        return selectedMood.get();
    }

    public static void clear() {
        selectedMood.remove();
    }
}
