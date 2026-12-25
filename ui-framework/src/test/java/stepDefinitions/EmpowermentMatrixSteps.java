package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AdminObject;
import pageObjects.EmpowermentMatrixObjects;

public class EmpowermentMatrixSteps {

	EmpowermentMatrixObjects matrix = new EmpowermentMatrixObjects();
	AdminObject admin = new AdminObject();
	
	@Then("User navigates to Empowerment Matrix Configuration")
	public void user_navigates_empowerment_matrix() throws InterruptedException{
		Thread.sleep(2000);
		admin.navigateToEmpowermentMatrix();
		Thread.sleep(2000);
	}
  	@When("User Upload empowermentMatrix file")
  	public void user_upload_emp_file() {
  		matrix.uploadEmpowermentFile();
  	}
  	
  	@And("User clicks on upload button in emp matrix page")
  	public void user_clicks_upload_button() throws InterruptedException{
		matrix.uploadButton();
		Thread.sleep(2000);
	}
  	
//  	@And("User navigates to EMC Checker view")
//  	public void user_navigate_emc())
}
