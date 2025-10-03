package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BaseTest;
import utilis.ConfigReader;
import utilis.WaitHelper;

public class LoginPage {

	public WebDriver driver;
	public BaseTest baseTest;
	private WaitHelper wait;

	By username=By.xpath("//input[@name='username']");
	By password=By.xpath("//input[@name='password']");
	By login=By.xpath("//input[@value='Log In']");
	

	

	public LoginPage(WebDriver driver,WaitHelper wait) {
		// TODO Auto-generated constructor stub
		this.wait=wait;
		this.driver=driver;
	}

	

	public void goToLoginPage() {
		try {
			this.driver.get(ConfigReader.getProperty("url"));
			this.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("implictwait"))));
			System.out.println("user navigates to ParaBank login page");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void enterUserName() {
		try {
			wait.waitForVisibility(username).sendKeys(ConfigReader.getProperty("username"));
			System.out.println("User is entering Username");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void enterPassword() {
		try {
			wait.waitForVisibility(password).sendKeys(ConfigReader.getProperty("password"));
			System.out.println("User is entering password");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void clickOnLoginButton() {

		try {
			wait.waitForVisibility(login).click();
			System.out.println("User is Clicking on login");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void login() {

		enterUserName();
		enterPassword();
		clickOnLoginButton();
	}
	public String getTitle() {
		return driver.getTitle();
	}

}
