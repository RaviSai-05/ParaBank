package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import utilis.ConfigReader;
import utilis.TextContextSetup;

public class BaseTest {

	public WebDriver driver;

	public WebDriver driverManager() {
		if (driver == null) {
			String browser = ConfigReader.getProperty("browser");
			System.out.println(browser);
			browser = browser.toLowerCase();
			switch (browser) {
			case "chrome":
				driver = new ChromeDriver();
				break;
			case "edge":
				driver = new EdgeDriver();
			case "firefox":
				driver = new FirefoxDriver();
			}
			System.out.println("baseTest  page driver");
			driver.get(ConfigReader.getProperty("url"));
			driver.manage().timeouts()
					.implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("implictwait"))));
			driver.manage().window().maximize();
		}

		System.out.println("returned basetest page driver");
		return driver;

	}

	public void TearDown() {
		if (driver != null) {
			driver.quit();
		}

	}

}
