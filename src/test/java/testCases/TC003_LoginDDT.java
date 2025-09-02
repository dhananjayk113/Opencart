package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import TestBase.BaseClass;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {
	
	@Test(dataProvider="LoginData", dataProviderClass= DataProviders.class, groups="Datadriven")		//Getting Data Provider from different class
	public void verify_loginDDT(String email, String pwd, String exp)
	{
		logger.info("******Starting TC003_LoginDDT*****");
				//HomePage
				try
				{
				HomePage hp=new HomePage(driver);
				hp.clickMyAccount();
				hp.clickLogin();
				
				//Login
				LoginPage lp= new LoginPage(driver);
				lp.setEmail(email);
				lp.setPassword(pwd);
				lp.clickLogin();
				
				//My Account
				MyAccountPage macc= new MyAccountPage(driver);
				boolean targetPage=macc.isMyAccountPageExists();
				/*
				 * Data is Valid- Login Success -Test Pass -Logout
				 * 					Login Failed- Test Fail
				 * 
				 * Data is Invalid- Login Success- Test Fail- Logout
				 * 					Login Failed- Test Pass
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
				catch(Exception e)
				{
					Assert.fail();
				}
				
				logger.info("******Finished TC003_LoginDDT*****");
	}

}
