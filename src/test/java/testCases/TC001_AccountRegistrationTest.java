package testCases;
import org.testng.Assert;
import org.testng.annotations.Test;
import Testbase.BaseClass;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	@Test(groups={"Sanity", "Master"})
	public void verify_account_registration()
	{
		
		logger.info("***** Starting TC001_AccountRegistrationTest ***** ");
				
		try
		{
		
		HomePage hp= new HomePage(driver);
		hp.clickMyaccount();
		logger.info(" **** Clicked on MyAccount link ****");
		
		hp.clickRegister();
		logger.info(" **** Clicked on Register link ****");

	
	
	AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
	
	logger.info(" **** Providing customer details ****");
	regpage.setFirstName(randomString().toUpperCase());
	regpage.setLastName(randomString().toUpperCase());
	regpage.setEmail(randomString()+"@gmail.com");
	regpage.setTelephone(randomNumber());
	
	
	String password=randomAlphaNumeric();
	
	regpage.setPassword(password);
	regpage.setConfirmPassword(password);
	
	regpage.setPrivacyPolicy();
	regpage.ClickContinue();
	
	
	logger.info(" **** Validating expected msg ****");
	String confmsg=regpage.getConfirmationMsg();
	Assert.assertEquals(confmsg, "Your Account Has Been Created!"); 
	}
	 catch (Exception e)
		{
		  logger.error("Test Failed");
		  logger.debug("Debug logs");
		  Assert.fail();
		}
		
		logger.info("***** Finished TC001_AccountRegistrationTest ***** ");

	}
	
}
