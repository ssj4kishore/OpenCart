package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import Testbase.BaseClass;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC002_AccountLoginTest extends BaseClass {

	@Test(groups={"Regression", "Master"})
	public void verify_account_login()
	{
		
		logger.info(" *** Starting TC002_AccountLoginTes ****" );
		
		try
		{
		
		HomePage hp= new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		
		
		
		LoginPage Loginpage=new LoginPage(driver);
		
		Loginpage.setEmail(p.getProperty("email"));
		Loginpage.setPassword(p.getProperty("password"));
		Loginpage.ClickLoginBtn();

		
	    MyAccountPage macc=new MyAccountPage(driver);
		boolean targetPage=macc.isMyAccountPageExists();
		
		Assert.assertTrue(targetPage); 
		
		}
		 catch (Exception e)
			{
			   Assert.fail();
			}
		
		logger.info("**** Finished TC002_AccountLoginTest *****");
}

}


