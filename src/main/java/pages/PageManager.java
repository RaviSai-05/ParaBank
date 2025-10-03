package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilis.DataGenerator;
import utilis.WaitHelper;

public class PageManager {

	
	WebDriver driver;
	public AccountsPage accountsPage;
	public BillPayPage billPayPage;
	public LoanPage loanPage;
	public LoginPage loginPage;
	public RegisterPage registerPage;
	public TransferPage transferPage;
	public WaitHelper wait;
	public DataGenerator dataGenerator;
	
	public PageManager(WebDriver driver,WaitHelper wait,DataGenerator dataGenerator) {
		this.driver = driver;
		this.wait=wait;
		this.dataGenerator=dataGenerator;
	}
	public AccountsPage getAccountsPage() {
		AccountsPage accountPage=new AccountsPage(driver);
		return accountPage;
	}
	
	public BillPayPage getBillPayPage() {
		billPayPage=new BillPayPage(driver);
		return billPayPage;
	}
	public LoanPage getLoanPage() {
		loanPage=new LoanPage(driver);
		return loanPage;
	}
	public LoginPage getLoginPage() {
		loginPage=new LoginPage(driver,wait);
		return loginPage;
	}
	public RegisterPage getRegisterPage() {
		if(registerPage==null) {
			registerPage=new RegisterPage(driver,wait,dataGenerator);
		}
		
		return registerPage;
	}
	public TransferPage getTransferPage() {
		transferPage=new TransferPage(driver);
		return transferPage;
	}
}
