package core;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import core.exceptions.UIException;
import utils.LoggerUtils;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;

    private static final int MAX_RETRY = 2;
    
    
    
    @Override
    public boolean retry(ITestResult result) {
    	
    	LoggerUtils.info ("Retry Method Invoked");

        Throwable throwable = result.getThrowable();

        if (retryCount < MAX_RETRY) {

            retryCount++;

            LoggerUtils.info(
                    "RETRYING : "
                            + result.getName()
                            + " Attempt "
                            + retryCount
                            + "/"
                            + MAX_RETRY);

            return true;
        }

        return false;
    }

//    private boolean shouldRetry(Throwable t) {
//
//        if (t == null) {
//            return false;
//        }
//
//        return t instanceof UIException
//                || t instanceof TimeoutException
//                || t instanceof NoSuchElementException
//                || t instanceof StaleElementReferenceException
//                || shouldRetry(t.getCause());
//    }
}
