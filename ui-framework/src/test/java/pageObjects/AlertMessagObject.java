package pageObjects;

import java.lang.System.Logger;

import org.openqa.selenium.By;

import core.Action;
import core.LoggerUtils;
import core.Wait;
import freemarker.core.ReturnInstruction.Return;
import utils.Constants;
import utils.FileUploadUtils;
import utils.Utils;

public class AlertMessagObject {

	private By uploadInput = By.xpath("//input[@id='fileUpload']");
	private By uploadButton = By.xpath("//button[normalize-space()='Upload']");
	private By modalDisplay = By.xpath("//button[normalize-space()='OK']");
	private By modalText = By.xpath("//p[@class='_bodyMsgText_1h39a_63']");
	
	public void uploadAlertFile() {
		FileUploadUtils.uploadXlsxWithTimestamp(uploadInput, Constants.ALERT_MSG_FILE);
	}
	
	
	
	public void uploadButton() {
		Action.click(uploadButton, "UPLOAD BUTTON");
	}
	
	public boolean isModalDisplayed() {
		return Utils.isModalDisplayed(modalDisplay);
		
//		Utils.clickView(modalDisplay, "File Uploaded Successfully");
	}
	
	public boolean isFileUploadedProgress() {

	    String text = Wait.waitForVisibility(modalText)
	            .getText()
	            .trim()
	            .toLowerCase();
	    
	   LoggerUtils.info("message is "+ text);

	    return text.contains("progress") || text.contains("file processed successfully");
	}
	
	public boolean isFileUploaded() {

	    String text = Wait.waitForVisibility(modalText)
	            .getText()
	            .trim()
	            .toLowerCase();

	    return text.contains("success");
	}
	
	public void closePopUp() {
		Action.click(modalDisplay, "ok");
	}
}
