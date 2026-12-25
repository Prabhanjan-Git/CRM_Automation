package core.exceptions;

import core.LoggerUtils;

public class GlobalErrorHandler {
	
	private static String getRootMessage(Exception e) {

	    String message = e.getMessage();

	    if (message == null) {
	        return "Unknown error";
	    }

	    return message.split("\\R")[0];
	}

	public static void handle(String operation, Exception e) {

		LoggerUtils.error("Operation Failed : " + operation + " | Error : " + e);

		throw new FrameworkException("Failed during : " + operation, e);
	}

	private GlobalErrorHandler() {
	}

	public static void handleUIError(String action, String element, Exception e) {

		LoggerUtils.error("[Action=" + action + "] " + "[Element=" + element + "] " + "[Error=" + getRootMessage(e) + "]");

		throw new UIException("Failed to perform action [" + action + "] on element [" + element + "]");
	}
	
	
	
}
