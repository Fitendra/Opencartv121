package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {
	
	@Test(dataProvider ="LoginData" , dataProviderClass = DataProviders.class , groups = "Datadriven")//getting dataproviders from all the classes
	public void verify_loginDDT(String email, String pwd, String exp) 
	{
		logger.info("***** starting TC_003_LogDDT *****");
		
		try 
		{
		HomePage hp= new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(email);
		lp.setPassword(pwd);
		lp.clickLogin();
		
		MyAccountPage macc=new MyAccountPage(driver);
		boolean targetPage=macc.isMyAccountPageExist();
		
		/*
		 Data is valid - Login success - test pass - Logout
		 				 Login failed - test fail
		 				 
		  Data is Invalid - Login success - test fail - Logout
		 				 Login failed - test pass		 				 
		 
		 */
		
		
		
		if (exp.equalsIgnoreCase("Valid")) {
			if (targetPage==true) 
			{
				macc.clickLogout();
				Assert.assertTrue(true);
				
			}
			else 
			{
				Assert.assertTrue(false);
			}
			
		}
		
		if (exp.equalsIgnoreCase("InValid")) {
			if (targetPage==true) 
			{
				macc.clickLogout();
				Assert.assertTrue(false);
				
			}
			else 
			{ 
				Assert.assertTrue(true);
			}
			
		}
		} catch (Exception e) {
			Assert.fail();
		}
		
		logger.info("***** Finished TC003_LoginDDT *****");
		
	}

}
