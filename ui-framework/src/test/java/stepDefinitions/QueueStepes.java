package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import pageObjects.QueueObject;

public class QueueStepes {

	QueueObject queue = new QueueObject();
	
	
	@Then("User navigates to queue module")
	public void user_navigates_to_queue_module() {
		Assert.assertTrue(queue.isOnQueueConsoleScreen());
	}
}
