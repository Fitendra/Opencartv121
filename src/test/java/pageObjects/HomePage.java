package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath = "//span[text()='My Account']")
	WebElement lnkMyaccountElement;
	
	@FindBy(xpath = "//a[normalize-space()='Register']//ancestor::ul[@class='dropdown-menu dropdown-menu-right']")
	WebElement lnkRegister;
	
	@FindBy(xpath = "//a[text()='Login']//parent::li")
	WebElement linkLogin;
	
	public void clickMyaccount() {
		lnkMyaccountElement.click();
	}
	
	public void clickRegister() {
		lnkRegister.click();
	}
	
	public void clickLogin() {
		linkLogin.click();
	}
	
}
