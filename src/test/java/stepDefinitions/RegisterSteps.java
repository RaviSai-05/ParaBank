package stepDefinitions;

import org.junit.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilis.TextContextSetup;
import utilis.UserData;

public class RegisterSteps {

	TextContextSetup textContextSetup;

	public RegisterSteps(TextContextSetup textContextSetup) {
		this.textContextSetup = textContextSetup;
	}

	@Given("user is on the parabank registration page")
	public void user_is_on_the_parabank_registration_page() {
		
		textContextSetup.pm.getRegisterPage().goToRegisterPage();
		
		
	}

	@When("user enters all the valid details")
	public void user_enters_all_the_valid_details() {
		// Write code here that turns the phrase above into concrete actions
		UserData user = textContextSetup.dataGenerator.generateUser();
		textContextSetup.currentUser = user;
		textContextSetup.pm.getRegisterPage().enterUserData(user);
	}

	@When("submits the form")
	public void submits_the_form() {
		textContextSetup.pm.getRegisterPage().registerUser();
	}

	@Then("user should be registred successfully {string}")
	public void user_should_be_registred_successfully(String string) {
	    // Write code here that turns the phrase above into concrete actions
	    String actual=textContextSetup.pm.getRegisterPage().getAccountStatus();
	    Assert.assertEquals(string, actual);
	}

}
