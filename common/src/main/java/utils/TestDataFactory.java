package utils;


import java.security.SecureRandom;
import java.util.Locale;
import java.util.UUID;

import net.datafaker.Faker;


public final class TestDataFactory {
	 private static Faker faker = new Faker();
	 
	 

    public static String getPassword() {
        return faker.internet().password(8, 16);
    }
    
    public static String getMobileNumber() {
        return faker.regexify("[6-9][0-9]{9}");
    }
    
    public static String getShortCode() {
    	return faker.regexify("[A-Z]") + faker.number().digits(6);
    	
    }

    public static String getMSISDN() {
    	return faker.regexify("[6-9][0-9]{9}");
    }
    
    /*
	 * ------------------------------------------------------------------------------------------------------
	 * function to generate unique file name, template name etc
	 * parms:
	 * 		1. baseName
	 * 		2. random value length
	 * ------------------------------------------------------------------------------------------------------
	 */
	public static String getUniqueName(String baseName, int width) {
		SecureRandom random = new SecureRandom();
		int num = random.nextInt(100000000);
		String format = "%0" + width + "d";

		String formatted = String.format(format, num);
	
        LoggerUtils.info("the unique name generated is " + formatted);
        
        return baseName + "_" + formatted;
	}

    private static final ThreadLocal<Faker> FAKER =
            ThreadLocal.withInitial(
                    () -> new Faker(Locale.ENGLISH)
            );

    private TestDataFactory() {
    }

    public static String getFirstName() {
        return FAKER.get()
                .name()
                .firstName();
    }

    public static String getLastName() {
        return FAKER.get()
                .name()
                .lastName();
    }

    public static String getUsername() {

        String uniqueValue = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 2);

        return "auto_" + getFirstName() + uniqueValue;
    }

    public static String getEmail() {

        String uniqueValue = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 10);

        return "automation_"
                + uniqueValue
                + "@example.com";
    }

//    public static String getMobileNumber() {
//
//        int initialDigit = FAKER.get()
//                .number()
//                .numberBetween(6, 10);
//
//        return initialDigit
//                + FAKER.get()
//                .number()
//                .digits(9);
//    }

    public static String getOversizedName() {

        return "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    }

    public static void reset() {
        FAKER.remove();
    }
    
    
    public static String getICCID() {

        return "89911"
                + generateNumeric(15);
    }
    
    
    
    
    
    public static String generateNumeric(
            int length) {

        SecureRandom random =
                new SecureRandom();

        StringBuilder builder =
                new StringBuilder();

        for (int i = 0; i < length; i++) {

            builder.append(
                    random.nextInt(10)
            );
        }

        return builder.toString();
    }
    
    
    
    public static String getCAFNumber() {

        return "CAF"
                + generateNumeric(11);
    }
}
