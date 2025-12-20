package com.qa.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.base.TestBase1;
import com.qa.pages.LoginPage;

public class TestLogin extends TestBase1{
	
	
		@Test
		public void verifyLogin() 
		{

		    LoginPage loginPage = new LoginPage(driver);

		    // Get credentials from properties
		    String user = prop.getProperty("username");
		    String pass = prop.getProperty("password");

		   // loginPage.clickBookStoreApp();
		   // loginPage.clickBookStoreLogin();
		    loginPage.EnterUsername(user);
		    loginPage.EnterPassword(pass);

		    String actualText = loginPage.verifyWelcomeText();
		    String expectedText = "Login in Book Store";

		    Assert.assertEquals(actualText, expectedText, "Welcome page text mismatch");
		}
		@Test
		public void verifyfail()
		{
			LoginPage loginPage = new LoginPage(driver);

		    // Get credentials from properties
		    String user = prop.getProperty("username");
		    String pass = prop.getProperty("password");

		   // loginPage.clickBookStoreApp();
		   // loginPage.clickBookStoreLogin();
		    loginPage.EnterUsername(user);
		    loginPage.EnterPassword(pass);

		    String actualText = loginPage.verifyWelcomeText();
		    String expectedText = "Login on Book Store";

		    Assert.assertEquals(actualText, expectedText, "Welcome page text mismatch");
		}
	

}
