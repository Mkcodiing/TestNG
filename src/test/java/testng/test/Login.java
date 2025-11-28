package testng.test;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Login extends BaseIntigration {

	
	@BeforeSuite
	public void setup() throws IOException
	{
		dosetup();
	}
	@BeforeMethod
	public void  locator()
	{
		email=driver.findElement(By.id("email"));
		email.clear();
		pass=driver.findElement(By.id("password"));
		pass.clear();
		signin=driver.findElement(By.id("submit"));
	}
	
	@Test(dataProvider="loginData")
	public void doLogin(String testName,String uname,String upass)
	{
		tName=testName;
		email.sendKeys(uname);
		pass.sendKeys(upass);
		signin.click();
	}
	
	@AfterMethod
	public void DoAssert() throws InterruptedException
	{
		String actual=driver.getTitle();
		String expected;
		if(tName.equals("Both are valid"))
		{
			expected="Queue Codes | Dashboard";
			logout();
		}
		else
		{
			expected="Queue Codes | Log in";
		}
		
		Assert.assertEquals(actual, expected);
		Thread.sleep(1000);
	}
	
	public void logout()
	{
		logout=driver.findElement(By.id("hlogout"));
		logout.click();
	}
	
	@AfterSuite
	public void teardown()
	{
		driver.quit();
	}
}
