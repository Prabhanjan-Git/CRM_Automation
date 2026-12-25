package utils;

import java.security.SecureRandom;

import java.time.Year;


import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class PasswordUtils {
	
	public static InvalidPasswordType fromString(String value) {
	    if (value == null || value.isBlank()) {
	        return null;
	    }

	    try {
	        return InvalidPasswordType.valueOf(value.trim().toUpperCase());
	    } catch (IllegalArgumentException ex) {
	        return null; // or throw a custom exception
	    }
	}

    private static final SecureRandom RANDOM = new SecureRandom();

    private static final String UPPER =
            "ABCDEFGHJKLMNPQRSTUVWXYZ";

    private static final String LOWER =
            "abcdefghijkmnpqrstuvwxyz";

    private static final String NUMBER =
            "23456789";

    private static final String SPECIAL =
            "@#$%&*!?";

    private static final Set<String> BANNED_WORDS =
            new HashSet<>(Arrays.asList(

                    "password",
                    "passw0rd",
                    "vodafone",
                    "voda",

                    "january",
                    "february",
                    "march",
                    "april",
                    "may",
                    "june",
                    "july",
                    "august",
                    "september",
                    "october",
                    "november",
                    "december",

                    "jan",
                    "feb",
                    "mar",
                    "apr",
                    "jun",
                    "jul",
                    "aug",
                    "sep",
                    "sept",
                    "oct",
                    "nov",
                    "dec"
            ));

    public enum InvalidPasswordType {

        NO_UPPER,
        NO_LOWER,
        NO_NUMBER,
        NO_SPECIAL,
        TOO_SHORT,
        USERNAME_INCLUDED,
        CURRENT_YEAR,
        MONTH_NAME,
        ASCENDING_SEQUENCE,
        DESCENDING_SEQUENCE,
        GENERIC_PASSWORD,
        LEADING_SPACE,
        TRAILING_SPACE
    }

    /**
     * Generate Valid Password
     */
    public static String generateValidPassword(
            String userId,
            String firstName,
            String lastName) {

        while (true) {

            String password =
                    random(UPPER, 2)
                            + random(LOWER, 4)
                            + random(NUMBER, 3)
                            + random(SPECIAL, 2)
                            + random(
                            UPPER + LOWER + NUMBER + SPECIAL,
                            3);

            password = shuffle(password);
            return password;
            
//            if (isValidPassword(
//                    password,
//                    userId,
//                    firstName,
//                    lastName)) {
//
//                return password;
//            }
        }
    }

    /**
     * Generate Invalid Password
     */
    public static String generateInvalidPassword(
            InvalidPasswordType type,
            String userId) {

        switch (type) {

            case NO_UPPER:
                return random(LOWER, 7)
                        + random(NUMBER, 3)
                        + random(SPECIAL, 2);

            case NO_LOWER:
                return random(UPPER, 7)
                        + random(NUMBER, 3)
                        + random(SPECIAL, 2);

            case NO_NUMBER:
                return random(UPPER, 4)
                        + random(LOWER, 6)
                        + random(SPECIAL, 2);

            case NO_SPECIAL:
                return random(UPPER, 4)
                        + random(LOWER, 5)
                        + random(NUMBER, 3);

            case TOO_SHORT:
                return random(UPPER, 1)
                        + random(LOWER, 2)
                        + random(NUMBER, 1)
                        + random(SPECIAL, 1);

            case USERNAME_INCLUDED:
                return userId
                        + "@"
                        + random(UPPER, 2)
                        + random(NUMBER, 2);

            case CURRENT_YEAR:
                return random(UPPER, 2)
                        + String.valueOf(
                        Year.now().getValue())
                        + random(SPECIAL, 2)
                        + random(LOWER, 4);

            case MONTH_NAME:

                String[] months = {
                        "Jan",
                        "Feb",
                        "Mar",
                        "Apr",
                        "May",
                        "Jun",
                        "Jul",
                        "Aug",
                        "Sep",
                        "Oct",
                        "Nov",
                        "Dec"
                };

                return months[RANDOM.nextInt(months.length)]
                        + "@"
                        + random(UPPER, 2)
                        + random(NUMBER, 3)
                        + random(LOWER, 3);

            case ASCENDING_SEQUENCE:
                return random(UPPER, 3)
                        + "123"
                        + random(SPECIAL, 2)
                        + random(LOWER, 4);

            case DESCENDING_SEQUENCE:
                return random(UPPER, 3)
                        + "987"
                        + random(SPECIAL, 2)
                        + random(LOWER, 4);

            case GENERIC_PASSWORD:
                return "Password@"
                        + RANDOM.nextInt(99999);

            case LEADING_SPACE:
                return " "
                        + generateValidPassword(
                        "test",
                        "test",
                        "test");

            case TRAILING_SPACE:
                return generateValidPassword(
                        "test",
                        "test",
                        "test")
                        + " ";

            default:
                throw new RuntimeException(
                        "Invalid Password Type");
        }
    }

    /**
     * Validate Password
     */
    public static boolean isValidPassword(
            String password,
            String userId,
            String firstName,
            String lastName) {

        String lowerPassword =
                password.toLowerCase();

        if (password.length() < 12)
            return false;

        if (password.startsWith(" ")
                || password.endsWith(" "))
            return false;

        if (!password.matches(".*[A-Z].*"))
            return false;

        if (!password.matches(".*[a-z].*"))
            return false;

        if (!password.matches(".*\\d.*"))
            return false;

        if (!password.matches(
                ".*[^A-Za-z0-9 ].*"))
            return false;

        if (containsAscendingOrDescending(
                lowerPassword))
            return false;

        if (lowerPassword.contains(
                String.valueOf(
                        Year.now().getValue())))
            return false;

        if (userId != null &&
                lowerPassword.contains(
                        userId.toLowerCase()))
            return false;

        if (firstName != null &&
                lowerPassword.contains(
                        firstName.toLowerCase()))
            return false;

        if (lastName != null &&
                lowerPassword.contains(
                        lastName.toLowerCase()))
            return false;

        for (String word : BANNED_WORDS) {
            if (lowerPassword.contains(word)) {
                return false;
            }
        }

        return true;
    }

    private static boolean containsAscendingOrDescending(
            String value) {

        String[] invalidPatterns = {

                "123", "234", "345",
                "456", "567", "678",
                "789",

                "987", "876", "765",
                "654", "543", "432",
                "321",

                "abc", "bcd", "cde",
                "def", "efg", "fgh",
                "ghi", "hij", "ijk",

                "xyz", "zyx"
        };

        for (String pattern :
                invalidPatterns) {

            if (value.contains(pattern)) {
                return true;
            }
        }

        return false;
    }

    private static String random(
            String charset,
            int length) {

        StringBuilder builder =
                new StringBuilder();

        for (int i = 0; i < length; i++) {

            builder.append(
                    charset.charAt(
                            RANDOM.nextInt(
                                    charset.length())));
        }

        return builder.toString();
    }

    private static String shuffle(
            String value) {

        char[] array =
                value.toCharArray();

        for (int i = array.length - 1;
             i > 0;
             i--) {

            int j =
                    RANDOM.nextInt(i + 1);

            char temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }

        return new String(array);
    }
}
