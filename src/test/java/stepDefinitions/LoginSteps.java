package stepDefinitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilis.TextContextSetup;

public class LoginSteps {
	
	public WebDriver driver;
	TextContextSetup textContextSetup;
	public LoginSteps(TextContextSetup textContextSetup) {
		// TODO Auto-generated constructor stub
		this.textContextSetup=textContextSetup;
	}

	@Given("user is on ParaBank login page")
	public void user_is_on_para_bank_login_page() {
	    textContextSetup.pm.getLoginPage().goToLoginPage();
	}

	@When("User enters valid username and password")
	public void user_enters_valid_username_and_password() {
		textContextSetup.pm.loginPage.enterUserName();
		textContextSetup.pm.loginPage.enterPassword();
	}

	@When("click on login")
	public void click_on_login() {
	    textContextSetup.pm.loginPage.clickOnLoginButton();
	}
	@Then("user shouldbe redirected to the accounts overview page and Title is {string}")
	public void user_shouldbe_redirected_to_the_accounts_overview_page_and_title_is(String expectedTitle) {
	    String actualTitle=textContextSetup.pm.loginPage.getTitle();
	    Assert.assertEquals(expectedTitle, actualTitle);
	}

}
