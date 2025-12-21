package com.qa.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;


public class TestBase1 {
	
	public WebDriver driver;
	protected Properties prop;
	
	@BeforeMethod
	
	public void IntialiseDriver() throws IOException
	{
		prop=new Properties();
		FileInputStream fis=new FileInputStream(".//Resources/data.properties");
		prop.load(fis);
		
		String browser=prop.getProperty("browser").toLowerCase();
		switch(browser)
		{
			case "chrome":
				WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
			break;
			
			case "firefox":
			driver=new FirefoxDriver();
			break;	
			
			case "edge":
				driver=new EdgeDriver();
				break;	
			
			default:
				throw new RuntimeException("Browser not supported"+browser);
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().deleteAllCookies();
		driver.get(prop.getProperty("url"));		
	}	
	
	@AfterMethod
	public void exit()
	{
		driver.quit();
	}
	
	
	

}
