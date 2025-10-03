package pages;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilis.ConfigReader;
import utilis.DataGenerator;
import utilis.UserData;
import utilis.WaitHelper;

public class RegisterPage {

	WebDriver driver;
	private WaitHelper wait;
	public DataGenerator dataGenerator;
	public UserData userData;
	By statusText=By.xpath("//p[text()='Your account was created successfully. You are now logged in.']");
	By register = By.xpath("//a[text()='Register']");
	By firstName = By.xpath("//input[@name='customer.firstName']");
	By lastName = By.xpath("//input[@name='customer.lastName']");
	By street = By.xpath("//input[@name='customer.address.street']");
	By state = By.xpath("//input[@name='customer.address.state']");
	By pinCode = By.xpath("//input[@name='customer.address.zipCode']");
	By city = By.xpath("//input[@name='customer.address.city']");
	By phoneNumber = By.xpath("//input[@name='customer.phoneNumber']");
	By ssn = By.xpath("//input[@name='customer.ssn']");
	By userName = By.xpath("//input[@name='customer.username']");
	By password = By.xpath("//input[@name='customer.password']");
	By confirmPassword = By.xpath("//input[@name='repeatedPassword']");
	

	public RegisterPage(WebDriver driver, WaitHelper wait, DataGenerator datagenerator) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		this.wait = wait;
		this.dataGenerator = datagenerator;
	}

	public void goToRegisterPage() {
		driver.get(ConfigReader.getProperty("url"));
	}
	public void enterUserData(UserData user) {
		System.out.println("user clicks on register button");
		wait.waitForClickable(register).click();
		try {
			wait.waitForVisibility(firstName).clear();
			wait.waitForVisibility(firstName).sendKeys(user.getFirstName());
			System.out.println("firstName entered Succesfully"+user.getFirstName());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			wait.waitForVisibility(lastName).clear();
			wait.waitForVisibility(lastName).sendKeys(user.getLastName());
			System.out.println("lastName entered Succesfully"+user.getLastName());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			wait.waitForVisibility(street).clear();
			wait.waitForVisibility(street).sendKeys(user.getStreet());
			System.out.println("street entered Succesfully"+user.getStreet());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			wait.waitForVisibility(state).clear();
			wait.waitForVisibility(state).sendKeys(user.getState());
			System.out.println("state entered Succesfully"+user.getState());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			wait.waitForVisibility(pinCode).clear();
			wait.waitForVisibility(pinCode).sendKeys(user.getPinCode());
			System.out.println("pinCode entered Succesfully"+user.getPinCode());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			wait.waitForVisibility(city).clear();
			wait.waitForVisibility(city).sendKeys(user.getCity());
			System.out.println("city entered Succesfully"+user.getCity());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			wait.waitForVisibility(phoneNumber).clear();
			wait.waitForVisibility(phoneNumber).sendKeys(user.getPhoneNumber());
			System.out.println("phoneNumber entered Succesfully"+user.getPhoneNumber());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			wait.waitForVisibility(ssn).clear();
			wait.waitForVisibility(ssn).sendKeys(user.getSsn());
			System.out.println("ssn entered Succesfully"+user.getSsn());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			wait.waitForVisibility(userName).clear();
			wait.waitForVisibility(userName).sendKeys(user.getUsername());
			System.out.println("userName entered Succesfully"+user.getUsername());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			wait.waitForVisibility(password).clear();
			wait.waitForVisibility(password).sendKeys(user.getPassword());
			System.out.println("password entered Succesfully"+user.getPassword());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			wait.waitForVisibility(confirmPassword).clear();
			wait.waitForVisibility(confirmPassword).sendKeys(user.getPassword());
			System.out.println("confirmPassword entered Succesfully"+user.getPassword());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			Thread.sleep(10);
			//wait.waitForClickable(register).click();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public void registerUser() {
		wait.waitForVisibility(register).click();
		try {
			Thread.sleep(10);
			wait.waitForClickable(register).click();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("User clicked on Register");
	}
	public String getAccountStatus() {
		try {
			String status=driver.findElement(statusText).getText();
			return status;
		} catch (Exception e) {
			try {
				Thread.sleep(10);
			} catch (InterruptedException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	


}
