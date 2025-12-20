package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class LoginPage {
	
	private WebDriver driver;
	
	public LoginPage(WebDriver driver) 
	{
        this.driver = driver;
    }
		
	//locators
		private By BookStoreApplication=By.xpath("//div[@class=\"card mt-4 top-card\"]/following::h5[text()=\"Book Store Application\"]");
		
		private By BookStoreLogin=By.xpath("//span[text()=\"Login\"]");
		
		private By Username=By.xpath("(//label[text()=\"UserName : \"]/following::input)[1]");
				
		private By Password=By.xpath("(//label[text()=\"Password : \"]/following::input)[1]");
		
		private By WelcomePage=By.xpath("//h5[text()=\"Login in Book Store\"]");
	
		
	//actions
		
		public void clickBookStoreApp()
		{
			driver.findElement(BookStoreApplication).click();
			
		}
		public void clickBookStoreLogin()
		{
			driver.findElement(BookStoreLogin).click();
		}
		public void EnterUsername(String username)
		{
			driver.findElement(Username).sendKeys(username);
		}
		public void EnterPassword(String password)
		{
			driver.findElement(Password).sendKeys(password);
		}
		public String verifyWelcomeText()
		{
			//String WelcomeText="Login in Book Store";
			return driver.findElement(WelcomePage).getText();
			
		}
		
	
}