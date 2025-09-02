package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import TestBase.BaseClass;
import pageObjects.AccountRegistrationPage;
import pageObjects.BasePage;
import pageObjects.HomePage;

public class TC001_AccountRegistrationTest extends BaseClass {

	
	
	
	
	@Test(groups={"Regression","Master"})
	public void verify_account_registration()
	{
		logger.info("***Starting TC001_AccountRegistrationTest***");
		
		try {
		HomePage hp= new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on MyAccount Link");
		hp.clickRegister();
		logger.info("Clicked on Register Link");
		
		AccountRegistrationPage repage= new AccountRegistrationPage(driver);
		logger.info("Providing Customer Details...");
		
		repage.setFirstName(randomString().toUpperCase());
		repage.setLastName(randomString().toUpperCase());
		repage.setEmail(randomString()+"@gmail.com");
		repage.setTelephone(randomNumber());
		
		String password= randomAlphaNumeric();
		
		repage.setPassword(password);
		repage.setConfirmPassword(password);
		
		repage.setPrivacyPolicy();
		repage.clickContinue();
		
		logger.info("Validating expected message...");
		String confmsg= repage.getConfirmationMsg();
		Assert.assertEquals(confmsg, "Your Account Has Been Created!!");
		}
		catch(Exception e)
		{
			logger.error("Test Failed...");
			logger.debug("Debug logs...");
			Assert.fail();
		}
		logger.info("***Finished TC001_AccountRegistrationTest***");
	}
	
	
}
