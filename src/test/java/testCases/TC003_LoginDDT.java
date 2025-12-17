package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import Testbase.BaseClass;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;


public class TC003_LoginDDT extends BaseClass  {
	
	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups="Datadriven") // getting data provider from diff class
	public void verify_loginDDT(String email, String pwd, String exp)
	{
		
			
		logger.info(" *** Starting TC003_LoginDDT *****" );
	
		try
		{
			
		HomePage hp= new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		
		
		
		LoginPage Loginpage=new LoginPage(driver);
		
		Loginpage.setEmail(email);
		Loginpage.setPassword(pwd);
		Loginpage.ClickLoginBtn();

		
	    MyAccountPage macc=new MyAccountPage(driver);
		boolean targetPage=macc.isMyAccountPageExists();
		
		Assert.assertTrue(targetPage); 
		
		/*  Data is valid - login success - test pass - logout
		 *  Data is valid - login failed - test fail
		 *  Data is invalid - login success - test fail - logout
		 *  Data is invalid - login failed - test pass
		 */

		
		if(exp.equalsIgnoreCase("Valid"))
		{
			if(targetPage==true)
			{
				macc.clickLogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
			
			}
		
		if(exp.equalsIgnoreCase("Invalid"))
 		{
			if(targetPage==true)
			{
				macc.clickLogout();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
 		}
		}
		
		catch (Exception e)
		{
			Assert.fail();
		}
		
		logger.info(" *** Finished TC003_LoginDDT *****" );

	}
}

