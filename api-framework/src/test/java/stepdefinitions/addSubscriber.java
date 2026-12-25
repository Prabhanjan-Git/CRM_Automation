package stepdefinitions;

import clients.SubscriberClient;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;

public class addSubscriber {
	
	private final SubscriberClient subscriberClient = new SubscriberClient();
	
	@When("a subscriber is added using {string}")
	public void add_subscriber(String payloadFile) {

	    Allure.story("Add Subscriber");

	    subscriberClient.addSubscriber(
	            payloadFile,
	            null,
	            null,
	            null
	    );
	}
	
	
	@When("subscriber is created using {string} with subscriberType {string}")
	public void createSubscriberWithType(String payloadFile, String subscriberType) {

		subscriberClient.addSubscriber(payloadFile, subscriberType, null, null);
	}
	
	
	@When("subscriber is created using {string} with Treatement class {string}")
	public void create_subscriber_with_treatmentclass(
				String payloadFile, 
				String treatmentClass
			) {

		subscriberClient.addSubscriber(payloadFile, null, treatmentClass, null);
	}
	
	
	@When("subscriber is created using {string} with Priority class {string}")
	public void create_subscriber_with_priority_class(
				String payloadFile, 
				String priorityClass
			) {

		subscriberClient.addSubscriber(payloadFile, null, null, priorityClass);
	}
	
    
}
