package utilis;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;

import base.BaseTest;
import pages.PageManager;

public class TextContextSetup {
	
	public BaseTest baseTest;
	public PageManager pm;
	public WebDriver driver;
	public WaitHelper waitHelper;
	public DataGenerator dataGenerator;
	public UserData currentUser;
	public TextContextSetup() {
		
		baseTest=new BaseTest();
		int timeout = Integer.parseInt(ConfigReader.getProperty("ExplictWait"));

		waitHelper = new WaitHelper(baseTest.driverManager(), timeout);
		this.dataGenerator=new DataGenerator();
		
		pm=new PageManager(baseTest.driverManager(),waitHelper,dataGenerator);
		
	}

}
