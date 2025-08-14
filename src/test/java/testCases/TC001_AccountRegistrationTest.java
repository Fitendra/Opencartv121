package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC001_AccountRegistrationTest extends BaseClass{

	 
	
	@Test(groups={"Regression","Master"})
	public void verify_account_registration() {
		
		logger.info("***** Starting TC001_AccountRagistrationTest ****");
		
		try {
		HomePage hp=new HomePage(driver);
		hp.clickMyaccount();
		logger.info("Click on Myaccount Link.. ");
		
		hp.clickRegister();
		logger.info("Click on Register Link.. ");

		
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		
		logger.info("Providing Customer Details.. ");
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString() +"@gmail.com");
		regpage.setTelephone(randomNumber());
		
		String password=randomAlphaNumeric();
		
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		logger.info("Validating Expected Message.. ");
		String confmsg=regpage.getconfirmationMsg();
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
	  }catch(Exception e) 
		{
		logger.error("Test faild");
		logger.debug("Debug logs..");
		Assert.fail();
	    }
		
		logger.info("***** Finishing TC001_AccountRagistrationTest ****");

	}
	
}
