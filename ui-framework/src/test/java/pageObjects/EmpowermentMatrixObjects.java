package pageObjects;

import org.openqa.selenium.By;

import core.Action;
import core.Wait;
import utils.Constants;
import utils.FileUploadUtils;
import utils.Utils;

public class EmpowermentMatrixObjects {

	private By uploadInput = By.id("fileUpload");
	private By uploadButton = By.xpath("//button[normalize-space()='Upload']");
	private By modalDisplay = By.xpath("//button[text()='OK']");
	private By modalText = By.xpath("//div[text()='File successfully processed']");
	
	public void uploadEmpowermentFile() {
		FileUploadUtils.uploadXlsxFile(uploadInput, Constants.EMPOWERMENT_MATRIX_MSG_FILE);
	}
	
	public void uploadButton() {
		Action.click(uploadButton, "UPLOAD BUTTON");
	}
	
	public boolean isModalDisplayed() {
		return Utils.isModalDisplayed(modalDisplay);
		
//		Utils.clickView(modalDisplay, "File Uploaded Successfully");
	}
	
	public boolean isFileUploaded() {
		return Wait.waitForVisibility(modalText).isDisplayed();
	}
	
}
