package testng.test;

import java.io.IOException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Regestration extends BaseIntigration{
	
	
	@BeforeSuite
	public void setup() throws IOException {
		dosetup();
	}
	@BeforeMethod
	public void locatelement()
	{
		if (driver.getTitle().equals("Queue Codes | Log in")) {
			rlink = driver.findElement(By.linkText("Register a new membership"));
			rlink.click();
		}
		rname = driver.findElement(By.id("name"));
		rname.clear();
		rmobile = driver.findElement(By.id("mobile"));
		rmobile.clear();
		remail = driver.findElement(By.id("email"));
		remail.clear();
		rpass = driver.findElement(By.id("password"));
		rpass.clear();
		rsubmit = driver.findElement(By.tagName("button"));
	}
	@Test(dataProvider = "registerData")
	public void doRegistration(String testName,String uname,String umoblie,String uemail,String upass)
	{
		tName = testName;
		rname.sendKeys(uname);
		rmobile.sendKeys(umoblie);
		remail.sendKeys(uemail);
		rpass.sendKeys(upass);
		rsubmit.click();
		
		
	}
	@AfterMethod
	public void doAssert() throws InterruptedException {
		String expre;
		String actre;
		if(tName.equals("all are valid")) {
			actre = handleAlert();
			expre = "User registered successfully.";
		}else {
			actre= driver.getTitle();
			expre = "Queue Codes | Registration Page";;
		}
		Assert.assertEquals(actre, expre);
		Thread.sleep(1000);
	}
	
	public String handleAlert() {
		Alert alt = driver.switchTo().alert();
		String altText = alt.getText();
		alt.accept();
		return altText;
	}
	@AfterSuite
	public void tearDown() {
		driver.quit();
	}

}
