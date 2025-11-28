package testng.test;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;

import testng.utils.TestUtil;

public class BaseIntigration {

	WebDriver driver;
	WebElement email,pass,signin,logout;
	WebElement rname, rmobile, remail, rpass,rlink,rsubmit;
	Properties prop;
	TestUtil test=new TestUtil();
	String tName;
	
	@BeforeSuite
	public void dosetup() throws IOException
	{
		prop=test.readProp();
		if(prop.getProperty("browser").equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(prop.getProperty("browser").equals("edge"))
		{
			driver=new EdgeDriver();
		}
		else
		{
			driver=new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.get(prop.getProperty("siteurl"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@DataProvider
	public Object[][] loginData() throws IOException{
		return test.readExcelData("Sheet1");
	}
	
	@DataProvider
	public Object[][] registerData() throws IOException{
		return test.readExcelData("Sheet2");
	}
	
	
	
	
}
