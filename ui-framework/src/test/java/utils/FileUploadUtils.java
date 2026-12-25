package utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.DriverFactory;
import core.LoggerUtils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

public class FileUploadUtils {

	private FileUploadUtils() {
		// Utility class – prevent instantiation
	}

	/**
	 * Returns absolute path of a file in src/test/resources/testData
	 */
	public static String getResourceFilePath(String fileName) {
		return Paths.get("src", "test", "resources", "testData", fileName).toAbsolutePath().toString();
	}

	/**
	 * Uploads an XLSX file using a hidden file input.
	 */
	public static void uploadXlsxFile(By fileInputBy, String filePath) {

		WebDriver driver = DriverFactory.getDriver();
		File file = new File(filePath);

		if (!file.exists()) {
			throw new RuntimeException("File not found: " + filePath);
		}

		if (!filePath.endsWith(".xlsx")) {
			throw new RuntimeException("Only .xlsx files are supported");
		}

		WebElement fileInput = driver.findElement(fileInputBy);

		// Unhide input if hidden
		((JavascriptExecutor) driver).executeScript(
				"arguments[0].style.display='block'; arguments[0].style.visibility='visible';", fileInput);

		fileInput.sendKeys(file.getAbsolutePath());
	}




    public static void uploadDocument(
            By fileInputLocator,
            String fileName,
            String documentName) {

        LoggerUtils.info(
                "Uploading document: "
                        + documentName
        );

        String absoluteFilePath =
            Utils.getTestDataFilePath(fileName);

        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(20)
        );

        /*
         * The input is hidden, so wait for presence,
         * not visibility or clickability.
         */
        WebElement fileInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        fileInputLocator
                )
        );

        fileInput.sendKeys(
                absoluteFilePath
        );

//        wait.until(driver -> {
//
//            WebElement refreshedInput =
//                    driver.findElement(
//                            fileInputLocator
//                    );
//
//            String selectedFile =
//                    refreshedInput.getAttribute("value");
//
//            boolean uploaded =
//                    selectedFile != null
//                            && !selectedFile.isBlank();
//
//            LoggerUtils.info(
//                    documentName
//                            + " upload status: "
//                            + uploaded
//            );
//
//            return uploaded ? true : null;
//        });

        By uploadedFile =
                By.xpath("//*[contains(text(),'" + fileName + "')]");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        uploadedFile));


        LoggerUtils.info(
                documentName
                        + " uploaded successfully"
                        + " | File name: "
                        + fileName
        );
    }
/*
 * ========================================================================================================================
 * 		This utils will upload file with unique name, it will add timestamp at the end of file name
 *
 * 		fileInputBy-> it is locator for file input tag
 * 					  eg. By.xpath("//input[@id='fileUpload']")
 *
 * 		originalFilePath -> it is file path for a original file stored at testdata and you can find it at Constants
 * 					  eg. Constants.ALERT_MSG_FILE
 * 						  FileUploadUtils.getResourceFilePath("AlertMsg.xlsx");
 *
 * ========================================================================================================================
 */
	public static String uploadXlsxWithTimestamp(By fileInputBy, String originalFilePath) {

		WebDriver driver = DriverFactory.getDriver();
		File tempFile = null;

		try {
			File originalFile = new File(originalFilePath);

			if (!originalFile.exists()) {
				throw new RuntimeException("Original file not found: " + originalFilePath);
			}

			if (!originalFilePath.endsWith(".xlsx")) {
				throw new RuntimeException("Only .xlsx files are supported");
			}

			// ✅ Generate timestamp
			String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

			// ✅ Build new file name
			String fileName = originalFile.getName();
			String nameWithoutExt = fileName.replaceFirst("[.][^.]+$", "");
			String extension = fileName.substring(fileName.lastIndexOf("."));

			String newFileName = nameWithoutExt + timestamp + extension;

			LoggerUtils.info(newFileName);

			// ✅ Create temp file
			tempFile = new File(originalFile.getParent(), newFileName);

			Files.copy(originalFile.toPath(), tempFile.toPath());

			// ✅ Locate input
			WebElement fileInput = driver.findElement(fileInputBy);

			// ✅ Unhide for React / hidden input
			((JavascriptExecutor) driver).executeScript(
					"arguments[0].style.display='block'; arguments[0].style.visibility='visible';", fileInput);

			// ✅ Upload
			fileInput.sendKeys(tempFile.getAbsolutePath());

			return newFileName;

		} catch (Exception e) {
			throw new RuntimeException("File upload with timestamp failed", e);

		} finally {
//            // ✅ Always delete temp file
//            if (tempFile != null && tempFile.exists()) {
//                try {
//                    Thread.sleep(1000); // slight buffer for upload completion
//                    Files.deleteIfExists(tempFile.toPath());
//                } catch (IOException | InterruptedException ex) {
//                    System.out.println("Warning: Failed to delete temp file " + tempFile.getName());
//                }
//            }
		}
	}
	//-------------------------Add a “choose file only” utility------------------------
	public static void chooseDocument(
	        By fileInputLocator,
	        String fileName,
	        String documentName) {

	    LoggerUtils.info(
	            "Choosing document"
	                    + " | Document: "
	                    + documentName
	                    + " | File name: "
	                    + fileName
	    );

	    String absoluteFilePath =
	            Utils.getTestDataFilePath(
	                    fileName
	            );

	    File file =
	            new File(
	                    absoluteFilePath
	            );

	    if (!file.exists()) {

	        throw new IllegalArgumentException(
	                "Document file was not found"
	                        + " | Path: "
	                        + absoluteFilePath
	        );
	    }

	    WebDriverWait wait = new WebDriverWait(
	            DriverFactory.getDriver(),
	            Duration.ofSeconds(20)
	    );

	    WebElement fileInput = wait.until(
	            ExpectedConditions.presenceOfElementLocated(
	                    fileInputLocator
	            )
	    );

	    if (!fileInput.isEnabled()) {

	        throw new IllegalStateException(
	                "Document file input is disabled"
	                        + " | Document: "
	                        + documentName
	        );
	    }

	    fileInput.sendKeys(
	            file.getAbsolutePath()
	    );

	    LoggerUtils.info(
	            "Document selected through file input"
	                    + " | Document: "
	                    + documentName
	                    + " | File name: "
	                    + fileName
	    );
	}


}
